#!/usr/bin/env bash
if command -v gradle >/dev/null 2>&1; then
  gradle "$@"
else
  echo "Gradle not found. Please install Gradle or add gradle wrapper to the repo."
  exit 2
fi
