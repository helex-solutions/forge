#!/usr/bin/env bash
#
# generate-models.sh — wrapper around `./gradlew :forge-gen:run`.
#
# Invokes forge-gen with the standard arguments, pointing at a downloaded FHIR
# spec bundle (use fetch-fhir-spec.sh first) or a locally supplied IG package.
# Output is written under forge-core/src/main/java/ so the generator's diff
# appears as a normal PR.
#
# Cross-platform: macOS bash 3.2 and Ubuntu.

set -euo pipefail

SCRIPT_DIR="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"
REPO_ROOT="$(cd -- "${SCRIPT_DIR}/.." && pwd)"

INPUT=""
VERSION=""
IG_BASE=""
ONLY=""
RELEASES=""
RELEASE_TYPES=""
OUTPUT="${REPO_ROOT}/forge-core/src/main/java"

usage() {
    cat <<EOF
Usage: $(basename "$0") --input PATH [--version R4|R5|R6] [--ig-base NAME]
                        [--release VER=PATH]... [--release-types TYPES] [--only TYPES]
                        [--output DIR] [-h|--help]

Run forge-gen against a FHIR definitions bundle or an Implementation Guide
package and write generated Java sources into forge-core.

Options:
  --input PATH    FHIR definitions.json.zip, a StructureDefinition JSON file, or a
                  folder of them (the package folder of a FHIR core package). Required.
  --version VER   The FHIR release of --input (R4, R5, or R6); checked against the
                  definitions. Optional.
  --release VER=PATH
                  A further release and its definitions: each emitted resource it also
                  has gets that shape as a nested class (Encounter.R4). Repeatable.
  --release-types TYPES
                  Comma-separated type names that get a release class; without it
                  every emitted resource the further release has gets one.
  --only TYPES    Comma-separated type names; the rest of the input is skipped.

Paths must not contain spaces (they are passed through Gradle's --args), and a
relative path is resolved from the repository root.
  --ig-base NAME  IG sub-package discriminator (e.g. helex, ee, hl7). Optional.
  --output DIR    Output root (default: forge-core/src/main/java).
  -h, --help      Show this help and exit.

Examples:
  $(basename "$0") --input .scratch/fhir-r5-definitions.json.zip --version R5
  $(basename "$0") --input ./helex-ig.tgz --ig-base helex
  $(basename "$0") --input ~/.fhir/packages/hl7.fhir.r5.core#5.0.0/package --version R5 \\
      --release R4=~/.fhir/packages/hl7.fhir.r4.core#4.0.1/package \\
      --release-types Encounter --output .scratch/gen-r5
EOF
}

while [ $# -gt 0 ]; do
    case "$1" in
        -h|--help) usage; exit 0 ;;
        --input)
            [ $# -ge 2 ] || { echo "error: --input requires a value" >&2; exit 2; }
            INPUT="$2"; shift 2 ;;
        --version)
            [ $# -ge 2 ] || { echo "error: --version requires a value" >&2; exit 2; }
            VERSION="$2"; shift 2 ;;
        --ig-base)
            [ $# -ge 2 ] || { echo "error: --ig-base requires a value" >&2; exit 2; }
            IG_BASE="$2"; shift 2 ;;
        --only)
            [ $# -ge 2 ] || { echo "error: --only requires a value" >&2; exit 2; }
            ONLY="$2"; shift 2 ;;
        --release)
            [ $# -ge 2 ] || { echo "error: --release requires a value (R4=PATH)" >&2; exit 2; }
            case "$2" in
                *=*) ;;
                *) echo "error: --release wants VER=PATH, got: $2" >&2; exit 2 ;;
            esac
            RELEASE_PATH="${2#*=}"
            case "${RELEASE_PATH}" in
                "~/"*) RELEASE_PATH="${HOME}/${RELEASE_PATH#"~/"}" ;;
            esac
            [ -e "${RELEASE_PATH}" ] || { echo "error: release definitions not found: ${RELEASE_PATH}" >&2; exit 1; }
            RELEASES="${RELEASES} --release ${2%%=*}=${RELEASE_PATH}"; shift 2 ;;
        --release-types)
            [ $# -ge 2 ] || { echo "error: --release-types requires a value" >&2; exit 2; }
            RELEASE_TYPES="$2"; shift 2 ;;
        --output)
            [ $# -ge 2 ] || { echo "error: --output requires a value" >&2; exit 2; }
            OUTPUT="$2"; shift 2 ;;
        *)
            echo "error: unknown argument: $1" >&2
            usage >&2
            exit 2
            ;;
    esac
done

if [ -z "${INPUT}" ]; then
    echo "error: --input is required" >&2
    usage >&2
    exit 2
fi

if [ ! -e "${INPUT}" ]; then
    echo "error: input not found: ${INPUT}" >&2
    exit 1
fi

mkdir -p "${OUTPUT}"

ARGS="--input ${INPUT} --output ${OUTPUT}"
if [ -n "${VERSION}" ]; then
    ARGS="${ARGS} --version ${VERSION}"
fi
if [ -n "${IG_BASE}" ]; then
    ARGS="${ARGS} --ig-base ${IG_BASE}"
fi
if [ -n "${ONLY}" ]; then
    ARGS="${ARGS} --only ${ONLY}"
fi
ARGS="${ARGS}${RELEASES}"
if [ -n "${RELEASE_TYPES}" ]; then
    ARGS="${ARGS} --release-types ${RELEASE_TYPES}"
fi

echo "==> Running forge-gen"
echo "    input  : ${INPUT}"
echo "    version: ${VERSION:-<unset>}"
echo "    ig-base: ${IG_BASE:-<unset>}"
echo "    only   : ${ONLY:-<all>}"
echo "    release:${RELEASES:- <none>}"
echo "    output : ${OUTPUT}"
echo

(
    cd "${REPO_ROOT}"
    ./gradlew :forge-gen:run --args="${ARGS}"
)

echo
echo "Review the generated diff with:"
echo "  cd ${REPO_ROOT} && git status && git diff forge-core/src/main/java"
