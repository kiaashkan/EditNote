package com.kiaashkan.editnote.data

import android.content.Context
import android.net.Uri
import java.io.File

/**
 * Reads/writes plain text through a Uri (SAF content:// or file://).
 * Every document carries its own encoding (chosen in the editor's
 * Encoding menu; a BOM in the file wins when it is opened). Text inside
 * the editor always uses LF; the document's line-break style (Settings)
 * is applied only when writing to disk.
 */
object TextFileIo {

    /**
     * Security (audit 2026-12-23, High): resolve a file:// URI to a
     * canonical [File] that is safe to read/write, or throw.
     *
     * A file:// path arriving from another app (or from Recents) must
     * never reach EditNote's own private storage (shared_prefs,
     * files/drafts, …) or a special file (/dev, /proc, /sys, FIFOs,
     * devices). The canonical path collapses ".." and symlinks first,
     * so neither can smuggle the target past these checks.
     *
     * [forWrite] additionally allows a not-yet-existing file whose
     * parent directory exists (creating a new file); an existing
     * target must always be a regular file.
     */
    private fun validatedFile(context: Context, uri: Uri, forWrite: Boolean): File {
        val host = uri.host
        if (!host.isNullOrEmpty() && !host.equals("localhost", ignoreCase = true)) {
            throw SecurityException("Unsupported file host: $host")
        }
        val path = uri.path
            ?: throw IllegalStateException("File has no path: $uri")
        val file = File(path).canonicalFile

        val dataDir = File(context.applicationInfo.dataDir).canonicalFile
        if (file.path == dataDir.path ||
            file.path.startsWith(dataDir.path + File.separator)
        ) {
            throw SecurityException("Refusing to open EditNote private storage")
        }
        // Special filesystems: never text documents, whatever isFile
        // claims (procfs entries report as regular files).
        if (file.path == "/dev" || file.path.startsWith("/dev/") ||
            file.path == "/proc" || file.path.startsWith("/proc/") ||
            file.path == "/sys" || file.path.startsWith("/sys/")
        ) {
            throw SecurityException("Refusing to open a special file: ${file.path}")
        }
        if (file.exists()) {
            if (!file.isFile) {
                throw SecurityException("Not a regular file: ${file.path}")
            }
        } else if (!forWrite || file.parentFile?.isDirectory != true) {
            throw IllegalStateException("File does not exist: ${file.path}")
        }
        return file
    }

    private fun readBytes(context: Context, uri: Uri): ByteArray {
        // Audit fix: a failed read used to return an EMPTY array,
        // which the editor happily opened as a blank document — one
        // later save then overwrote the real file with nothing.
        // Fail loudly; callers abort the open instead.
        return when (uri.scheme?.lowercase()) {
            "file" -> validatedFile(context, uri, forWrite = false).readBytes()
            // content:// access is governed by the URI grant the
            // sender/picker gave EditNote; the resolver enforces it.
            "content" -> context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                ?: throw IllegalStateException("Could not open file for reading")
            // Scheme allowlist: android.resource://, http://, etc.
            // are never documents EditNote opens.
            else -> throw SecurityException("Unsupported URI scheme: ${uri.scheme}")
        }
    }

    /** Returns the decoded text and the encoding actually used. */
    fun read(context: Context, uri: Uri, preferred: String): Pair<String, String> {
        val (text, used) = TextCodec.decode(readBytes(context, uri), preferred)
        return text.replace("\r\n", "\n") to used
    }

    /** Decode the file with exactly [encoding] (Encoding menu choice). */
    fun readForced(context: Context, uri: Uri, encoding: String): String =
        TextCodec.decodeForced(readBytes(context, uri), encoding).replace("\r\n", "\n")

    fun write(context: Context, uri: Uri, text: String, encoding: String) {
        val out = if (AppSettings(context).crlf) {
            text.replace("\r\n", "\n").replace("\n", "\r\n")
        } else text
        val bytes = TextCodec.encode(out, encoding)
        when (uri.scheme?.lowercase()) {
            "file" -> {
                // Audit fix: a null path used to return silently, so
                // the app reported "Saved" while nothing was written.
                // validatedFile keeps that loud failure and adds the
                // private-storage / special-file blocks above.
                validatedFile(context, uri, forWrite = true).writeBytes(bytes)
            }
            "content" -> {
                // "wt" truncates first, so a shorter edit never leaves tail bytes.
                context.contentResolver.openOutputStream(uri, "wt")?.use { output ->
                    output.write(bytes)
                } ?: throw IllegalStateException("Could not open file for writing")
            }
            else -> throw SecurityException("Unsupported URI scheme: ${uri.scheme}")
        }
    }
}
