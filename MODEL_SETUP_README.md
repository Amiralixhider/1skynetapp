# Model setup (automated) - Persian only by default

This repository will download **only the VOSK Persian model** by default to keep size small.

Run the script locally or in CI to fetch the Persian ASR model:
```
./scripts/download_models.sh
```

You may override the download URL by setting the `VOSK_FA_URL` environment variable. Example:
```
VOSK_FA_URL=https://your-server/path/vosk-model-small-fa-0.4.zip ./scripts/download_models.sh
```

After running, the Persian model will be at:
`app/src/main/assets/models/vosk-fa/`

**Note:** I could not download the model inside this environment. The script will run in Bitrise or on your machine to fetch it. After models are present, the app will load the Persian model for ASR.
