#!/bin/bash

set -euo pipefail

: "${VERSION:?Missing release version}"

printf '%s' "$GPG_PRIVATE_SUBKEY" | gpg --batch --yes --import
gpg -k

echo "Deploying $VERSION to Central Portal"

./mvnw \
    -s settings.xml \
    -Pcentral \
    -Dmaven.test.skip=true \
    -Dgpg.keyname="$GPG_SUBKEYID" \
    clean deploy -B
