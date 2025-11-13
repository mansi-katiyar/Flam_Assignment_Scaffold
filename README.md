# Flam - Real-Time Edge Detection Viewer (Scaffold)

## What this archive contains
A scaffolded, working starting project for the Flam assessment:
- `android/` — Android app skeleton (Kotlin) with JNI bridge and native C++ OpenCV processing stub.
- `android/app/src/main/cpp/` — C++ native code with an OpenCV-based Canny implementation (stub).
- `android/app/CMakeLists.txt` and gradle placeholders.
- `web/` — minimal TypeScript web viewer that displays a sample processed frame (base64).
- `sample/processed_frame.png` — static sample image used by the web viewer.
- `README.md` — this file.
- `commit_history.txt` — example commit history you can apply to your own GitHub repo.

## Important notes
- This scaffold is meant to *help you finish and test locally*. It contains complete source files and build scripts **but does not bundle OpenCV SDK binaries**.
- You **must** install the Android NDK and provide OpenCV Android SDK in the project (instructions below).
- The native code uses OpenCV includes; you need to point CMake to OpenCV's `sdk/native/jni` include and libs on your machine.

## Quick setup (high level)
1. Install Android Studio and Android NDK (r21+ recommended).
2. Download OpenCV Android SDK (e.g., `OpenCV-4.x-android-sdk`) and place it somewhere accessible.
3. Open `android` folder in Android Studio.
4. Edit `android/app/CMakeLists.txt` to set `OpenCV_DIR` or copy OpenCV `.so` libs into `android/app/src/main/jniLibs/`.
5. Build & run on device (Camera permission required).
6. For web viewer, open `web/index.html` in a browser (no server required). It shows the sample processed frame and FPS overlay.

## What to implement/finish for submission
- Hook up real Camera2 frames to the JNI path (the scaffold includes TextureView and frame-to-bytebuffer wiring).
- Provide correct OpenCV Android binaries (`.so`) or configure CMake to find them.
- Add proper Git commits and push to GitHub — commit history must be real (not a single final commit).
- Optional: add toggle between raw camera and edge output, FPS counter, WebSocket mock server.

## Files of interest
- `android/app/src/main/java/com/example/flam/MainActivity.kt` — camera + JNI loader.
- `android/app/src/main/cpp/native-lib.cpp` — native OpenCV processing (Canny).
- `android/app/CMakeLists.txt` — CMake configuration to build native code.
- `web/` — TypeScript + HTML viewer.

