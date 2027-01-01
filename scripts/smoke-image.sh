#!/usr/bin/env bash
# Check the shared page, session game flow, cache headers, and shutdown.
# Usage: smoke-image.sh <image>
set -euo pipefail

image=${1:?image is required}
id=''
cookie=''
cleanup() {
  local rc=$?
  if [[ $rc -ne 0 && -n $id ]]; then docker logs "$id" >&2 || true; fi
  if [[ -n $cookie ]]; then rm -f "$cookie"; fi
  if [[ -n $id ]]; then docker rm -f "$id" >/dev/null 2>&1 || true; fi
  exit "$rc"
}
trap cleanup EXIT
fail() { echo "smoke-image: $1" >&2; exit 1; }
# Usage: check_secure_headers <file with reply headers> <name of the reply>
check_secure_headers() {
  tr -d '\r' < "$1" | grep -qix 'x-content-type-options: nosniff' || fail "$2 has X-Content-Type-Options: nosniff"
  tr -d '\r' < "$1" | grep -qix 'referrer-policy: same-origin' || fail "$2 has Referrer-Policy: same-origin"
}

version=0123456789abcdef0123456789abcdef01234567
id=$(docker run -d --tmpfs /tmp:mode=1777 --memory=512m --cpus=0.5 -e RENDER_GIT_COMMIT="$version" -p 127.0.0.1::8080 "$image")
base="http://$(docker port "$id" 8080/tcp | head -n 1)"
cookie=$(mktemp)
get_with_retry() { curl -fsS --max-time 10 --retry 10 --retry-delay 1 --retry-all-errors "$@"; }
version_body=$(get_with_retry "$base/version")
[[ $version_body == "$version" ]] || fail '/version returns RENDER_GIT_COMMIT'
version_headers=$(mktemp)
curl -fsS --max-time 10 -D "$version_headers" -o /dev/null "$base/version"
grep -qi '^content-type: text/plain;charset=utf-8' "$version_headers" || grep -qi '^content-type: text/plain; charset=utf-8' "$version_headers" || fail '/version has text/plain; charset=utf-8'
grep -qi '^cache-control: no-store' "$version_headers" || fail '/version has Cache-Control: no-store'
! grep -qi '^set-cookie:' "$version_headers" || fail '/version does not set a cookie'
check_secure_headers "$version_headers" '/version'
rm -f "$version_headers"

page=$(get_with_retry -c "$cookie" -b "$cookie" "$base/")
[[ $page == *'Reversi.start('* ]] || fail 'root page contains Reversi.start'
[[ $page == *'players: 4'* ]] || fail 'root page configures four players'
script_headers=$(mktemp)
script=$(curl -fsS --max-time 10 -D "$script_headers" "$base/js/func.js")
[[ $script == *reversiPlay* ]] || fail 'js/func.js contains reversiPlay'
markup=$(curl -fsS --max-time 10 "$base/js/markup.js")
[[ $markup == *reversi_field* ]] || fail 'js/markup.js contains reversi_field'
[[ $(curl -sSI --max-time 10 "$base/" | tr -d '\r' | grep -i '^cache-control:' | tail -n 1) == 'Cache-Control: no-cache' ]] || fail 'root has Cache-Control: no-cache'
grep -qi '^cache-control: no-cache' "$script_headers" || fail 'js/func.js has Cache-Control: no-cache'
check_secure_headers "$script_headers" 'js/func.js'
root_headers=$(mktemp)
curl -sSI --max-time 10 "$base/" > "$root_headers"
check_secure_headers "$root_headers" 'root'
rm -f "$root_headers"
last_modified=$(tr -d '\r' < "$script_headers" | awk 'BEGIN{IGNORECASE=1} /^Last-Modified:/ {sub(/^[^:]*: /, ""); print; exit}')
[[ -n $last_modified && $last_modified != *'1980'* ]] || fail 'js/func.js Last-Modified is not 1980'
rm -f "$script_headers"

