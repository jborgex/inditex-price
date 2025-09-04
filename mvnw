#!/usr/bin/env bash
set -euo pipefail

MVN_CMD="mvn"
if command -v ${MVN_CMD} >/dev/null 2>&1; then
  exec ${MVN_CMD} "$@"
fi

# If mvn is not available, download a lightweight Maven distribution into .mvn/apache-maven and run it.
MVN_VERSION="3.9.4"
MVN_DIR=".mvn/apache-maven-${MVN_VERSION}"
if [ ! -d "${MVN_DIR}" ]; then
  echo "Maven not found. Attempting to download Apache Maven ${MVN_VERSION} to ${MVN_DIR} (requires curl & tar) ..."
  mkdir -p .mvn
  TARFILE=".mvn/apache-maven-${MVN_VERSION}-bin.tar.gz"
  if command -v curl >/dev/null 2>&1; then
    curl -sSL -o "${TARFILE}" "https://downloads.apache.org/maven/maven-3/${MVN_VERSION}/binaries/apache-maven-${MVN_VERSION}-bin.tar.gz"
  elif command -v wget >/dev/null 2>&1; then
    wget -q -O "${TARFILE}" "https://downloads.apache.org/maven/maven-3/${MVN_VERSION}/binaries/apache-maven-${MVN_VERSION}-bin.tar.gz"
  else
    echo "Neither curl nor wget available. Please install Maven manually: https://maven.apache.org/install.html"
    exit 2
  fi
  tar -C .mvn -xzf "${TARFILE}"
  rm -f "${TARFILE}"
fi

exec "${MVN_DIR}/bin/mvn" "$@"
