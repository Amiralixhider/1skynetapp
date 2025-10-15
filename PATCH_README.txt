
Skynet - Patch bundle applied on 2025-10-13T00:48:28.614985Z

This patch adds:
- startForeground + START_STICKY skeleton to ListeningService to improve wake reliability.
- EncryptedSharedPreferences helper (app/src/main/java/com/example/skynet/util/EncryptedPrefs.kt).
- RadioScheduler implementation scaffold (app/src/main/java/com/example/skynet/media/RadioScheduler.kt) with lyrics selection logic for .fa.lrc and .lrc.
- TTSManager tweaks to prefer Persian locale and hooks to set voice gender.
- SettingsActivity comments to store spotify & gemini API keys and lyric language preference via EncryptedPrefs.
- A note: some features require runtime permission grants and real-device testing (wake-from-closed-app, DND behavior, SMS/call flows).

Bitrise Checklist:
1) Ensure gradle wrapper present: ./gradlew exists and gradle/wrapper installed.
2) Add Secrets: KEYSTORE_BASE64 (or keystore upload), KEYSTORE_PASSWORD, KEY_ALIAS, KEY_PASSWORD.
3) Set ANDROID_SDK_ROOT and accept licenses in pipeline or use 'android-accept-licenses' step.
4) Steps: checkout -> setup JDK -> install dependencies -> ./gradlew assembleRelease -> run lint/tests -> sign -> deploy artifact.
5) For Spotify/Gemini keys: keep them only in user settings (EncryptedSharedPreferences). Do NOT hardcode in repo.

Testing notes:
- RadioScheduler.scanMusicDirs should be invoked with storage paths (e.g. Environment.getExternalStorageDirectory() path) after runtime permission for storage is granted.
- Lyrics lookup prefers .fa.lrc when lyric_pref == "fa"; if not found, falls back to .lrc.

