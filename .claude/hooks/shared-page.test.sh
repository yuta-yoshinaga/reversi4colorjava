#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
TMP=$(mktemp -d)
trap 'rm -rf "$TMP"' EXIT
PASS=0 FAIL=0
check() { local name=$1 expected=$2; shift 2; local rc=0; "$@" >"$TMP/out" 2>&1 || rc=$?; if [[ $rc == "$expected" ]]; then echo "ok - $name"; PASS=$((PASS+1)); else echo "FAIL - $name (expected $expected, got $rc)"; cat "$TMP/out"; FAIL=$((FAIL+1)); fi; }
repo="$TMP/repo" source="$TMP/source"
mkdir -p "$repo/scripts" "$repo/WebContent/WEB-INF/lib" "$repo/WebContent/META-INF" "$source/public"
printf keep > "$repo/WebContent/WEB-INF/lib/app.jar"
printf keep > "$repo/WebContent/META-INF/context.xml"
for d in js css images fonts; do mkdir -p "$source/public/$d"; printf '%s\n' "$d" > "$source/public/$d/asset"; done
write_index() {
  cat > "$source/public/index.html" <<'HTML'
<html>
    <title>Reversi</title>
    <meta property="og:title" content="Reversi">
    <meta name="description" content="CPU や友だちと遊べるリバーシ。">
    <meta property="og:description" content="CPU や友だちと遊べるリバーシ。">
    <meta property="og:image" content="https://reversigo.onrender.com/images/preview.png">
    <link rel="stylesheet" href="./css/main.css">
    <script src="./js/func.js"></script>
        Reversi.start('#reversi');
</html>
HTML
}
write_index
export SHARED_PAGE_ROOT="$repo" SHARED_PAGE_SOURCE="$source"
invoke() { bash "$ROOT/scripts/shared-page.sh" "$@"; }
snapshot() { (cd "$repo/WebContent" && find . -type f -not -path './WEB-INF/*' -not -path './META-INF/*' -print0 | sort -z | xargs -0 -r sha256sum); }
check 'bad tag rejected' 1 invoke sync invalid
check 'sync works' 0 invoke sync v1.2.3
check 'check works after sync' 0 invoke check
grep -Fq "Reversi.start('#reversi', { players: 4, storage: 'java4color', dialect: 'legacy', features: ['resume', 'redraw', 'undo', 'changeSettings', 'Moves', 'GameResult', 'Type3'] });" "$repo/WebContent/index.html" && { echo 'ok - startup transformed'; PASS=$((PASS+1)); } || { echo 'FAIL - startup'; FAIL=$((FAIL+1)); }
grep -Fq 'https://reversi4colorjava.onrender.com/images/preview.png' "$repo/WebContent/index.html" && { echo 'ok - image host transformed'; PASS=$((PASS+1)); } || { echo 'FAIL - image host'; FAIL=$((FAIL+1)); }
grep -Fq '<title>Reversi4Color</title>' "$repo/WebContent/index.html" && grep -Fq 'property="og:title" content="Reversi4Color"' "$repo/WebContent/index.html" && grep -Fq 'name="description" content="4 色の石で競うリバーシ。CPU や友だちと遊べます。"' "$repo/WebContent/index.html" && grep -Fq 'property="og:description" content="4 色の石で競うリバーシ。CPU や友だちと遊べます。"' "$repo/WebContent/index.html" && { echo 'ok - title and descriptions transformed'; PASS=$((PASS+1)); } || { echo 'FAIL - title and descriptions'; FAIL=$((FAIL+1)); }
grep -Fq './js/func.js?v=v1.2.3' "$repo/WebContent/index.html" && grep -Fq './css/main.css?v=v1.2.3' "$repo/WebContent/index.html" && { echo 'ok - js and css get tag'; PASS=$((PASS+1)); } || { echo 'FAIL - references lack tag'; FAIL=$((FAIL+1)); }
[[ $(cat "$repo/WebContent/WEB-INF/lib/app.jar") == keep && $(cat "$repo/WebContent/META-INF/context.xml") == keep ]] && { echo 'ok - protected web files kept'; PASS=$((PASS+1)); } || { echo 'FAIL - protected web files changed'; FAIL=$((FAIL+1)); }
check 'tag change sync works' 0 invoke sync v2.0.0
grep -Fq './js/func.js?v=v2.0.0' "$repo/WebContent/index.html" && grep -Fq './css/main.css?v=v2.0.0' "$repo/WebContent/index.html" && { echo 'ok - tag value updates'; PASS=$((PASS+1)); } || { echo 'FAIL - tag value did not update'; FAIL=$((FAIL+1)); }
for kind in title og-title description; do
  write_index
  python3 -I - "$source/public/index.html" "$kind" <<'PYREMOVE'
