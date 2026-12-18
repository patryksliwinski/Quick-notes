package com.patryksliwinski.quicknotes.data

import android.content.Intent

fun sharedTextFromIntent(intent: Intent): String? {
    if (intent.action != Intent.ACTION_SEND) return null
    return intent.getStringExtra(Intent.EXTRA_TEXT)?.takeIf { it.isNotBlank() }
}
