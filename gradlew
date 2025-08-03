#!/bin/bash
##############################################################################
## Gradle start-up script for UN*X systems.
##############################################################################

if [ -z "$JAVA_HOME" ]; then
  echo "JAVA_HOME is not set"
  exit 1
fi

JAVA_EXEC="$JAVA_HOME/bin/java"

if [ ! -x "$JAVA_EXEC" ]; then
  echo "JAVA executable not found at $JAVA_EXEC"
  exit 1
fi

GRADLE_WRAPPER_JAR="./gradle/wrapper/gradle-wrapper.jar"

exec "$JAVA_EXEC" -classpath "$GRADLE_WRAPPER_JAR" org.gradle.wrapper.GradleWrapperMain "$@"
