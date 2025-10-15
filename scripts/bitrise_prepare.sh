#!/usr/bin/env bash
set -e
echo "Bitrise prepare script: ensuring necessary CLI and files."
# If gradlew missing, fall back to system gradle. This script runs on CI; ensure 'gradle' installed.
if [ ! -f "./gradlew" ]; then
  echo "Warning: gradlew wrapper missing. Creating small shim that invokes system gradle."
  cat > gradlew <<'SH'
#!/usr/bin/env bash
if command -v gradle >/dev/null 2>&1; then
  gradle "$@"
else
  echo "Gradle not found. Please install Gradle on the CI image or add gradle wrapper to the repo."
  exit 2
fi
SH
  chmod +x gradlew
fi
echo "Ensure ANDROID_SDK_ROOT is set and licenses accepted in the CI environment."
