#!/bin/sh
# Maven Wrapper script
if [ -r .mvn/wrapper/maven-wrapper.properties ]; then
    . .mvn/wrapper/maven-wrapper.properties
fi
MAVEN_WRAPPER_VERSION=${MAVEN_WRAPPER_VERSION:-3.9.4}
MAVEN_USER_HOME=${MAVEN_USER_HOME:-"$HOME/.m2"}
exec java -cp .mvn/wrapper/maven-wrapper.jar "-Dmaven.multiModuleProjectDirectory=$PWD" org.apache.maven.wrapper.MavenWrapperMain "$@"