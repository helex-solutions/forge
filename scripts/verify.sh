#!/usr/bin/env bash
#
# verify.sh — run the full verification pipeline before opening a PR.
#
# Steps:
#   1. spotlessCheck (formatting)
#   2. build (compile + tests for all subprojects)
#   3. publishToMavenLocal (produces the jars consumers depend on)
#   4. Smoke-run forge-gen CLI to prove the application wiring works
#
# Use --apply-formatting to run spotlessApply before the check.
# Use --skip-publish to skip step 3 if you only want a compile+test pass.
#
# Cross-platform: macOS bash 3.2 and Ubuntu.

set -euo pipefail

SCRIPT_DIR="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"
REPO_ROOT="$(cd -- "${SCRIPT_DIR}/.." && pwd)"

APPLY=0
SKIP_PUBLISH=0

usage() {
    cat <<EOF
Usage: $(basename "$0") [--apply-formatting] [--skip-publish] [-h|--help]

Run the full Forge verification pipeline: spotless, build, publishToMavenLocal,
and a smoke-run of forge-gen.

Options:
  --apply-formatting   Run 'spotlessApply' first, then 'spotlessCheck'.
  --skip-publish       Skip 'publishToMavenLocal' (compile+test only).
  -h, --help           Show this help and exit.

Prerequisites: JDK 25. Everything Forge builds against is on Maven Central.
EOF
}

while [ $# -gt 0 ]; do
    case "$1" in
        -h|--help) usage; exit 0 ;;
        --apply-formatting) APPLY=1; shift ;;
        --skip-publish) SKIP_PUBLISH=1; shift ;;
        *)
            echo "error: unknown argument: $1" >&2
            usage >&2
            exit 2
            ;;
    esac
done

cd "${REPO_ROOT}"

if [ "${APPLY}" -eq 1 ]; then
    echo "==> spotlessApply"
    ./gradlew spotlessApply
    echo
fi

echo "==> spotlessCheck"
./gradlew spotlessCheck
echo

echo "==> build"
./gradlew build
echo

if [ "${SKIP_PUBLISH}" -eq 0 ]; then
    echo "==> publishToMavenLocal"
    ./gradlew publishToMavenLocal
    echo

    echo "==> Verifying published artifacts"
    VERSION="$(awk -F= '/^version=/ {print $2}' "${REPO_ROOT}/gradle.properties")"
    if [ -z "${VERSION}" ]; then
        echo "error: could not read version= from gradle.properties" >&2
        exit 1
    fi
    FAIL=0
    for artifact in forge-model forge-core forge-hl7-extensions forge-gen; do
        JAR="${HOME}/.m2/repository/org/helex/forge/${artifact}/${VERSION}/${artifact}-${VERSION}.jar"
        if [ -f "${JAR}" ]; then
            echo "    OK  ${JAR}"
        else
            echo "    MISSING ${JAR}" >&2
            FAIL=1
        fi
    done
    if [ "${FAIL}" -ne 0 ]; then
        echo "error: publishing verification failed" >&2
        exit 1
    fi
    echo
fi

echo "==> Smoke-running forge-gen CLI (--help)"
./gradlew :forge-gen:run --args="--help" -q
echo

echo "==> All checks passed"
