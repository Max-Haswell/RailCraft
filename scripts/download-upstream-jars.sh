#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
DEST="$ROOT/.upstream-libs"
mkdir -p "$DEST"

download_verified() {
	local url="$1" name="$2" expected_sha256="$3"
	local target="$DEST/$name" temporary="$DEST/$name.part"
	printf 'Downloading %s\n' "$name"
	curl --fail --location --silent --show-error --retry 3 --retry-delay 2 "$url" --output "$temporary"
	printf '%s  %s\n' "$expected_sha256" "$temporary" | sha256sum --check --status || {
		echo "SHA-256 verification failed for $name" >&2
		rm -f "$temporary"
		exit 1
	}
	mv "$temporary" "$target"
}

download_verified \
	'https://github.com/GTNewHorizons/Railcraft/releases/download/9.18.3/Railcraft-9.18.3-dev.jar' \
	'Railcraft-9.18.3-dev.jar' \
	'68515ca4034c530d66fedec403267091d8e7314e44b9b8caf24d15fdc902fa6b'
download_verified \
	'https://github.com/GTNewHorizons/Railcraft/releases/download/9.18.3/Railcraft-9.18.3.jar' \
	'Railcraft-9.18.3.jar' \
	'72af4707f8d36830b559005a3c931c93425ce8cde4f1077069e61defb67a5d9f'
download_verified \
	'https://github.com/Max-Haswell/EventHelper/releases/download/v1.13.8/EventHelper-v1.13.8-dev.jar' \
	'EventHelper-v1.13.8-dev.jar' \
	'd001f0891577a937b6ef565774d7ff5180c792010fcd0d1af37d4bd63a6a841f'
