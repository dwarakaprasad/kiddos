#!/usr/bin/env bash
# Proves that every build check fails when it should.
#
# Each case adds deliberate violations to a copy of the project and runs the real build. The build
# must fail and report every line of the case's "expect" file, so a build that breaks for another
# reason does not count. Violations that one build can report together share a case.
#
# Usage: config/checks/verify-checks.sh [case ...]     JOBS=n sets how many run at once.
set -euo pipefail

root=$(cd "$(dirname "$0")/../.." && pwd)
cases=$root/config/checks/cases
work=$(mktemp -d)
trap 'rm -rf "$work"' EXIT

run_case() {
  local name=$1 from=$cases/$1 copy=$work/$1 log=$work/$1.log
  if [[ ! -s $from/phase || ! -s $from/expect ]]; then
    echo "INCOMPLETE    $name: needs a phase and an expect file"
    return 1
  fi
  mkdir -p "$copy"
  (cd "$root" && tar -cf - --exclude=target --exclude=node_modules --exclude=.stryker-tmp --exclude=.git --exclude=config/checks .) | tar -xf - -C "$copy"
  if [[ -d $from/files ]]; then cp -R "$from/files/." "$copy/"; fi
  if [[ -f $from/change.sh ]]; then (cd "$copy" && bash -eu "$from/change.sh"); fi

  # The phase, and any Maven options that keep the case short.
  local phase
  read -ra phase <"$from/phase"
  if (cd "$copy" && ./mvnw -B -ntp "${phase[@]}") >"$log" 2>&1; then
    echo "NOT CAUGHT    $name: the build passed"
    return 1
  fi
  local expected missing=0
  while IFS= read -r expected; do
    if ! grep -qE -e "$expected" "$log"; then
      echo "NOT REPORTED  $name: '$expected'"
      missing=1
    fi
  done <"$from/expect"
  if ((missing)); then
    grep -E 'ERROR|WARN' "$log" | head -12 | cut -c1-300
    return 1
  fi
  echo "caught        $name"
}
export -f run_case
export root cases work
# These builds are short, so skip the JVM's slower optimisation work.
export MAVEN_OPTS="${MAVEN_OPTS:-} -XX:TieredStopAtLevel=1 -XX:+UseSerialGC"

if [[ $# -eq 0 ]]; then set -- $(ls "$cases"); fi
# Downloads Node.js and the packages once. Otherwise cases running together would all fetch them.
export npm_config_prefer_offline=true
if [[ $* == *frontend* || $* == *application* ]]; then
  (cd "$root" && ./mvnw -B -ntp -q compile -pl frontend -am)
fi
printf '%s\n' "$@" | xargs -P "${JOBS:-3}" -I{} bash -c 'run_case "$1"' _ {}
echo "All $# cases fail when they should."
