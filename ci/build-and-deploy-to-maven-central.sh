#!/bin/bash

set -euo pipefail

VERSION=$(./mvnw org.apache.maven.plugins:maven-help-plugin:2.1.1:evaluate -Dexpression=project.version -o | grep -v INFO)

if [[ $VERSION == *-SNAPSHOT ]] ; then

  echo "Cannot deploy a snapshot: $VERSION"
  exit 1
fi

if [[ $VERSION =~ ^[0-9]+\.[0-9]+\.[0-9]+\.(RC[0-9]+|M[0-9]+|RELEASE)$ ]] ; then

  printf '%s' "$GPG_PRIVATE_SUBKEY" | gpg --batch --yes --import
  gpg -k

  echo "Deploying $VERSION to Central Portal"

  ./mvnw \
      -s settings.xml \
      -Pcentral \
      -Dmaven.test.skip=true \
      -Dgpg.keyname="$GPG_SUBKEYID" \
      clean deploy -B
else

  echo "Not a release: $VERSION"
  exit 1
fi

