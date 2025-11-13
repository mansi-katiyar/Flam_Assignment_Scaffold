cmake_minimum_required(VERSION 3.4.1)
project("flam")

# Set the path to OpenCV: user must adjust this path to their OpenCV Android SDK
# Example: set(OpenCV_DIR /home/user/OpenCV-4.x-android-sdk/sdk/native/jni)
# find_package(OpenCV REQUIRED)
# include_directories(${OpenCV_INCLUDE_DIRS})

add_library(native-lib SHARED src/main/cpp/native-lib.cpp)

find_library(log-lib log)
target_link_libraries(native-lib ${log-lib})
# If you have OpenCV libs, link them here, e.g.:
# target_link_libraries(native-lib ${OpenCV_LIBS} ${log-lib})