from pathlib import Path
import sys
p = Path(sys.argv[1])
data = p.read_bytes()
if sys.argv[2] == 'title':
    data = data.replace(b'<title>Reversi</title>\n', b'', 1)
elif sys.argv[2] == 'og-title':
    data = data.replace(b'<meta property="og:title" content="Reversi">\n', b'', 1)
else:
    data = data.replace('<meta name="description" content="CPU や友だちと遊べるリバーシ。">\n'.encode(), b'', 1)
p.write_bytes(data)
PYREMOVE
  before=$(snapshot)
  check "$kind missing rejected" 1 invoke sync v3.0.0
  [[ $(snapshot) == "$before" ]] && { echo "ok - missing $kind leaves page unchanged"; PASS=$((PASS+1)); } || { echo "FAIL - missing $kind changed page"; FAIL=$((FAIL+1)); }
done
for kind in js css; do
  write_index
  python3 -I - "$source/public/index.html" "$kind" <<'PY'
from pathlib import Path
import sys
p=Path(sys.argv[1]); data=p.read_bytes()
needle=b'    <script src="./js/func.js"></script>\n' if sys.argv[2]=='js' else b'    <link rel="stylesheet" href="./css/main.css">\n'
p.write_bytes(data.replace(needle,b'',1))
PY
  before=$(snapshot)
  check "$kind missing rejected" 1 invoke sync v3.0.0
  [[ $(snapshot) == "$before" ]] && { echo "ok - missing $kind leaves page unchanged"; PASS=$((PASS+1)); } || { echo "FAIL - missing $kind changed page"; FAIL=$((FAIL+1)); }
done
reset_source() {
  local name
  rm -rf "$source/public"; mkdir -p "$source/public"
  for name in js css images fonts; do mkdir -p "$source/public/$name"; printf 'source\n' > "$source/public/$name/file name.txt"; done
  write_index
}
assert_text() {
  local name=$1 expected=$2 file=$3
  # Newer diff versions put quotes around names that contain spaces.
  if grep -Fq -- "${expected//\'/}" <(tr -d "'" < "$file"); then echo "ok - $name"; PASS=$((PASS+1)); else echo "FAIL - $name"; FAIL=$((FAIL+1)); fi
}
reset_source
printf '<html>\n    <title>Reversi</title>\n    <meta property="og:title" content="Reversi">\n    <meta name="description" content="CPU や友だちと遊べるリバーシ。">\n    <meta property="og:description" content="CPU や友だちと遊べるリバーシ。">\n    <meta property="og:image" content="https://reversigo.onrender.com/images/preview.png">\n    <link rel="stylesheet" href="./css/main.css">\n    <script src="./js/func.js"></script>\n        Reversi.start(\x27#reversi\x27);' > "$source/public/index.html"
check 'sync works without a final newline' 0 invoke sync v1.2.3
check 'no-final-newline page checks' 0 invoke check

reset_source
printf '{"name":"source"}\n' > "$source/public/manifest.json"
check 'manifest is copied when present' 0 invoke sync v1.2.3
assert_text 'manifest content copied' '{"name":"source"}' "$repo/WebContent/manifest.json"
check 'manifest checks when present' 0 invoke check
printf '{"name":"changed"}\n' > "$repo/WebContent/manifest.json"
check 'changed manifest is detected' 1 invoke check
rm "$repo/WebContent/manifest.json"
check 'missing manifest is detected' 1 invoke check
printf 'extra\n' > "$repo/WebContent/manifest.json"
rm "$source/public/manifest.json"
check 'unexpected manifest is detected' 1 invoke check
check 'sync removes stale manifest' 0 invoke sync v1.2.3
[ ! -e "$repo/WebContent/manifest.json" ] && { echo 'ok - stale manifest removed'; PASS=$((PASS+1)); } || { echo 'FAIL - stale manifest remains'; FAIL=$((FAIL+1)); }

reset_source
check 'baseline restored for source validation' 0 invoke sync v1.2.3
before=$(snapshot); version_before=$(cat "$repo/scripts/shared-page.version")
mkdir "$source/public/manifest.json"
check 'source manifest directory is rejected' 1 invoke sync v2.0.0
[ "$(snapshot)" = "$before" ] && { echo 'ok - source manifest rejection preserves the page'; PASS=$((PASS+1)); } || { echo 'FAIL - source manifest rejection changed the page'; FAIL=$((FAIL+1)); }
rmdir "$source/public/manifest.json"
mkdir "$repo/WebContent/manifest.json"
before=$(snapshot); version_before=$(cat "$repo/scripts/shared-page.version")
check 'local manifest directory is rejected' 1 invoke sync v2.0.0
[ "$(snapshot)" = "$before" ] && [ "$(cat "$repo/scripts/shared-page.version")" = "$version_before" ] && { echo 'ok - local manifest rejection preserves the page and version'; PASS=$((PASS+1)); } || { echo 'FAIL - local manifest rejection changed state'; FAIL=$((FAIL+1)); }
rmdir "$repo/WebContent/manifest.json"

