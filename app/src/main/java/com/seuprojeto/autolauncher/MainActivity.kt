package com.seuprojeto.autolauncher

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val candidates = listOf(
            "com.unitv.online",
            "com.unitv.tv",
            "com.unitv.app"
        )

        val launchIntent = candidates
            .mapNotNull { packageManager.getLaunchIntentForPackage(it) }
            .firstOrNull()

        if (launchIntent != null) {
            launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(launchIntent)
            finish()
        } else {
            Toast.makeText(
                this,
                "UniTV não encontrado. Verifica o nome do pacote.",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