fresh=$(mktemp)
status=$(curl -sS --max-time 10 -o /dev/null -w '%{http_code}' -c "$fresh" -b "$fresh" -d 'func=reversiPlay&y=1&x=3' "$base/FrontController")
[[ $status == 409 ]] || fail 'new session reversiPlay returns 409'
status=$(curl -sS --max-time 10 -o /dev/null -w '%{http_code}' -c "$fresh" -b "$fresh" -d 'func=reset' "$base/FrontController")
[[ $status == 409 ]] || fail 'new session reset returns 409'
rm -f "$fresh"
para='{"mMode":1,"mType":2,"mPlayer":1,"mAssist":1,"mGameSpd":0,"mEndAnim":1,"mMasuCntMenu":0,"mMasuCnt":8,"mPlayCpuInterVal":0,"mPlayDrawInterVal":0,"mEndDrawInterVal":100,"mEndInterVal":500,"mTheme":"Cerulean","mPlayerColor1":"#000000","mPlayerColor2":"#ffffff","mPlayerColor3":"#0000ff","mPlayerColor4":"#ff0000","mBackGroundColor":"#00ff00","mBorderColor":"#000000"}'
cookie_headers=$(mktemp)
start=$(curl -fsS --max-time 10 -D "$cookie_headers" -c "$cookie" -b "$cookie" --data-urlencode 'func=setSetting' --data-urlencode "para=$para" "$base/FrontController")
[[ $start == *'[SUCCESS]'* ]] || fail 'setSetting succeeds'
[[ $start == *'プレイヤー4 = 4'* ]] || fail 'a new game has four players'
set_cookie=$(tr -d '\r' < "$cookie_headers" | grep -i '^Set-Cookie: JSESSIONID=' | head -n 1)
[[ $set_cookie == *HttpOnly* && $set_cookie == *SameSite=Lax* && $set_cookie != *Secure* ]] || fail 'plain session cookie has HttpOnly and SameSite=Lax without Secure'
check_secure_headers "$cookie_headers" 'FrontController'
rm -f "$cookie_headers"
forwarded_cookie=$(mktemp)
forwarded_headers=$(mktemp)
forwarded_start=$(curl -fsS --max-time 10 -D "$forwarded_headers" -c "$forwarded_cookie" -b "$forwarded_cookie" -H 'X-Forwarded-Proto: https' --data-urlencode 'func=setSetting' --data-urlencode "para=$para" "$base/FrontController")
[[ $forwarded_start == *'[SUCCESS]'* ]] || fail 'forwarded setSetting succeeds'
forwarded_set_cookie=$(tr -d '\r' < "$forwarded_headers" | grep -i '^Set-Cookie: JSESSIONID=' | head -n 1)
[[ $forwarded_set_cookie == *HttpOnly* && $forwarded_set_cookie == *SameSite=Lax* && $forwarded_set_cookie == *Secure* ]] || fail 'forwarded session cookie has Secure'
rm -f "$forwarded_cookie" "$forwarded_headers"
external_status=$(curl -sS --max-time 10 -o /dev/null -w '%{http_code}' -c "$cookie" -b "$cookie" -H 'Origin: https://example.com' -d 'func=reset' "$base/FrontController")
[[ $external_status == 403 ]] || fail 'external Origin reset returns 403'
local_status=$(curl -sS --max-time 10 -o /dev/null -w '%{http_code}' -c "$cookie" -b "$cookie" -H "Origin: https://$(docker port "$id" 8080/tcp | head -n 1)" -d 'func=reset' "$base/FrontController")
[[ $local_status != 403 ]] || fail 'same Host Origin reset is allowed'
play=$(curl -fsS --max-time 10 -c "$cookie" -b "$cookie" -d 'func=reversiPlay&y=1&x=3' "$base/FrontController")
[[ $play == *'[SUCCESS]'* && $play == *DrawSingle* ]] || fail 'the first move y=1 x=3 succeeds and draws'
invalid=$(curl -fsS --max-time 10 -c "$cookie" -b "$cookie" -d 'func=reversiPlay&y=1&x=3' "$base/FrontController")
[[ $invalid == *'そのマスには置けません'* ]] || fail 'repeated move y=1 x=3 is refused'

start_time=$(date +%s)
docker stop --time 10 "$id" >/dev/null
elapsed=$(( $(date +%s) - start_time ))
[[ $elapsed -le 10 ]] || fail 'container stops within 10 seconds'
exit_code=$(docker inspect -f '{{.State.ExitCode}}' "$id")
[[ $exit_code != 137 ]] || fail 'container exits without SIGKILL'
echo "$image passed the image smoke check"
