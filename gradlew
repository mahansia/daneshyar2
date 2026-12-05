#!/bin/sh
# Wrapper bootstrap. Regenerate the standard wrapper JAR with: gradle wrapper --gradle-version 8.7
if [ -f "$(dirname "$0")/gradle/wrapper/gradle-wrapper.jar" ]; then exec java -classpath "$(dirname "$0")/gradle/wrapper/gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain "$@"; fi
echo "Gradle wrapper JAR is absent. Install Gradle and run: gradle wrapper --gradle-version 8.7" >&2
exit 1
