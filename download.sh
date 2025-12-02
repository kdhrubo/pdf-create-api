#!/usr/bin/env bash
set -euo pipefail

TEMPLATE_NAME=${1:-congrats}
DATA_JSON=${2:-'{"firstName":"Ada","lastName":"Lovelace","dateOfBirth":"1815-12-10"}'}
API_URL=${3:-http://localhost:8080/api/v1/pdf}
OUTPUT_FILE=${4:-download.pdf}
if ! command -v curl >/dev/null 2>&1; then
  echo "curl is required to run this script." >&2
  exit 1
fi

PAYLOAD_FILE="$(mktemp)"

cat > "$PAYLOAD_FILE" <<EOF
{
  "template": "$TEMPLATE_NAME",
  "variables": $DATA_JSON
}
EOF

curl --fail --silent --show-error \
  -X POST "$API_URL" \
  -H "Content-Type: application/json" \
  --data-binary @"$PAYLOAD_FILE" \
  --output "$OUTPUT_FILE"

rm -f "$PAYLOAD_FILE"
echo "PDF saved to $OUTPUT_FILE"
