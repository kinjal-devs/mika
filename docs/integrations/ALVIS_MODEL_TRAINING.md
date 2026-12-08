# Wake up ALVIS — custom wake-word model

This folder is reserved for the custom offline wake-word model used by Mika.

## Required model

- File: `wake_up_alvis.onnx`
- Format: openWakeWord-compatible ONNX classifier
- Expected input: `[1, 16, 96]`
- Expected output: `[1, 1]`
- Runtime: openWakeWord Android, on-device

## Training

The phrase **“Wake up ALVIS”** is not one of the upstream library's bundled models. Train a dedicated classifier with the official openWakeWord custom-model notebook:

https://colab.research.google.com/drive/1q1oe2zOyZp7UsB3jJiQ1IFn8z5YfjwEb

Use the exact spoken phrase “Wake up ALVIS”. Include varied speakers, accents, speaking speeds, and realistic background-noise/negative examples so the detector does not trigger on unrelated speech.

When training is complete, place the exported file here:

`app/src/main/assets/wakeword/wake_up_alvis.onnx`

Also include the upstream shared preprocessing assets required by the Android library:

- `melspectrogram.onnx`
- `embedding_model.onnx`

## Integration boundary

The detector must run in its own ALVIS wake-word component. It must not start a second microphone recorder while Mika is actively recording. Before adding the runtime dependency, verify ONNX Runtime/native-library compatibility with Mika's existing Sherpa-ONNX AAR.

No existing Mika assistant, UI, or voice files are changed by this setup note.
