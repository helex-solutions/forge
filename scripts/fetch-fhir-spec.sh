#!/usr/bin/env bash
#
# fetch-fhir-spec.sh — download a FHIR definitions bundle for forge-gen.
#
# Writes the bundle into .scratch/ (gitignored) at the repository root.
# Used as input to scripts/generate-models.sh.
#
# Cross-platform: macOS bash 3.2 and Ubuntu. Requires `curl`.

set -euo pipefail

SCRIPT_DIR="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"
REPO_ROOT="$(cd -- "${SCRIPT_DIR}/.." && pwd)"
SCRATCH_DIR="${REPO_ROOT}/.scratch"

VERSION=""

usage() {
    cat <<EOF
Usage: $(basename "$0") --version R4|R5|R6 [-h|--help]

Download the official FHIR definitions bundle (definitions.json.zip) for the
chosen release into ${SCRATCH_DIR}/. The bundle is NOT committed to git.

Options:
  --version VER   Which FHIR release to fetch: R4, R5, or R6 (current build).
  -h, --help      Show this help and exit.

Examples:
  $(basename "$0") --version R5
  $(basename "$0") --version R4
EOF
}

while [ $# -gt 0 ]; do
    case "$1" in
        -h|--help) usage; exit 0 ;;
        --version)
            if [ $# -lt 2 ]; then
                echo "error: --version requires a value" >&2
                exit 2
            fi
            VERSION="$2"
            shift 2
            ;;
        *)
            echo "error: unknown argument: $1" >&2
            usage >&2
            exit 2
            ;;
    esac
done

if [ -z "${VERSION}" ]; then
    echo "error: --version is required" >&2
    usage >&2
    exit 2
fi

case "${VERSION}" in
    R4|r4) URL="https://hl7.org/fhir/R4/definitions.json.zip"; OUT="fhir-r4-definitions.json.zip" ;;
    R5|r5) URL="https://hl7.org/fhir/R5/definitions.json.zip"; OUT="fhir-r5-definitions.json.zip" ;;
    R6|r6) URL="https://build.fhir.org/definitions.json.zip";  OUT="fhir-r6-definitions.json.zip" ;;
    *)
        echo "error: unsupported version: ${VERSION} (expected R4, R5, or R6)" >&2
        exit 2
        ;;
esac

mkdir -p "${SCRATCH_DIR}"
OUT_PATH="${SCRATCH_DIR}/${OUT}"

if [ -f "${OUT_PATH}" ]; then
    echo "==> Bundle already present: ${OUT_PATH}"
    echo "    Delete it if you want to re-download."
    exit 0
fi

if ! command -v curl >/dev/null 2>&1; then
    echo "error: curl is required" >&2
    exit 1
fi

echo "==> Downloading ${URL}"
echo "    -> ${OUT_PATH}"
curl -fsSL "${URL}" -o "${OUT_PATH}.tmp"
mv "${OUT_PATH}.tmp" "${OUT_PATH}"

SIZE=$(wc -c < "${OUT_PATH}" | tr -d ' ')
echo "==> Done (${SIZE} bytes)"
echo
echo "Next step — generate models from this bundle:"
echo "  ${SCRIPT_DIR}/generate-models.sh --input ${OUT_PATH} --version ${VERSION}"
