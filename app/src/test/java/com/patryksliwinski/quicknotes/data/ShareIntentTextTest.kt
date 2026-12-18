package com.patryksliwinski.quicknotes.data

import android.content.Intent
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class ShareIntentTextTest {

    private fun sendIntent(action: String? = Intent.ACTION_SEND, type: String? = "text/plain"): Intent {
        return Intent(action).apply { this.type = type }
    }

    @Test
    fun `extracts EXTRA_TEXT from a plain text send`() {
        val intent = sendIntent().apply {
            putExtra(Intent.EXTRA_TEXT, "shared from browser")
        }
        assertEquals("shared from browser", sharedTextFromIntent(intent))
    }

    @Test
    fun `returns null when action is not ACTION_SEND`() {
        val intent = sendIntent(action = Intent.ACTION_VIEW).apply {
            putExtra(Intent.EXTRA_TEXT, "not a share")
        }
        assertNull(sharedTextFromIntent(intent))
    }

    @Test
    fun `returns null when EXTRA_TEXT is missing`() {
        assertNull(sharedTextFromIntent(sendIntent()))
    }

    @Test
    fun `returns null when EXTRA_TEXT is blank`() {
        val intent = sendIntent().apply { putExtra(Intent.EXTRA_TEXT, "   ") }
        assertNull(sharedTextFromIntent(intent))
    }

    @Test
    fun `returns null when only EXTRA_STREAM is present`() {
        val intent = sendIntent().apply {
            @Suppress("DEPRECATION")
            putExtra(Intent.EXTRA_STREAM, android.net.Uri.parse("file:///tmp/shared.txt"))
        }
        assertNull(sharedTextFromIntent(intent))
    }

    @Test
    fun `EXTRA_TEXT wins when both EXTRA_TEXT and EXTRA_STREAM present`() {
        val intent = sendIntent().apply {
            putExtra(Intent.EXTRA_TEXT, "text wins")
            @Suppress("DEPRECATION")
            putExtra(Intent.EXTRA_STREAM, android.net.Uri.parse("file:///tmp/other.txt"))
        }
        assertEquals("text wins", sharedTextFromIntent(intent))
    }
}
