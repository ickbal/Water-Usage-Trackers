#!/bin/sh
set -eu

cd "$(dirname "$0")"

jdk_home=${JAVA_HOME:-}
if [ -z "$jdk_home" ] && [ -x /usr/libexec/java_home ]; then
    jdk_home=$(/usr/libexec/java_home -a "$(uname -m)" 2>/dev/null || true)
fi
java_bin=
if [ -n "$jdk_home" ]; then
    java_bin="$jdk_home/bin/"
fi

if ! command -v "${java_bin}javac" >/dev/null 2>&1; then
    echo "Set JAVA_HOME to a JDK or put javac on your PATH." >&2
    exit 1
fi

mkdir -p out
build_dir=$(mktemp -d out/water-build.XXXXXX)
trap 'rm -rf "$build_dir"' 0
mkdir "$build_dir/classes"

# Compile the active module folders. The older standalone Alert project has its own entry point.
find src/app \
    src/common \
    src/household_module \
    src/analytics_module \
    src/goal_module \
    src/alert_module \
    src/fixture_module/controller \
    src/fixture_module/entity \
    src/fixture_module/service \
    src/fixture_module/utilities \
    src/fixture_module/view \
    -name '*.java' | LC_ALL=C sort > "$build_dir/sources.txt"

case $("${java_bin}javac" -version 2>&1) in
    "javac 1.8."*) set -- "${1:-}" -source 8 -target 8 ;;
    *) set -- "${1:-}" --release 8 ;;
esac
run_option=$1
shift
"${java_bin}javac" "$@" -encoding UTF-8 -Xlint:all -d "$build_dir/classes" @"$build_dir/sources.txt"
"${java_bin}jar" cfe "$build_dir/WaterUsageTrackers.jar" app.WaterTrackerApp -C "$build_dir/classes" .
mv "$build_dir/WaterUsageTrackers.jar" out/WaterUsageTrackers.jar

if [ "$run_option" = "--run" ]; then
    "${java_bin}java" -jar out/WaterUsageTrackers.jar
else
    echo "Built out/WaterUsageTrackers.jar"
fi
