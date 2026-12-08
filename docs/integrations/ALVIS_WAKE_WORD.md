# ALVIS Wake Word (OpenWakeWord Android)

This is a separate, isolated integration note for Mika. It does not change Mika's existing voice pipeline.

## Upstream project

- Repository: https://github.com/msnilsen/openwakeword-android
- License: Apache-2.0 (verify upstream notices when importing source files)
- Implementation: Kotlin Android port of openWakeWord
- Detection: on-device ONNX pipeline; no network/API key required
- Upstream built-in phrases: Hey Jarvis, Alexa, Hey Mycroft

## Mika target

- Wake phrase: **Wake up ALVIS**
- Required model: a custom wake-word model trained for that exact phrase.
- After detection: hand off to Mika's existing assistant/voice-command flow.
- Keep Mika's existing ASR and TTS implementations unchanged.

## Integration boundary

The upstream detector owns microphone capture through `AudioRecord`. Mika already has its own audio-recording and voice-session components. Do not run both microphone loops simultaneously. Before wiring this detector into Mika, choose one microphone owner and connect detection to the existing assistant session.

## Compatibility checks before enabling

Mika currently packages Sherpa-ONNX in `app/libs/sherpa-onnx-2.0.3-static.aar`. The upstream Android project declares ONNX Runtime Android 1.17.1. Check the AAR's Java/native contents and the final APK for duplicate or conflicting ONNX Runtime classes and native libraries before adding that dependency. Do not change Mika's Gradle files or existing speech code as part of this isolated addition.

The upstream library also expects its shared model assets (`melspectrogram.onnx`, `embedding_model.onnx`) plus a wake-word classifier model. The built-in classifiers do not recognize "Wake up ALVIS"; the custom classifier and required assets must be supplied separately.

## Upstream API shape

```kotlin
val detector = OpenWakeWord.Builder(context)
    .setModelAsset("wakewords/wake_up_alvis.onnx")
    .setThreshold(0.5f)
    .build()

detector.start {
    // Hand off to Mika's existing assistant session here.
}

// On shutdown:
detector.stop()
detector.release()
```

The snippet is an integration reference, not yet wired into Mika. The custom model path is a target asset path and must exist before enabling the detector.

## Source

https://github.com/msnilsen/openwakeword-android