reset_source
check 'source restored for changed file' 0 invoke sync v1.2.3
printf 'changed\n' > "$repo/WebContent/js/file name.txt"
check 'changed shared file is detected' 1 invoke check
assert_text 'changed file is named' 'actual/js/file name.txt differ' "$TMP/out"

reset_source
check 'source restored for extra file' 0 invoke sync v1.2.3
: > "$repo/WebContent/css/extra name.txt"
check 'extra empty file is detected' 1 invoke check
assert_text 'extra file is named' 'Only in actual/css: extra name.txt' "$TMP/out"

reset_source
check 'source restored for missing file' 0 invoke sync v1.2.3
rm "$source/public/images/file name.txt"
check 'missing shared file is detected' 1 invoke check
assert_text 'missing file is named' 'Only in actual/images: file name.txt' "$TMP/out"

reset_source
check 'source restored for missing directory' 0 invoke sync v1.2.3
rm -rf "$repo/WebContent/fonts"
check 'missing shared directory is detected' 1 invoke check
assert_text 'missing directory is named' 'actual/fonts' "$TMP/out"

index_drift() {
  local name=$1 edit=$2 expected=$3
  reset_source
  check "source restored for $name" 0 invoke sync v1.2.3
  python3 -I - "$repo/WebContent/index.html" "$edit" <<'PYEDIT'
import pathlib
import sys
path = pathlib.Path(sys.argv[1])
text = path.read_text()
edit = sys.argv[2]
if edit == 'html':
    text = text.replace('<html>', '<body>', 1)
elif edit == 'features':
    text = text.replace(", features: ['resume', 'redraw', 'undo', 'changeSettings', 'Moves', 'GameResult', 'Type3']", '', 1)
elif edit == 'newline':
    text += '\n'
elif edit == 'version':
    text = text.replace('func.js?v=v1.2.3', 'func.js', 1)
path.write_text(text)
PYEDIT
  check "$name is detected" 1 invoke check
  assert_text "$name is reported" "$expected" "$TMP/out"
}
index_drift 'index opening tag change' html 'actual WebContent/index.html'
index_drift 'index features removal' features 'actual WebContent/index.html'
index_drift 'index trailing newline' newline 'actual WebContent/index.html'
index_drift 'file version removal' version 'actual WebContent/index.html'

reset_source
check 'source restored for unknown entries' 0 invoke sync v1.2.3
printf 'keep\n' > "$repo/WebContent/kept.txt"
before=$(snapshot); version_before=$(cat "$repo/scripts/shared-page.version")
for entry in 'unknown file.txt' '.unknown-dir'; do
  if [[ $entry == .* ]]; then mkdir "$source/public/$entry"; else printf 'unknown\n' > "$source/public/$entry"; fi
  check "unknown source entry $entry fails sync" 1 invoke sync v2.0.0
  assert_text "unknown source entry $entry is named" "unknown entry in source public/: $entry" "$TMP/out"
  check "unknown source entry $entry fails check" 1 invoke check
  assert_text "unknown source entry $entry is named on check" "unknown entry in source public/: $entry" "$TMP/out"
  [ "$(snapshot)" = "$before" ] && [ "$(cat "$repo/scripts/shared-page.version")" = "$version_before" ] && { echo "ok - unknown $entry preserves state"; PASS=$((PASS+1)); } || { echo "FAIL - unknown $entry changed state"; FAIL=$((FAIL+1)); }
  if [[ $entry == .* ]]; then rmdir "$source/public/$entry"; else rm "$source/public/$entry"; fi
done

reset_source
mkdir -p "$repo/WebContent/js"; printf 'old\n' > "$repo/WebContent/js/old.txt"; printf 'keep\n' > "$repo/WebContent/404.html"
check 'sync removes stale shared files' 0 invoke sync v1.2.3
[ ! -e "$repo/WebContent/js/old.txt" ] && [ "$(cat "$repo/WebContent/404.html")" = keep ] && [ "$(cat "$repo/scripts/shared-page.version")" = v1.2.3 ] && { echo 'ok - sync cleans shared files, keeps 404, and writes version'; PASS=$((PASS+1)); } || { echo 'FAIL - sync cleanup or version'; FAIL=$((FAIL+1)); }

echo "$PASS passed, $FAIL failed"
[ "$FAIL" -eq 0 ]
