package com.kiaashkan.editnote

/**
 * Regression tests for the v1.5.6 audit-High fixes that are pure
 * JVM logic. Run via tests/run-highfix-tests.sh (kotlinc + java,
 * android.jar only for the Spannable/Color type references —
 * no Android runtime calls are made).
 */
private var failures = 0
private fun check(name: String, cond: Boolean) {
    println((if (cond) "PASS " else "FAIL ") + name)
    if (!cond) failures++
}

fun main() {
    val style = EditorStyle(
        id = "t", name = "T", background = 0, foreground = 1,
        keyword = 10, string = 20, comment = 30, number = 40,
        tag = 50, property = 60
    )
    val json = SyntaxHighlighter.LANGUAGES.first { it.id == "json" }

    // High Perf: long JSON string must not StackOverflow (old regex).
    val longJson = "{\"k\": \"" + "x".repeat(500_000) + "\", \"n\": 42}"
    val longRanges = SyntaxHighlighter.computeChunk(longJson, json, style)
    check("json long string completes", longRanges.isNotEmpty())

    // JSON colours: key=property, value=string, number, literal;
    // digits inside a string are NOT numbers.
    val src = "{\"a\": \"123\", \"b\": -1.5e3, \"c\": true, \"d\": null}"
    val ranges = SyntaxHighlighter.computeChunk(src, json, style)
    fun colorAt(pos: Int) = ranges.firstOrNull { pos in it.from until it.to }?.color
    check("json key property", colorAt(1) == style.property)
    check("json string value", colorAt(7) == style.string)
    check("json digits in string not number", colorAt(8) == style.string)
    check("json number", colorAt(src.indexOf("-1.5")) == style.number)
    check("json true keyword", colorAt(src.indexOf("true")) == style.keyword)
    check("json null keyword", colorAt(src.indexOf("null")) == style.keyword)

    // Config (hoisted regexes): key, string, number, boolean.
    val ini = SyntaxHighlighter.LANGUAGES.first { it.id == "ini" }
    val cfg = "[sec]\nkey = \"val\"\nnum = 7\nflag = true\n# comment\n"
    val cfgRanges = SyntaxHighlighter.computeChunk(cfg, ini, style)
    fun cfgColor(pos: Int) = cfgRanges.firstOrNull { pos in it.from until it.to }?.color
    check("config section tag", cfgColor(0) == style.tag)
    check("config key property", cfgColor(cfg.indexOf("key")) == style.property)
    check("config string", cfgColor(cfg.indexOf("\"val\"")) == style.string)
    check("config number", cfgColor(cfg.indexOf("7")) == style.number)
    check("config boolean", cfgColor(cfg.indexOf("true")) == style.keyword)
    check("config comment", cfgColor(cfg.indexOf("#")) == style.comment)

    // LineWindow math (windowed long lines, selection-rect fix base).
    check("window start clamps", LineWindow.windowStartFor(0, 100_000) == 0)
    check(
        "window covers anchor",
        LineWindow.windowCovers(1000, 2048, 1500, 100)
    )
    check(
        "window rejects far anchor",
        !LineWindow.windowCovers(1000, 2048, 9000, 0)
    )

    if (failures > 0) {
        println("$failures FAILURES")
        kotlin.system.exitProcess(1)
    }
    println("ALL PASS")
}
