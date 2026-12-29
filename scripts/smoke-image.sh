#!/usr/bin/env bash
# Check the page, session game flow, and graceful shutdown.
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

# Render replaces /tmp when it starts the image, so files put there are lost.
id=$(docker run -d --tmpfs /tmp:mode=1777 --memory=512m --cpus=0.5 -p 127.0.0.1::8080 "$image")
base="http://$(docker port "$id" 8080/tcp | head -n 1)"
cookie=$(mktemp)

get_with_retry() {
  curl -fsS --max-time 10 --retry 10 --retry-delay 1 --retry-all-errors "$@"
}
page=$(get_with_retry -c "$cookie" -b "$cookie" "$base/")
[[ $page == *reversi_field* ]] || fail 'root page contains reversi_field'
script=$(curl -fsS --max-time 10 "$base/js/func.min.js")
[[ $script == *reversiPlay* ]] || fail 'js/func.min.js contains reversiPlay'
last_modified=$(curl -fsSI --max-time 10 "$base/js/func.min.js" | tr -d '\r' | grep -i '^last-modified:') || fail 'js/func.min.js has Last-Modified'
[[ $last_modified != *' 1980 '* ]] || fail 'js/func.min.js is not dated 1980'

reset=$(curl -fsS --max-time 10 -c "$cookie" -b "$cookie" -d 'func=reset' "$base/FrontController")
[[ $reset == *'[SUCCESS]'* ]] || fail 'reset succeeds'
[[ $reset == *'プレイヤー4 = 4'* ]] || fail 'a new game has four players'
# On the default 12x12 board, y=2 x=4 is a legal first move for black.
play=$(curl -fsS --max-time 10 -c "$cookie" -b "$cookie" -d 'func=reversiPlay&y=2&x=4' "$base/FrontController")
[[ $play == *'[SUCCESS]'* && $play == *DrawSingle* ]] || fail 'the first move succeeds and draws'
invalid=$(curl -fsS --max-time 10 -c "$cookie" -b "$cookie" -d 'func=reversiPlay&y=2&x=4' "$base/FrontController")
[[ $invalid == *'そのマスには置けません'* ]] || fail 'a repeated move is refused'

start=$(date +%s)
docker stop --time 10 "$id" >/dev/null
elapsed=$(( $(date +%s) - start ))
[[ $elapsed -le 10 ]] || fail 'container stops within 10 seconds'
exit_code=$(docker inspect -f '{{.State.ExitCode}}' "$id")
[[ $exit_code != 137 ]] || fail 'container exits without SIGKILL'
echo "$image passed the image smoke check"
