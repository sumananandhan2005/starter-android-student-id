// Student ID Verification (Android, style B). Uses the Verifier singleton; work runs on a single background thread.
package com.example.app

import android.graphics.Bitmap
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import java.util.concurrent.Executors

class CheckActivity : AppCompatActivity() {

    private val background = Executors.newSingleThreadExecutor()
    private val useCase = "student-id"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Verifier.activate(this) { code -> Log.i(useCase, "activation code $code") }
    }

    fun runCheck(probe: Bitmap, reference: Bitmap, show: (String) -> Unit) {
        background.execute {
            val message = when (val outcome = Verifier.compare(probe, reference)) {
                is Verifier.Outcome.Match -> "Match (%.2f)".format(outcome.score)
                is Verifier.Outcome.NoMatch -> "No match (%.2f)".format(outcome.score)
                Verifier.Outcome.NoFace -> "No face found."
            }
            runOnUiThread { show("[$useCase] $message") }
        }
    }

    override fun onDestroy() {
        background.shutdown()
        super.onDestroy()
    }
}
