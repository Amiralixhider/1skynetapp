#!/bin/bash
set -euo pipefail

echo "== Skynet Model Downloader Started =="

DEST_DIR="$BITRISE_SOURCE_DIR/app/src/main/assets/models/"
mkdir -p "$DEST_DIR"

# -----------------------------
# ۱. Persian TTS Model (fa_tts.pth)
# -----------------------------
if [ -f "$DEST_DIR/fa_tts.pth" ]; then
  echo "✅ Persian TTS model already exists, skipping..."
else
  echo "⬇️ Downloading Persian TTS model..."
  curl -L --retry 3 --speed-time 30 --speed-limit 1024 \
    -o "$DEST_DIR/tmp_fa_tts.pth" \
    "https://huggingface.co/Kamtera/persian-tts-female-vits/resolve/main/best_model_30824.pth?download=true"
  mv "$DEST_DIR/tmp_fa_tts.pth" "$DEST_DIR/fa_tts.pth"
  echo "✅ Persian TTS model saved as fa_tts.pth"
fi

# -----------------------------
# ۲. English TTS Model (en_tts.ckpt)
# -----------------------------
if [ -f "$DEST_DIR/en_tts.ckpt" ]; then
  echo "✅ English TTS model already exists, skipping..."
else
  echo "⬇️ Downloading English TTS model..."
  curl -L --retry 3 --speed-time 30 --speed-limit 1024 \
    -o "$DEST_DIR/tmp_en_tts.ckpt" \
    "https://huggingface.co/speechbrain/tts-fastspeech2-ljspeech/resolve/main/model.ckpt?download=true"
  mv "$DEST_DIR/tmp_en_tts.ckpt" "$DEST_DIR/en_tts.ckpt"
  echo "✅ English TTS model saved as en_tts.ckpt"
fi

# -----------------------------
# ۳. Multilingual Speech-to-Text (stt_multilang.bin)
# -----------------------------
if [ -f "$DEST_DIR/stt_multilang.bin" ]; then
  echo "✅ Multilingual STT model already exists, skipping..."
else
  echo "⬇️ Downloading Multilingual STT model..."
  curl -L --retry 3 --speed-time 30 --speed-limit 1024 \
    -o "$DEST_DIR/tmp_stt_multilang.bin" \
    "https://huggingface.co/ggerganov/whisper.cpp/resolve/main/ggml-small.bin?download=true"
  mv "$DEST_DIR/tmp_stt_multilang.bin" "$DEST_DIR/stt_multilang.bin"
  echo "✅ Multilingual STT model saved as stt_multilang.bin"
fi

echo "== ✅ All Models Ready =="
echo "📦 Saved in: $DEST_DIR"