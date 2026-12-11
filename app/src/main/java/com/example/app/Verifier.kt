package com.example.app

import android.content.Context
import android.graphics.Bitmap
import com.facesdk.facerecognitionsdk.kit.FaceDetectionParam
import com.facesdk.facerecognitionsdk.kit.FaceDetector
import com.facesdk.facerecognitionsdk.kit.FaceEngine

object Verifier {
    // Keep the license key out of source control.
    private const val LICENSE_KEY = "YOUR_LICENSE_KEY"
    private const val MATCH_THRESHOLD = 0.80f

    sealed class Outcome {
        data class Match(val score: Float) : Outcome()
        data class NoMatch(val score: Float) : Outcome()
        object NoFace : Outcome()
    }

    fun activate(context: Context, onDone: (Int) -> Unit) {
        FaceEngine.start(context, LICENSE_KEY, onDone)
    }

    // Call from a background thread.
    fun compare(probe: Bitmap, reference: Bitmap): Outcome {
        val p = FaceDetector.detect(probe, FaceDetectionParam.allAttributes()).firstOrNull()
        val r = FaceDetector.detect(reference, FaceDetectionParam.allAttributes()).firstOrNull()
            ?: return Outcome.NoFace
        val tp = FaceDetector.template(probe, p ?: return Outcome.NoFace) ?: return Outcome.NoFace
        val tr = FaceDetector.template(reference, r) ?: return Outcome.NoFace
        val score = FaceDetector.similarity(tp, tr)
        return if (score >= MATCH_THRESHOLD) Outcome.Match(score) else Outcome.NoMatch(score)
    }
}
