#!/bin/bash
export JAVA_OPTS=-Xms512m -Xmx1g
export GRADLE_USER_HOME=$(pwd)/.gradle
export GRADLE_OPTS="-Dorg.gradle.jvmargs=-Xmx1g"

if [ -z "$JAVA_HOME" ] && [ -x "${PWD}/jdk/bin/java" ]; then
  export JAVA_HOME="${PWD}/jdk"
fi

exec "$PWD/gradle" "$@"
