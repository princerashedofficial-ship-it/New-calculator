#!/bin/bash
export JAVA_OPTS="-Xms512m -Xmx1g"
export GRADLE_USER_HOME="$(pwd)/.gradle"

# Auto-detect Android SDK in Termux
if [ -d "$HOME/../usr/share/android-sdk" ]; then
  export ANDROID_HOME="$HOME/../usr/share/android-sdk"
elif [ -d "/data/data/com.termux/files/usr/share/android-sdk" ]; then
  export ANDROID_HOME="/data/data/com.termux/files/usr/share/android-sdk"
fi

if [ ! -z "$ANDROID_HOME" ]; then
  echo "sdk.dir=$ANDROID_HOME" > local.properties
elif [ -d "$HOME/android-sdk" ]; then
  echo "sdk.dir=$HOME/android-sdk" > local.properties
fi

if [ -f "./gradlew" ]; then
  sed -i 's|exec "$PRGDIR/gradle"|exec gradle|g' gradlew 2>/dev/null || true
  chmod +x gradlew
fi

echo "Building Android Calculator APK..."
./gradlew assembleDebug || gradle assembleDebug
