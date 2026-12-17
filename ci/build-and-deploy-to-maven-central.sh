#!/bin/bash

set -euo pipefail

VERSION=$(./mvnw org.apache.maven.plugins:maven-help-plugin:2.1.1:evaluate -Dexpression=project.version -o | grep -v INFO)

if [[ $VERSION =~ [^.*-SNAPSHOT$] ]] ; then

  echo "Cannot deploy a snapshot: $VERSION"
  exit 1
fi

if [[ $VERSION =~ [^(\d+\.)+(RC(\d+)|M(\d+)|RELEASE)$] ]] ; then

  printf '%s' "$GPG_PRIVATE_SUBKEY" | gpg --batch --yes --import
  gpg -k

  #
  # Stage on Maven Central
  #
  echo "Staging $VERSION to Maven Central"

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

