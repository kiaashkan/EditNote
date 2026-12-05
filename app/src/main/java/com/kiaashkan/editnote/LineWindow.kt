package com.kiaashkan.editnote

/**
 * Item 115 — windowed layouts for very long unwrapped lines.
 *
 * A document line longer than [LONG_LINE_CHARS] must never be handed
 * to StaticLayout whole when word wrap is off: shaping, breaking
 * and drawing a ~100K-char paragraph on the UI thread freezes the
 * app — KiA's phone showed "EditNote isn't responding" on a
 * ChatGPT export whose one line is ~122K chars, and every keystroke
 * rebuilt that layout (the edit invalidates the line's cache). The
 * engine instead lays out a sliding WINDOW of the line — a few
 * thousand chars around the place the user is looking at, typing
 * at, or tapping — and translates every offset/x conversion
 * through the window's origin. Short lines and wrapped text keep
 * the exact old behaviour (one layout per document line).
 *
 * Pure Kotlin, no Android types, so the math is JVM-testable.
 */
object LineWindow {
    /** A line longer than this gets a windowed layout (wrap off).
     *  Matches EditorActivity.MAX_LINE_CHARS — the same boundary
     *  that forces large-file mode — so a line the guard already
     *  treats as "enormous" is also the line the engine windows. */
    const val LONG_LINE_CHARS = 4_000

    /** Chars in one window. ~2 screenfuls of text at any size, and
     *  small enough that a StaticLayout build stays in the tens of
     *  milliseconds even on a mid-range phone. */
    const val WINDOW_CHARS = 2_048

    /** Chars of margin kept ahead of/behind the anchor inside the
     *  window, so ordinary horizontal scrolling and typing never
     *  trigger a rebuild. */
    const val WINDOW_MARGIN_CHARS = 512

    /** Window start (relative to the line start) for a window that
     *  must contain [anchorRel]. Clamped so the window never runs
     *  past the end of the line. */
    fun windowStartFor(anchorRel: Int, lineLen: Int): Int {
        val maxStart = (lineLen - WINDOW_CHARS).coerceAtLeast(0)
        return (anchorRel - WINDOW_MARGIN_CHARS).coerceIn(0, maxStart)
    }

    /** True when the window [winStart, winStart + winLen) contains
     *  [anchorRel] and [needAfter] more chars past it (the visible
     *  width the draw loop needs to the right of the anchor). */
    fun windowCovers(
        winStart: Int, winLen: Int,
        anchorRel: Int, needAfter: Int
    ): Boolean {
        if (anchorRel < winStart || anchorRel >= winStart + winLen) {
            return false
        }
        return anchorRel + needAfter <= winStart + winLen
    }
}
