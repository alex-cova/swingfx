#!/usr/bin/env bash
#
# SwingFx Import Migration Wrapper
#

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PYTHON_EXEC="python3"

if ! command -v "$PYTHON_EXEC" &> /dev/null; then
    echo "Error: python3 is required to run the SwingFx migration tool." >&2
    exit 1
fi

"$PYTHON_EXEC" "$SCRIPT_DIR/migrate_to_swingfx.py" "$@"
