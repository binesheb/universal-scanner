#!/usr/bin/env bash
set -euo pipefail
if [[ $# != 3 || ! -f $1 || ! $2 =~ ^[[:xdigit:]]{64}$ || ! $3 =~ ^[1-9][0-9]*$ ]]; then
    echo "Usage: bash scripts/verify-release-apk.sh APK EXPECTED_CERT_SHA256 EXPECTED_VERSION_CODE" >&2
    exit 1
fi
apk=$(realpath -- "$1")
certs=$(apksigner verify -Werr --verbose --print-certs "$apk")
[[ "$(printf '%s\n' "$certs" | sed -nE 's/^Number of signers: ([0-9]+)$/\1/p')" == 1 ]] || { echo "Expected exactly one signer" >&2; exit 1; }
digest=$(printf '%s\n' "$certs" | sed -nE 's/^(Signer #[0-9]+|V2 Signer:) certificate SHA-256 digest: ([[:xdigit:]]{64})$/\2/p')
[[ "${digest,,}" == "${2,,}" ]] || { echo "Unexpected signing certificate" >&2; exit 1; }
package=$(apkanalyzer manifest application-id "$apk")
[[ "$package" == "com.binesheb.universalscanner" ]] || { echo "Unexpected app ID" >&2; exit 1; }
version=$(apkanalyzer manifest version-code "$apk")
[[ "$version" == "$3" ]] || { echo "Unexpected version code" >&2; exit 1; }
echo "APK signature, package and version verified"
