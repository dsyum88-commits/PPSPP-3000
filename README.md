# PSP XMB Android starter — ongoing prototype

This Android Studio project is the initial app foundation for a PSP-3000-style XMB replica.

## Included in this iteration
- Stylized XMB category bar and Memory Stick screen.
- Android document picker for selecting a file (ISO/CSO selection is user controlled).
- Selected game label and a basic ACTION_VIEW handoff attempt to an emulator app that supports the file URI.

## Not yet implemented
- Pixel-accurate Sony PSP-3000 firmware 6.61 visuals, wave assets, font/icon fidelity, authentic menu animation and sounds.
- PPSSPP engine compiled and embedded in this APK. This prototype does **not** yet operate as a standalone emulator.
- ISO/CSO library scanning and in-app emulator integration.

## Build
Open the folder in Android Studio, install SDK 35 and sync Gradle, then Build > Build APK(s).

## PPSSPP engine integration / licensing
PPSSPP is GPL-2.0-or-later open-source. Embedding it requires building its native C++ engine with the Android NDK/CMake toolchain and respecting the license, notices, and source-distribution requirements. Reference: https://github.com/hrydgard/ppsspp and https://github.com/hrydgard/ppsspp/wiki/build-instructions.

This project currently contains no Sony firmware image and does not redistribute proprietary Sony system firmware. Uploaded user-supplied PSP module files have not been inserted into the app.
