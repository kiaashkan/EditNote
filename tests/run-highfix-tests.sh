#!/usr/bin/env bash
# Regression suite for the v1.5.6 audit-High fixes.
# Env: JAVA_HOME, ANDROID_HOME, KOTLINC_HOME (same as build-manual.sh).
set -euo pipefail
cd "$(dirname "$0")/.."
export PATH="$JAVA_HOME/bin:$PATH"
OUT="$(mktemp -d)"
"$KOTLINC_HOME/bin/kotlinc" \
  app/src/main/java/com/kiaashkan/editnote/SyntaxHighlighter.kt \
  app/src/main/java/com/kiaashkan/editnote/EditorStyles.kt \
  app/src/main/java/com/kiaashkan/editnote/LineWindow.kt \
  tests/HighFixRegressionTest.kt \
  -classpath "$ANDROID_HOME/platforms/android-34/android.jar" \
  -jvm-target 17 -d "$OUT/classes"
java -cp "$OUT/classes:$ANDROID_HOME/platforms/android-34/android.jar:$KOTLINC_HOME/lib/kotlin-stdlib.jar" \
  com.kiaashkan.editnote.HighFixRegressionTestKt

# Static regression asserts (one per High finding).
fail() { echo "FAIL $1"; exit 1; }
grep -q "onSaveInstanceState" app/src/main/java/com/kiaashkan/editnote/EditorActivity.kt || fail "session save"
grep -q "restoreSession" app/src/main/java/com/kiaashkan/editnote/EditorActivity.kt || fail "session restore"
grep -q "settings.autosave || doc.needsDestination" app/src/main/java/com/kiaashkan/editnote/EditorActivity.kt || fail "autosave-off onPause"
grep -q "confirmCloseDirty" app/src/main/java/com/kiaashkan/editnote/EditorActivity.kt || fail "close guard"
! grep -q "Process.killProcess" app/src/main/java/com/kiaashkan/editnote/MainActivity.kt || fail "killProcess removed"
grep -q "val undoStack" app/src/main/java/com/kiaashkan/editnote/EditorActivity.kt || fail "per-tab undo"
! grep -A3 "private fun maxScrollX" app/src/main/java/com/kiaashkan/editnote/FastEditorView.kt | grep -q "l.width" || fail "maxScrollX width bug"
grep -q "MY_PACKAGE_REPLACED" app/src/main/AndroidManifest.xml || fail "boot receiver actions"
grep -q "layout_gravity=\"right\"" app/src/main/res/layout/activity_editor.xml || fail "RTL handle"
! grep -q 'layout_width="44dp"' app/src/main/res/layout/activity_editor.xml || fail "48dp targets"
echo "PASS static asserts"

# Contrast: accent variants vs their surfaces must be >= 4.5:1.
python3 - <<'PY'
def lum(rgb):
    def f(c):
        c /= 255
        return c / 12.92 if c <= 0.03928 else ((c + 0.055) / 1.055) ** 2.4
    r, g, b = rgb
    return .2126 * f(r) + .7152 * f(g) + .0722 * f(b)
def cr(a, b):
    la, lb = lum(a), lum(b)
    return (max(la, lb) + .05) / (min(la, lb) + .05)
light, dark = (241, 241, 244), (17, 17, 17)
cases = [
    ("pink/light", (194, 24, 91), light), ("pink/dark", (255, 204, 255), dark),
    ("cream/light", (122, 92, 0), light), ("cream/dark", (255, 255, 204), dark),
    ("green/light", (0, 102, 51), light), ("green/dark", (102, 187, 106), dark),
    ("purple/light", (76, 0, 153), light), ("purple/dark", (179, 136, 255), dark),
]
for name, c, bg in cases:
    ratio = cr(c, bg)
    print(f"{'PASS' if ratio >= 4.5 else 'FAIL'} contrast {name} {ratio:.2f}:1")
    assert ratio >= 4.5, name
PY
echo "ALL REGRESSION TESTS PASS"
