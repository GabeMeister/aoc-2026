#!/usr/bin/env bash
# Start a new Advent of Code day from the templates, e.g. ./new-day.sh 4
# Files go in the folder for the year set in src/aoc/util.clj.
set -euo pipefail
cd "$(dirname "$0")"

[[ "${1:-}" =~ ^[0-9]+$ ]] || { echo "usage: $0 <day number>" >&2; exit 1; }
n=$((10#$1))
nn=$(printf '%02d' "$n")
year=$(sed -n 's/^(def year \([0-9]\{4\}\))$/\1/p' src/aoc/util.clj)
[[ -n "$year" ]] || { echo "couldn't find (def year ...) in src/aoc/util.clj" >&2; exit 1; }

src="src/aoc/y$year/day$nn.clj"
test="test/aoc/y$year/day${nn}_test.clj"

for f in "$src" "$test"; do
  [[ -e "$f" ]] && { echo "$f already exists, not overwriting" >&2; exit 1; }
done

mkdir -p "$(dirname "$src")" "$(dirname "$test")"
sed "s/yYYYY/y$year/g; s/dayNN/day$nn/g; s/(u\/input N)/(u\/input $n)/g" templates/day.clj > "$src"
sed "s/yYYYY/y$year/g; s/dayNN/day$nn/g" templates/day_test.clj > "$test"
echo "Created $src and $test"
code "$src" 2>/dev/null || true
