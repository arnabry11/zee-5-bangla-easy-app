package com.zeebangla.launcher

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast

private const val ZEE5 = "com.graymatrix.did"
private const val CHANNEL = "https://www.zee5.com/live-tv/zee-bangla-hd/0-9-zeebangla"

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val opened = open(Intent(Intent.ACTION_VIEW, Uri.parse(CHANNEL)).setPackage(ZEE5)) ||
            // If ZEE5 ever stops accepting the channel link, its home screen beats an error.
            open(packageManager.getLeanbackLaunchIntentForPackage(ZEE5)) ||
            open(packageManager.getLaunchIntentForPackage(ZEE5))
        if (!opened) {
            Toast.makeText(this, "ZEE5 অ্যাপ ইনস্টল করা নেই (ZEE5 is not installed)", Toast.LENGTH_LONG).show()
        }
        finish()
    }

    private fun open(intent: Intent?): Boolean {
        intent ?: return false
        return try {
            startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
            true
        } catch (e: ActivityNotFoundException) {
            false
        }
    }
}
