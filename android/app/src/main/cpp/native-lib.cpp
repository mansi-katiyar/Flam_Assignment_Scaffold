#include <jni.h>
#include <string>
#include <vector>
#include <android/log.h>

// If OpenCV is available, include headers. Otherwise this is a stub.
// #include <opencv2/opencv.hpp>

#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, "native-lib", __VA_ARGS__)
#define LOGE(...) __android_log_print(ANDROID_LOG_ERROR, "native-lib", __VA_ARGS__)

extern "C" JNIEXPORT jbyteArray JNICALL
Java_com_example_flam_MainActivity_processFrame(JNIEnv *env, jobject /* this */, jbyteArray input, jint width, jint height) {
    // This stub simply returns the input bytes unchanged.
    // Replace with OpenCV Mat decoding and processing (Canny) when OpenCV is configured.
    jsize len = env->GetArrayLength(input);
    jbyte *buf = env->GetByteArrayElements(input, NULL);
    jbyteArray out = env->NewByteArray(len);
    env->SetByteArrayRegion(out, 0, len, buf);
    env->ReleaseByteArrayElements(input, buf, JNI_ABORT);
    LOGI("processFrame stub called: %d bytes (%d x %d)", (int)len, width, height);
    return out;
}
