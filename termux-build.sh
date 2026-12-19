#!/bin/bash
export JAVA_OPTS="-Xms512m -Xmx1g"
export GRADLE_USER_HOME="$(pwd)/.gradle"

if [ -z "$JAVA_HOME" ] && [ -x "${PWD}/jdk/bin/java" ]; then
  export JAVA_HOME="${PWD}/jdk"
fi

if [ -f "./gradlew" ]; then
  sed -i 's|exec "$PRGDIR/gradle"|exec gradle|g' gradlew 2>/dev/null || true
  chmod +x gradlew
fi

echo "Building Android Calculator APK..."
./gradlew assembleDebug || gradle assembleDebug
