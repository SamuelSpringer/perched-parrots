#!/bin/sh
# Builds build/perched-parrots-<version>.jar with javac, without Gradle.
#
# Minecraft 26.x ships unobfuscated, so no remapping is needed. Compile against the
# classes and libraries of a Fabric 26.3 server that has been started once.
#
# Usage: ./build.sh /path/to/fabric-26.3-server
set -e
SERVER="${1:?usage: ./build.sh /path/to/fabric-26.3-server}"
MC_JAR="$SERVER/versions/26.3/server-26.3.jar"
VERSION=$(sed -n 's/.*"version": *"\([^"]*\)".*/\1/p' src/main/resources/fabric.mod.json)

[ -f "$MC_JAR" ] || { echo "Not found: $MC_JAR (start the Fabric server once first)"; exit 1; }

rm -rf build && mkdir -p build/classes build/lib

# MixinExtras ships inside the Fabric Loader jar.
LOADER=$(find "$SERVER/libraries" -name 'fabric-loader-*.jar' | sort | tail -n 1)
unzip -q -o -j "$LOADER" 'META-INF/jars/mixinextras-fabric-*.jar' -d build/lib

CP="$MC_JAR:$(find "$SERVER/libraries" build/lib -name '*.jar' | tr '\n' ':')"
javac --release 25 -nowarn -cp "$CP" -d build/classes $(find src/main/java -name '*.java')
cp -r src/main/resources/. build/classes/
cp LICENSE build/classes/LICENSE_perched_parrots
(cd build/classes && jar --create --file "../perched-parrots-$VERSION.jar" .)
echo "Built build/perched-parrots-$VERSION.jar"
