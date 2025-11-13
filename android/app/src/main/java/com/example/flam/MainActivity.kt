package com.example.flam

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.graphics.SurfaceTexture
import android.os.Bundle
import android.view.TextureView
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import android.util.Log
import android.view.ViewGroup
import android.widget.FrameLayout

class MainActivity : Activity(), TextureView.SurfaceTextureListener {

    companion object {
        init {
            System.loadLibrary("native-lib")
        }
    }

    private lateinit var textureView: TextureView

    external fun processFrame(bytes: ByteArray, width: Int, height: Int): ByteArray

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        textureView = TextureView(this)
        textureView.surfaceTextureListener = this
        setContentView(FrameLayout(this).apply {
            addView(textureView, ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT))
        })

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.CAMERA), 1001)
        }
    }

    override fun onSurfaceTextureAvailable(surface: SurfaceTexture, width: Int, height: Int) {
        // TODO: Start camera preview using Camera2 or legacy Camera API and feed frames to native
        Log.i("Flam", "Surface ready: $width x $height")
    }

    override fun onSurfaceTextureSizeChanged(surface: SurfaceTexture, width: Int, height: Int) {}
    override fun onSurfaceTextureDestroyed(surface: SurfaceTexture): Boolean { return true }
    override fun onSurfaceTextureUpdated(surface: SurfaceTexture) {
        // Called each time a new camera frame is available on the TextureView.
        // We could extract pixels and send to native, but this is left as a connector to implement.
    }
}
