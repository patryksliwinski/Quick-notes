# 2026-12-18 — Inbound share: text-only, EXTRA_TEXT only (issue #94)

- **Context:** Issue #94 — static review found that `sharedTextFromIntent` had an `EXTRA_STREAM` fallback that returned raw `content://` and `file://` URI strings as note text. Quick Notes is a text-only markdown notes app; sharing files/images does not fit its purpose.
- **Lesson:** A text-only notes app should only accept `EXTRA_TEXT` from share intents. Remove the `EXTRA_STREAM` fallback entirely — showing raw URIs or friendly filenames for shared files is confusing in a text-only tool. The manifest accepts `text/*` so all text MIME types work, but non-text shares are simply not offered to the app.
- **Rule now:** `ShareIntentText.kt` only extracts `EXTRA_TEXT`. No `EXTRA_STREAM` handling. The app is text-only by design.
