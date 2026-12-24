package com.kiaashkan.editnote

import android.app.Activity
import android.content.Intent
import android.os.Bundle

/**
 * Trampoline for "Open with" (ACTION_VIEW / ACTION_EDIT) from other
 * apps. This is the ONLY exported entry point that takes a file URI
 * from outside EditNote.
 *
 * Security (audit 2026-12-23, High): EditorActivity used to be
 * exported itself and trusted its internal extras (external_uri /
 * display_name / new_name), so any installed app could send an
 * explicit intent with those extras and bypass the grant checks in
 * the ACTION_VIEW branch — opening EditNote's private files or
 * reusing its persisted SAF grants. EditorActivity is now
 * exported=false; this trampoline builds a FRESH intent carrying
 * only the validated data URI, its type and the URI-grant flags.
 * Every extra the sender attached is dropped, so internal extras
 * can never arrive from outside.
 */
class OpenFileActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        forward(intent)
        finish()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        forward(intent)
        finish()
    }

    private fun forward(source: Intent?) {
        if (source == null) return
        if (source.action != Intent.ACTION_VIEW &&
            source.action != Intent.ACTION_EDIT
        ) return
        val uri = source.data ?: return
        // Scheme allowlist mirrors the manifest intent-filter and
        // TextFileIo: anything else (android.resource, http, …)
        // is not a text file EditNote opens.
        val scheme = uri.scheme?.lowercase()
        if (scheme != "content" && scheme != "file") return

        val target = Intent(this, EditorActivity::class.java)
        target.setDataAndType(uri, source.type)
        // Keep only the URI-permission grant flags; every other
        // flag and ALL extras from the sender are stripped.
        target.addFlags(
            source.flags and (
                Intent.FLAG_GRANT_READ_URI_PERMISSION or
                    Intent.FLAG_GRANT_WRITE_URI_PERMISSION or
                    Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION or
                    Intent.FLAG_GRANT_PREFIX_URI_PERMISSION
                )
        )
        // ClipData can carry the grant for the data URI; the editor
        // never reads it, it only preserves the sender's grant.
        target.clipData = source.clipData
        startActivity(target)
    }
}
