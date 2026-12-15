#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
DEST="$ROOT/build/upstream-libs"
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
	'https://github.com/GTNewHorizons/Railcraft/releases/download/9.18.2/Railcraft-9.18.2-dev.jar' \
	'Railcraft-9.18.2-dev.jar' \
	'a45bb95982727342c9fbef34cc1e9f2d0d32180c33e3dda8173c523467bbbbe9'
download_verified \
	'https://github.com/GTNewHorizons/Railcraft/releases/download/9.18.2/Railcraft-9.18.2.jar' \
	'Railcraft-9.18.2.jar' \
	'791d13ff37125544327445735dd63002bedc037fda5e18ed3268c017e82bb66f'
download_verified \
	'https://github.com/Max-Haswell/EventHelper/releases/download/1.7.10-1.13.8/EventHelper-v1.13.8-dev.jar' \
	'EventHelper-v1.13.8-dev.jar' \
	'd001f0891577a937b6ef565774d7ff5180c792010fcd0d1af37d4bd63a6a841f'
