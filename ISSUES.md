# EditNote — KiA's issue & change log

KiA's rule (2026-11-14): he sends issues/notes over time; Muse records them
here and does NOT build or publish a new release until KiA explicitly says so.
Everything collected here goes into the next release, after Muse's
self-review pass.

**Fresh start (2026-11-14):** KiA decided to delete the old EditPad GitHub
repo and start clean. The app is now EditNote, package
`com.kiaashkan.editnote`, and the upcoming release is the FIRST one:
**v1.0.0**. All items below ship in v1.0.0 on the new repo.
Release naming from now on: tag `vX.Y.Z`, title `EditNote vX.Y.Z`,
APK asset `EditNote-vX.Y.Z.apk` (Semantic Versioning).

**Status: SHIPPED.** All items below were published in EditNote v1.0.0 on
2026-11-14 (new repo kiaashkan/EditNote, source commit d76173e):
https://github.com/kiaashkan/EditNote/releases/tag/v1.0.0
KiA will delete the old EditPad repo himself. The issue list is empty
again — new issues from KiA will be collected below.

## Pending for the next release

1. **App logo** (2026-11-14): KiA's orange logo (source: `logo.png` in this
   project) with a WHITE background replaces the old icon.
   — Prepared by Muse the same day: adaptive icon (white background,
   transparent orange foreground) + legacy PNGs in all densities; verified
   with a local build (compiles/links fine). Not published yet.

## Issues reported by KiA

1. **Home screen action button** (2026-11-14): Bring back the floating "+"
   button (bottom-right, like the earlier releases — KiA liked that). Tapping
   it opens a slide-up panel asking: "Create a new file" or "Open a file".
   The two wide Open/New buttons at the top go away.
   — Prepared by Muse the same day (FAB + slide-up action sheet on the home
   screen, old top buttons removed, local build verified). Not published yet.

2. **Recent files look cramped/messy** (2026-11-14, with screenshot): the
   recent-file cards touch each other with no gap. Add real spacing and
   tidy the card layout.
   — Cause found by Muse: ListView drops the row root's margins, so the
   5dp margins never applied. Fixed with padding inside the row around an
   inner card. Prepared locally, build verified. Not published yet.

3. **Remove the Full Screen option from Settings** (2026-11-14).
   — Prepared locally (option and all its plumbing removed), build
   verified. Not published yet.

4. **Accent colors** (2026-11-14): orange (the default) must be FIRST in
   the color list; add black & white as colors — adaptive: white when the
   theme is dark, black when the theme is light.
   — Prepared locally as a "Black / White" mono accent (per-accent themes
   Light.Mono #111111 / Dark.Mono #FFFFFF, contrast-aware button text),
   orange moved first. Build verified. Not published yet.

5. **Install warnings on the phone** (2026-11-14): installing the APK makes
   the phone complain about an unauthorized/untrusted app.
   — Cause: all builds so far were signed with a DEBUG key, which phones
   and Play Protect treat as untrusted. Fix prepared: a proper RELEASE
   keystore for KiA (CN=KiA, O=EditNote; cert SHA-256 2aefb080…) kept
   OUTSIDE the repo at ~/workspace/editpad-keys/ (never committed);
   build-manual.sh now signs with it automatically. Test build verified.
   — Consequence KiA must know: the signature changes, so the NEXT release
   cannot update the current install; he must uninstall EditPad once and
   install fresh (device files are unaffected; only the in-app recent
   list/settings reset). One-time "allow installs from this source"
   prompts are Android's own sideloading rule and cannot be removed from
   the app side. Not published yet.

6. **App renamed: EditPad → EditNote** (2026-11-14, KiA's decision).
   — Prepared locally: launcher label, in-app titles, About text and theme
   names now say EditNote; the release certificate was regenerated as
   O=EditNote (still unreleased, so no cost). The internal package id
   (com.kiaashkan.editpad) deliberately stays unchanged so the app keeps
   installing as the same app and settings/recents survive. Verified with
   a local build (application-label: EditNote). The GitHub repo is still
   named EditPad — renaming it is optional and KiA can do it in repo
   Settings (old links redirect). Not published yet.

## 8. "+" button position + sheet design (KiA, 2026-11-14, after v1.0.0 — with screenshots)
KiA: the FAB sits too low, and the create/open actions deserve a better
design than two plain buttons. FIXED locally (build-verified, NOT released):
- FAB raised: bottom margin 24dp -> 48dp.
- Empty-state text moved to the centre of the screen (it sat at the bottom
  and the FAB overlapped it) and shortened.
- Sheet redesigned: drag handle, and two proper option cards — an
  accent-filled tile with a + icon for "Create a new file" (subtitle:
  "Choose a name, then pick where to save it") and a soft accent tile with
  a folder icon for "Open a file" (subtitle: "Browse text files stored on
  this device"); titles bold, subtitles secondary, Cancel below.

## 9. Play Protect "App scan recommended" on install (KiA, 2026-11-14)
KiA asked to "fix" the install prompt in his screenshot. This one is NOT
the old debug-signature warning (that is gone — the APK is release-signed)
and it is NOT fixable from the app: Google Play Protect shows
"App scan recommended / Play Protect hasn't seen this app before" for ANY
app installed from outside Google Play (GitHub APKs included, even famous
open-source ones) until Google has scanned/reputed the app. Options are
the user's: "Install without scanning" or a one-time "Scan app"; after a
clean scan the prompt normally stops appearing for this app. Nothing in
the APK (no permission, flag or signature choice) can suppress it.
Mitigation done: an "Installing" note added to the README explaining the
prompt is normal and safe to skip; the same note goes into future release
notes. Only real cure would be publishing on Google Play.

## 10. Launcher icon looks ruined on the phone (KiA, 2026-11-14, after v1.0.0 — with screenshots)
KiA: the v1.0.0 icon renders as a cramped glyph clipped inside an orange
circle — "داغون". He sent the reference he wants: full-bleed ORANGE
background, the glyph in WHITE, smaller so it reads nicely.
FIXED locally (build-verified, NOT released):
- New logo source = KiA's reference image (logo.png replaced).
  Background orange sampled from it: #D26347.
- Glyph extracted as pure white with alpha edges, kept at the reference
  proportion (~54% of the icon width), centred — fully inside the
  adaptive-icon safe zone, nothing clipped in circle or squircle masks
  (preview checked visually).
- Adaptive icon: background = solid @color/ic_launcher_background
  (#D26347, new colors.xml), foreground = the white glyph PNGs.
- Legacy mipmaps: orange square + white glyph, same proportion.

## 11. Default orange must be the logo color #DA7151 (KiA, 2026-11-14)
KiA gave the exact hex: the in-app default orange accent AND the icon
background are both #DA7151, so they match perfectly.
FIXED locally (build-verified, NOT released):
- AppSettings.colorFor orange: #F57C00 -> #DA7151; themes.xml
  Light/Dark Orange colorAccent -> #DA7151.
- Icon: ic_launcher_background color -> #DA7151 and legacy mipmap
  squares regenerated with that exact orange (white glyph unchanged).

**Status: items 8, 10 and 11 SHIPPED in EditNote v1.0.1 on 2026-11-14**
(source head 7ce46dd): https://github.com/kiaashkan/EditNote/releases/tag/v1.0.1
Item 9 (Play Protect) is not app-fixable; its explanation note is in the
README and the v1.0.1 release notes. The issue list is empty again.
Process note from KiA: the 11 one-by-one GitHub approvals for the icon
PNGs annoyed him — batch uploads and warn upfront when several approvals
are unavoidable.

## 12. Icon STILL too big on the phone (KiA, 2026-11-14, after v1.0.1)
Root cause found: my earlier preview was wrong. Android's adaptive-icon
circle mask shows only the central 72dp of the 108dp foreground canvas,
so a glyph drawn at 54% of the canvas appears at ~81% of the visible
circle — big and cramped on KiA's POCO launcher, exactly as his drawer
screenshot shows. FIXED locally (NOT released): adaptive foreground
glyph redrawn at 36% of the canvas (= ~54% of the visible circle, the
reference proportion); legacy icons unchanged (54% of the square is
correct there). Preview re-done with the correct mask simulation.

## 12b. Play Protect asks again on UPDATE (KiA, 2026-11-14)
KiA asked if it can at least stop on updates. Answer given honestly: no —
each new version is a new file hash Play Protect hasn't seen, so it can
prompt again until the signing key/app builds reputation with Google;
nothing in the app controls it. Only Google Play distribution removes it
entirely.

## 13. Replace the slide-up sheet with pop-up mini actions (KiA, 2026-11-14)
KiA: tapping + should NOT open a separate panel/page — two small options
should appear right above the button: one Open, one New file.
DONE locally (build-verified, NOT released): the Dialog sheet is gone
(layout, animations and Dialog.SlideUp style removed). The + button now
toggles a speed dial in place: two pill-labelled mini buttons ("New file"
with an accent circle, "Open a file" with a card circle) fade/slide in
above the FAB, the + rotates into a ×, tapping outside or Back closes it.

## 14. Editor tab / file-name design is ugly (KiA, 2026-11-14, screenshot)
KiA's screenshot: with one file open ("8.txt"), the tab rendered as a
giant orange brick labelled "8" under the title. Cause: the tab was a
framework Button, whose theme forces ~88x48dp minimums. REDESIGNED
locally (build-verified, NOT released):
- The tab strip now only appears when 2+ files are open; with a single
  file the header already shows the name, so the strip is hidden.
- Tabs are slim custom chips (not Buttons): hug the name (~32dp tall,
  13.5sp, max width 170dp with ellipsis), accent for the active tab,
  neutral for the rest, unsaved shown as a small dot, and the active tab
  carries a small ✕ that closes it (long-press still closes any tab).
- Strip gets 6dp vertical breathing room.

**Status: items 12, 13 and 14 SHIPPED in EditNote v1.0.2 on 2026-11-14**
(source head 0449e8c): https://github.com/kiaashkan/EditNote/releases/tag/v1.0.2
Known leftover: the GitHub repo still contains 4 dead files from the old
sheet design (layout/sheet_main_actions.xml, anim/slide_up.xml,
anim/slide_down.xml, drawable/sheet_handle.xml) because the upload tool
cannot delete and deleting them costs extra approval cards; the app does
not reference them. The issue list is empty again.

## 15. Working Visual Styles, Encoding and Syntax; menu trimmed (KiA, 2026-11-14, via main chat; reference = QuickEdit screenshots)
Implemented locally, build + unit-verified, NOT released (per KiA's rule):
- **Visual style...** (editor menu): 16 real editor themes (GitHub,
  GitHub Dark, One Light/Dark, IntelliJ Light, IDEA, Gruvbox, Tokyo
  Night, Tomorrow, Solarized Light/Dark, Monokai, Dracula, XCode,
  Rose Pine Dawn, Panda Syntax Light) + Default. A choice immediately
  recolours the editor background, text, line-number gutter, selection
  and all syntax token colours (persisted; independent of app theme).
- **Encoding...** (editor menu): per-file encoding — UTF-8, UTF-16,
  UTF-32, windows-1256, windows-1252, windows-1251, ISO-8859-1,
  US-ASCII, UTF-16BE/LE. BOM detected on open and preserved on save
  (UTF-32 is hand-coded in TextCodec and round-trips byte-identically,
  incl. UTF-32LE and emoji; JVM unit tests pass). Choosing an encoding
  re-reads the open file with it (dirty tabs get a discard warning);
  for a new file it applies on save. The Settings default-encoding
  list grew to the same set.
- **Syntax...** (editor menu): per-file choice — Automatic (by
  extension), None, or 22 languages, each with its own keywords,
  builtins, comments and string rules (comments/strings win over
  keywords); colours come from the active visual style.
- Removed from the editor menu: "Open recent..." and "Input method"
  (KiA: redundant).
- Statistics now also shows the file's encoding, syntax and style.

## 16. Brand colour changes to #F46658 (KiA, 2026-11-14, via main chat)
Replaces #DA7151 everywhere, applied locally (NOT released):
- AppSettings.colorFor default orange -> rgb(244,102,88); themes.xml
  Light/Dark Orange colorAccent -> #F46658 (FAB, controls follow).
- Icon: ic_launcher_background -> #F46658 (adaptive background) and the
  five legacy ic_launcher.png squares regenerated in the new colour
  with the same white glyph geometry; logo.png regenerated likewise.
  Adaptive foreground PNGs unchanged (white glyph on transparency).
- Waits in the same unreleased batch as item 15.

**Status: items 15 and 16 SHIPPED in EditNote v1.1.0 on 2026-11-14**
(source head a9fb79b): https://github.com/kiaashkan/EditNote/releases/tag/v1.1.0
The issue list is empty again. (The repo still holds the same 4 dead
files from the old sheet design noted at v1.0.2.)

## 17. Editor menu too long (KiA, 2026-11-14, screenshot of v1.1.0)
First pass (delete duplicates) was CORRECTED by KiA mid-work: delete
NOTHING — instead split the actions across extra header buttons so no
single list is long or messy. Final design (local, NOT released):
three header menus, every old action kept exactly once —
- File menu (document icon): New, Open, Save, Save as, Reload,
  Close tab, Share, Print, Settings.
- Edit menu (pencil icon): Select all, Paste, Insert date & time,
  Increase/Decrease indent, Go to line, Find & Replace, Statistics.
- Options menu (⋮): Visual style, Encoding, Syntax, Word wrap,
  Read only.
The two functions removed in the first pass (pasteFromClipboard,
changeIndent) were restored verbatim from the v1.1.0 repo source.

## 18. Bottom toolbar: up/down duplicate the search (KiA, 2026-11-14)
KiA: the toolbar's up/down arrows "do the same job as the magnifier".
Checked: he is right — they were Find Previous / Find Next, part of
search, useless without a query (with no query they just opened the
same find dialog as the magnifier). Fixed by RELOCATING, not deleting
(KiA's standing preference from item 17):
- The main bottom toolbar drops from 8 buttons to 6 (Open, Undo, Redo,
  Find, Save, Close tab).
- A proper inline find bar now slides in under the header when the
  search icon is tapped: text field, live match counter (e.g. 3/12),
  Previous (up), Next (down) and a close button — like standard
  editors. Typing jumps to the first match; Enter = next match.
- The old find AlertDialog is gone. Find & Replace (Edit menu) is
  unchanged. Local build only, NOT released.

## 19. About section is a mess (KiA, 2026-11-14)
Was one plain text blob under the Settings ABOUT label. Redesigned
locally (NOT released): a proper rounded About card — app icon +
"EditNote 1.1.0" + tagline, the no-ads/no-internet note, a divider,
then two tappable GitHub rows with the real GitHub mark icon: "KiA on
GitHub" (github.com/kiaashkan — the link KiA asked for) and "EditNote
source & releases" (github.com/kiaashkan/EditNote), and "Made by KiA"
centred at the bottom. Rows open in the browser. NOTE for the release
bump: the version string now lives in the About card title TextView
("EditNote X.Y.Z") in activity_settings.xml — bump it there.
KiA then set the credit line (item 19 follow-up): the card footer now
reads "Built by KiA Ashkan, with the help of Muse".

## 20. Settings screen redesign (KiA, 2026-11-14: "not professional /
modern — redesign it")
Full redesign locally (NOT released). The flat list of raw framework
buttons and checkboxes became grouped rounded cards (Appearance /
Editor / Files & Saving / About): every on/off setting is now a
modern Switch row (whole row tappable, hairline dividers, accent-tinted
by the Material theme so switches/sliders/radios follow the accent);
value settings (font size, line spacing, indentation, autosave
interval, default encoding, line break) are clean rows with the title
on the left and the current value in accent colour on the right
(seek bars kept under their labels); section headers got letter
spacing. ALL ids and behaviour preserved; cycle buttons became rows
(rowIndent/indentValue, rowInterval/intervalValue, rowEncoding/
encodingValue, rowLineBreak/lineBreakValue); bindCheck now binds a
CompoundButton and toggles on row tap.

## Release v1.2.0 — 2026-11-14 (KiA: "انتشار")
Items 17-20 shipped together as v1.2.0 (source head 2c3b3be):
three tidy header menus, inline find bar, About card with GitHub
links + "Built by KiA Ashkan, with the help of Muse", redesigned
Settings. APK verified before publish (versionCode 5, zero
permissions, no native code, release cert) and the live asset digest
matches the local build. ISSUES list is empty again.

## 21. About: replace the project link with an in-app Update (KiA, 2026-11-14)
KiA: drop the EditNote-repo row; an "Update" option should download
and update the app in place. KiA CHOSE the zero-permission route (2026-11-14): the repo row became
an "Update EditNote" row (system-update icon) that opens
github.com/kiaashkan/EditNote/releases/latest in the browser — the
newest release page, where the APK downloads and installs as an
update. The "KiA on GitHub" profile row stays. Implemented locally
(NOT released) with items 22-24.

## 22. New-file tab / dialog looks cheap (KiA, 2026-11-14, screenshot)
Implemented locally (NOT released): the stock AlertDialog name prompt
became a modern card dialog (rounded card, accent-outlined input with
real padding, pill Create button, keyboard Done = Create). Tab chips
polished too: active tab name is bold, inactive tabs get secondary
text colour and a hairline outline.

## 23. Editor menus look dated (KiA, 2026-11-14, screenshot)
Implemented locally (NOT released): all three header menus (File /
Edit / Options) replaced the framework PopupMenu with a custom card
popup — rounded card in the app palette, ripple rows, accent ✓ marks
instead of checkbox squares, drop shadow. Same items/actions.

## 24. Home header: three icon buttons instead of ⋮ (KiA, 2026-11-14)
Implemented locally (NOT released): Settings (gear), Sort A–Z
(sort_by_alpha; tinted accent while sorting is on), Reset list
(restart_alt; clears recents, bookmarks kept — same actions as the old
menu). New Material icons ic_gear/ic_sort/ic_reset.

## Release v1.3.0 — 2026-11-14 (KiA: "انتشار")
Items 21-24 shipped as v1.3.0 (source head a50a4b4, versionCode 6):
About "Update EditNote" row (zero-permission route to releases/latest,
KiA's explicit choice), modern card new-file dialog + tab polish,
card popup menus for File/Edit/Options, home header icon buttons
(sort/reset/settings). APK verified pre-publish; live asset digest
matches the local build. ISSUES list empty again.

## 25+26. Sticky scrolling + line numbers stop in long files (KiA, 2026-11-14)
One root cause for both: the gutter was a single TextView containing
EVERY line number of the file. Past ~1,000 lines Android stops
painting the lower part of such a huge view (canvas limit) — numbers
vanished — and repainting that giant view every scroll frame made
scrolling feel stuck. Fixed locally (NOT released): new
LineNumbersView draws only the ~40 visible numbers per frame from the
editor's Layout (baseline-aligned, digit-aware width); editor scroll
now just invalidates it. Numbers work at any length, scrolling is
back to native smoothness.

## 27. Settings value rows must open a list, not cycle (KiA, 2026-11-14)
Fixed locally (NOT released): Indentation, Autosave interval,
Default encoding and Line break now open a single-choice list
(current value pre-checked) instead of advancing one step per tap.

## 28. Search does not work (KiA, 2026-11-14)
Root cause found in review: findNext/findPrev only called
editor.setSelection(). An EditText that does NOT have focus (focus is
in the find field) does not scroll to a programmatic selection, so
matches were selected off-screen and nothing visibly happened — the
counter moved, the document never jumped. Fixed locally (NOT
released): new revealMatch() selects the match and explicitly scrolls
the document so the match lands in the upper third of the screen;
replaceNext scrolls the same way.

## 29. About: bug-report row with KiA's email (KiA, 2026-11-14)
Added locally (NOT released): third About-card row "Report a bug"
(bug icon, subtitle kiaashkan6@gmail.com). Tapping opens the mail app
via ACTION_SENDTO with the address, an "EditNote bug report" subject
and the app + Android version prefilled in the body.

## Release v1.3.1 — 2026-11-14 (KiA: "انتشار")
Items 25-29 shipped as v1.3.1 (source head f8e0933, versionCode 7):
visible-only LineNumbersView (scroll + numbers fixed), find jumps to
matches, Settings value rows open pickers, About bug-report row.
APK verified pre-publish; live asset digest matches the local build.
ISSUES list empty again.

## 30. Scrolling a long file still slow / cannot reach the end (KiA, 2026-11-14)
Diagnosis: a stock EditText fling travels a fixed pixel distance
regardless of file height, so in a very long file each fling covers
~1% of it. Fixed locally (NOT released): a FastScrollHandle — a slim
accent pill on the editor's right edge that maps the whole file to
the screen height; dragging it scrubs instantly to any position
(invisible when the file fits on screen). Also replaced the global
ViewTreeObserver scroll listener with the editor's own scroll
listener (less per-frame work), invalidating gutter + handle.

## 31. Found matches need a visible highlight (KiA, 2026-11-14)
Fixed locally (NOT released): while the find bar is open, every match
gets a soft accent background and the current match a solid accent
background + on-accent text (BackgroundColorSpans, capped at 500 —
the syntax highlighter never removes those). Cleared when the bar
closes or the query empties; refreshed on edits.

## 32. Settings picker windows should be modern (KiA, 2026-11-14)
Fixed locally (NOT released): the stock AlertDialog single-choice
list became a card dialog in the app's own style — rounded card,
title, ripple rows, accent ✓ on the current choice, long lists
scroll inside the card; tap outside / Back dismisses.

## Versioning note (KiA, 2026-11-14)
"نسخه هارو مرتب بالا ببر، یه دونه یه دونه بالا برو" — bump versions
one step at a time, in order. After v1.3.1 the next release is
v1.3.2 (versionCode 8), then v1.3.3, etc.

## 33. Why is scrolling only bad in OUR app? (KiA, 2026-11-14)
KiA asked why every other Android app scrolls smoothly and only
EditNote sticks, and whether Muse can install and test the app
itself. Answers/fixes:
- Cannot self-test on a device here: this machine has no /dev/kvm,
  so an emulator would run in pure software emulation many times
  slower than a real phone — its frame timings would prove nothing.
  Final verdict stays with KiA's phone test.
- Code audit found a real EditNote-specific cause: the undo history
  kept up to 100 FULL-TEXT snapshots (megabytes each in a long file)
  and updateUndoRedoButtons() copied + compared the ENTIRE text on
  every keystroke. That is constant allocation + GC pressure while a
  long file is open, which stalls scroll frames too. Fixed locally
  (NOT released): snapshots now live under a 4M-char total budget
  (oldest dropped), and the undo-availability check is an O(1)
  editedSinceBaseline flag. Combined with item 30's fast-scroll
  handle (travel) and item 26's visible-lines gutter.

## Release v1.3.2 — 2026-11-14 (KiA: "انتشار")
Items 30-33 shipped as v1.3.2 (source head ad85d94, versionCode 8 —
one step up from v1.3.1 per KiA's versioning rule):
https://github.com/kiaashkan/EditNote/releases/tag/v1.3.2
Fast-scroll handle (grab the pill itself to scrub; taps elsewhere on
the edge still place the cursor — self-review catch before release),
find-match highlights, modern card pickers in Settings, undo-history
memory budget (4M chars) + O(1) undo check. APK verified pre-publish
(zero permissions, release cert) and the live asset digest matches
the local build. ISSUES list empty again.

## 34. No momentum: a flick does not glide (KiA, 2026-11-14)
KiA, precisely: in other apps a small flick keeps travelling on its
own after the finger lifts; in EditNote he has to drag the whole way.
Confirmed in audit: nothing overrides touch in the editor (stock
EditText) — its built-in fling simply does not scale to a huge file.
Fixed locally (NOT released): a momentum extension — the editor's
touches are OBSERVED only (never consumed; selection/native fling
untouched), the flick's scroll velocity is sampled, and when the
native fling settles a decelerating extension glide (velocity × 1.2,
750 ms) carries the scroll on. New touch, the fast-scroll handle or
a tab switch cancels it. Strength is tuneable from KiA's feedback.

## 35. Two scroll lines on the right edge (KiA, 2026-11-14, on v1.3.2)
The editor's native scrollbar AND the new FastScrollHandle pill both
draw on the right edge — two parallel lines. Fixed locally (NOT
released): the EditText's own scrollbar is off (scrollbars="none");
the handle is now the single right-edge indicator — it shows scroll
position/proportion like the old bar and still drags for fast
travel. Goes out with item 34 in v1.3.3 when KiA says publish.

## 36. Reset-list button needs a confirmation (KiA, 2026-11-14)
KiA: the header Reset button is dangerous — one accidental tap wipes
the recent list. Fixed locally (NOT released): tapping it now opens
a confirmation card in the app's own design ("Reset the recent
list?" + explanation that files/bookmarks stay, Cancel + accent
Reset pill). The clear only runs after confirming.

## 37. Remove the Resume last session option (KiA, 2026-11-14)
Removed completely, locally (NOT released): the home-screen "Resume
last session" button, the Settings "Resume session" toggle, the
AppSettings property, and the editor's session save/restore plumbing
(persistSession, restoreSessionDocs, restoreIntent). Draft files
themselves are unaffected (they persist via save/autosave as before;
only the reopen-tabs convenience is gone). data/SessionStore.kt is
now unreferenced (like the 4 dead layout files in the repo).

## 38. "The app has no bookmarks — add them" (KiA, 2026-11-14)
Truth in review: bookmarks existed in the data layer (pinned first,
"★ " prefix, survive Reset) and behind a long-press menu — but with
nothing visible on the row, the feature was undiscoverable, so for
the user it did not exist. Fixed locally (NOT released): every home
row now carries a star button (accent filled star when bookmarked,
outline when not; one tap toggles; bookmarked files pin to the top
and the ★ prefix is gone), and the editor's File menu gained a
"Bookmarked" toggle row for the open file (drafts are told to save
first). New icons ic_star / ic_star_outline (Material star paths).

## 39. Home header: brand lockup, no background (KiA, 2026-11-14)
KiA sent the EditNote logo lockup (glyph + wordmark, coral on white)
for the home header, with NO background so theme changes cannot make
it look wrong. Done locally (NOT released): the white was keyed out
to transparency (alpha from the artwork, flat coral) and saved as res/drawable-nodpi/logo_lockup.png; visually
verified clean on both light and dark previews. The plain bold
"EditNote" TextView in the home header is now an ImageView of the
lockup (fitStart, 30dp tall). NOTE: logo_lockup.png is a binary —
pushing it needs the one-by-one image upload path (1 approval card).

KiA then asked for the logo to match the app exactly: the lockup
was regenerated with flat #F46658 (his artwork's own coral was
#F85448 — now identical to the accent and icon).

## 40. Accent colors: KiA's four hex values (KiA, 2026-11-14)
Default orange (#F46658) and Black/White mono unchanged; the other
four slots now carry KiA's colors: Purple #4C0099, Green #006633,
Pink #FFCCFF (in the "blue" slot), Cream #FFFFCC (in the "teal"
slot) — slot ids kept so stored preferences survive; display names
updated (Pink, Cream). Applied in AppSettings.colorFor AND the
per-accent framework themes (themes.xml, light+dark) so controls
follow. Palette.onAccent is now luminance-based: the two light
accents (Pink/Cream, like white mono) get dark text on filled
surfaces (FAB, pills, selected chips) instead of unreadable white.
Fixed locally, NOT released.

## 41. A way to SEE the bookmarks (KiA, 2026-11-14)
KiA: where do I view bookmarks — is there a button by Settings and
Reset? There was not. Added locally (NOT released): a fourth header
button (star) beside Sort/Reset/Settings toggles a bookmarks-only
view — filled accent star while on (same language as the Sort tint),
outline while off. In that view the empty text explains how to
bookmark ("Tap the star on a file"). Bookmarked files also still pin
to the top of the full list.

## Release v1.3.3 — 2026-11-14 (KiA: "انتشار")
Items 34-41 shipped as v1.3.3 (source head acc57c6, versionCode 9):
https://github.com/kiaashkan/EditNote/releases/tag/v1.3.3
Momentum glide extension, single scroll line, Reset confirmation
card, Resume feature removed, visible bookmarks (row star + header
bookmarks-only filter + editor File-menu toggle), brand lockup
header (transparent PNG, flat #F46658; quantized to 36 KB so the
GitHub upload fits the CLI argument limit), KiA's four accent colors
with luminance-based on-accent text. Self-review catch before
publish: the Reset dialog's confirm button used the soft alt pill —
white text would have vanished on it; now accent-filled. APK
verified pre-publish (zero permissions, release cert); live asset
digest matches the local build. ISSUES list empty again.

## 42. Gutter numbers: too far left + wrong at open (KiA, 2026-11-14, v1.3.3)
(a) Numbers shifted a little inward: gutter paddingStart 10dp ->
14dp ("فقط یکم"). (b) Wrong numbers at open that fix themselves
after a moment: onCreate loaded the text BEFORE applying editor
settings, so the first layout (and gutter) used default font/wrap
and was rebuilt right after. Order swapped (settings first), plus a
post-layout gutter refresh. Fixed locally, NOT released.

## 43. Recent files no longer open on tap (KiA, 2026-11-14, v1.3.3)
Regression from item 38: the star ImageButton added to each row is
focusable by default, and a focusable child in a ListView row can
swallow the row's item click. Star is now focusable=false /
focusableInTouchMode=false (still clickable). Fixed locally.

## 44. Bookmarks view still titled "RECENT FILES" (KiA, 2026-11-14)
The section label now follows the filter: "BOOKMARKS" in the
bookmarks-only view, "RECENT FILES" otherwise. Fixed locally.

## 45. The + button is off-centre (KiA, 2026-11-14)
The FAB was a text Button ("+" glyph — never truly centred, and
white on light accents). It is now an ImageButton with the ic_add
vector (centred by construction) tinted with onAccent, so it also
stays readable on Pink/Cream. Fixed locally.

## 46. Scrolling an open file still bad (KiA, 2026-11-14)
KiA sent Muse to research how other apps do it. Findings: a stock
EditText lays out the WHOLE document as one layout — real editors
(sora-editor et al.) avoid it entirely with custom views that draw
only visible rows; that is a rewrite, out of scope here, and KiA
should hear it plainly. Applied everything that helps inside this
architecture: (a) large-file mode — files over ~200K chars open
UNWRAPPED (wrap is the most expensive layout mode; the setting can
still force it back on), with a one-time explaining toast; (b)
syntax highlighting now caps at 200K chars; (c) glide fix — the
extension glide no longer fires while the native fling is still
moving (they fought, which read as more stutter) and its carry is
stronger (x1.6). KiA's own control test: Settings (short content)
scrolls fine; the problem scales with file size. Fixed locally.

## 47. Every window must match the app's design (KiA, 2026-11-14)
KiA, after the Save window: "do I have to spell out every detail?"
Full sweep: ALL remaining stock AlertDialogs are gone. New shared
CardDialogs helper (confirm / info / input / picker in the app's
card language) now backs: Save…/Discard confirms (close tab + exit),
the Save-new-file name window, Re-read and Reload confirms, Visual
Styles / Encoding / Syntax pickers, Go to line, Find & Replace,
Statistics, and the home long-press entry actions. Settings had
already been converted (item 32). Fixed locally, NOT released.

## Release v1.3.4 — 2026-11-14 (KiA: "انتشار")
Items 42-47 shipped as v1.3.4 (source head a8ef435, versionCode 10):
https://github.com/kiaashkan/EditNote/releases/tag/v1.3.4
Gutter nudge + numbers correct at open, recent-tap regression fixed,
BOOKMARKS label, centred + icon, large-file mode + glide no-fight
fix, and every dialog converted to the app's card design via the new
CardDialogs helper. KiA's condition stands: if scrolling still is
not right on his phone, the next step is a custom editor (he said
Rust; the rendering architecture is the real fix either way) — his
call after testing this build. ISSUES list empty again.

## 48. Glide still not felt — watcher gave up too early (KiA, 2026-11-14, v1.3.4)
"سر نمیخوره — این سر خوردنو اضافه کن، زیادم سر بخوره". Root cause
found in review: the glide watcher judged "settled" by idle TIME
(150 ms without a scroll event) and gave up after ~1.4 s; in a heavy
file frames are sparse/slow, so it bailed before the native fling
even died — the extension rarely fired at all. Rebuilt: samples are
recorded during drag AND fling; the watcher polls the fling's live
SPEED (px/s from samples) and fires only when it truly drops under
250 px/s (up to 4 s). Carry is stronger per KiA: flick velocity
sustained ~1.4 s of travel over a 1.1 s decelerating tail — several
screens per flick. Fixed locally, NOT released.

## 49. Recent files STILL do not open on tap (KiA, 2026-11-14, v1.3.4)
Item 43's focusable fix was not the (only) culprit. Structural fix
this time: opening no longer relies on ListView item clicks at all —
each row view carries its own click/long-click listeners wired to
adapter callbacks. Taps on the row cannot be swallowed by anything
inside it; the star keeps its own separate click. Fixed locally.

## 50. Setting Syntax on a big code file froze the app (KiA, 2026-11-14, v1.3.4)
ANR screenshot: uv.txt (JS worker code) open, "EditNote isn't
responding". Highlighting ran entirely on the UI thread: the scan
plus thousands of span writes plus the layout rebuild they trigger.
Restructured: SyntaxHighlighter.compute() now produces plain ranges
with zero Spannable access and runs on a single background thread;
only the final batched span write happens on the UI thread, guarded
by a version counter + doc/length checks so stale results are
dropped. Find highlights (BackgroundColorSpans) are untouched by
the syntax pass, as before. Fixed locally, NOT released.

### Build log (local, unpublished) — items 48–51, engine rewrite

KiA's verdict on the stock editor came with a side-by-side video
(item 51): QuickEdit flies through the same file while EditNote's
stock-EditText core sticks and its gutter lags. QuickEdit is a plain
native app — its speed is architecture, not language: it renders
only what is on screen. KiA approved Muse's proposal: replace the
editor surface with our own engine in Kotlin, keep everything else.

- NEW FastEditorView (~1,200 lines, framework only): text buffer +
  line-start index; a StaticLayout is built ONLY for visible lines
  (LRU-cached per line); text, selection, cursor and the gutter are
  drawn in ONE onDraw pass (numbers can never lag again); scrolling
  is the view's own OverScroller fling; line heights are measured
  per line and cached, unknown lines estimated from the running
  average (virtualized-list style), with an anchor so a frame never
  lays out more than the scroll delta plus the window; IME via a
  real InputConnection (composing text underlined); tap / drag /
  double-tap word select, selection handles, floating action mode
  (Cut/Copy/Paste/Select all), Persian shaping via per-line
  StaticLayout bidi.
- Syntax highlighting now feeds the engine ranges; per visible line
  the matching ranges become spans on that line's layout only. Find
  highlights moved to engine range lists the same way.
- EditorActivity rewired to the engine facade (86 call sites):
  TextWatcher pair -> the engine's single edit listener; the whole
  observe-and-extend glide machinery (item 34/48) is DELETED — the
  engine's own fling replaces it; LineNumbersView is unreferenced
  now (engine draws the gutter), as is the old separate gutter.
- Items 49 (row-level recent taps) and 50 (background highlighting)
  remain in this build. Item 48's stock-editor glide work is moot.
- Self-review fixes before calling it done: cursor now draws on
  empty documents; hit-testing walks from the draw anchor instead
  of line 0 (a tap at line 40K must not measure the file); wrap
  caches reset on size change and when the gutter widens at a
  power-of-ten line count; far reveals re-land once the target
  neighbourhood is measured.
- Build passes; APK verified to contain the engine (dex strings).
  NOT version-bumped, NOT published — awaits KiA's device test and
  his «انتشار». Next version by his one-step rule: v1.3.5.
- Known v1 limits of the engine: no accessibility/node tree for the
  text, no magnifier on long-press drag, composing-region marking
  from keyboards that call setComposingRegion is not drawn. All
  acceptable for the first engine release; iterate on feedback.

### Released as v1.3.5 on 2026-11-14

KiA said «انتشار». Source head af1133d (67 snapshot paths; one
batched push), release
https://github.com/kiaashkan/EditNote/releases/tag/v1.3.5 —
asset EditNote-v1.3.5.apk, 819 KB displayed, live SHA-256
9e8fc1137547cf44ff05a5521fe640db27821eb1764488e5aae5c253fb2b5fdb
== local build; versionCode 11; zero permissions; release cert
unchanged. The engine's real verdict now belongs to KiA's phone.
ISSUES list empty again.

### Item 52 (local, unpublished) — engine speed pass

KiA on v1.3.5: «عالی شد» — then asked if it can go faster still.
Profiled the engine's frame path by code review and cut the real
costs:
- Highlight ranges per line are now found by BINARY SEARCH (was: a
  scan from range 0 for every line built — the tail of a big
  highlighted file paid O(ranges) per line per frame).
- Lines with no spans now lay out from the raw string directly;
  the SpannableString copy is built only for lines that need it.
- Typing no longer clears the whole layout cache: an edit without
  a line-count change invalidates only the edited lines; other
  edits invalidate from the edit point on. (Was: every keystroke
  dropped all ~220 cached layouts.)
- Prefetch: after each drawn frame, the next screenful in the
  scroll direction is laid out off the critical path, so fling
  frames hit the cache instead of building layouts mid-flight.
- Per-frame binary search for the cursor line hoisted out of the
  draw loop.
- Fling velocity fed at 1.3x — KiA wants travel fast, and the
  engine's bounded per-frame cost can take it.
Build passes; dex verified to contain the new code. Awaits
«انتشار» (will be v1.3.6).

### Item 53 (local, unpublished) — coding behaviours

KiA explained what "syntax" must mean in practice (colouring plus
code-aware structure) and approved adding real editor behaviours.
Now, ONLY in documents where a syntax language resolves (plain
notes and Persian text are untouched):
- Auto-close: typing ( [ { " ' ` inserts the matching closer,
  cursor between; typing the closer over an existing identical
  closer just steps over it; quotes do not pair after a word char;
  openers do not pair before a word char.
- Typing an opener over a selection wraps the selection in the pair.
- Backspace between an empty pair deletes both halves.
- Smart Enter: previous line's indent is kept; after { [ ( an
  extra level is added; Enter between a pair ({|}) splits into
  three lines, closer back at base indent, cursor in the middle.
- Bracket-pair highlight: the mate of the bracket touching the
  cursor is found by a bounded (20K) depth scan in the engine and
  both brackets are tinted. Strings/comments are not skipped (v1).
Combined with item 52's speed pass in the next release (v1.3.6).

Note for future edits: one scripted replacement during this item
spanned too wide and deleted the activity's middle section; the
file was restored byte-for-byte from the v1.3.5 commit on GitHub
(af1133d) and the item's edits re-applied with unique anchors.
Build + dex check pass. Lesson: span replacements must anchor on
the END of the target function, never on a later section header.

### Released as v1.3.6 on 2026-11-14

KiA said «انتشار». Items 52 (speed pass) + 53 (coding behaviours).
Source head bded3df, one batched push; release
https://github.com/kiaashkan/EditNote/releases/tag/v1.3.6 —
asset EditNote-v1.3.6.apk, 819 KB displayed, live SHA-256
062a0a70d78f27bad035ee3408fa5936aa7e57831c47bcfc98afeae2e6a7bc17
== local build; versionCode 12; zero permissions.
Side note: KiA's "styles are broken" report turned out to be a
scope misunderstanding — he confirmed the background DOES change;
Visual Styles recolour only the editing area by design.
ISSUES list empty again.

## Item 54 — KiA: "مقایسه کن جفتشون رو حالت جاوا اسکریپتن" (22:59)

KiA compared screenshots of the same JS worker code in QuickEdit
(coloured) and EditNote ("5.txt", new unsaved file — all plain
white) and expected EditNote to colour it too. Root cause is NOT
the engine or the styles: language resolution was extension-only,
and a new/.txt file resolves to null, so no ranges are ever
computed. The manual Syntax picker and resolve() are sound.
Fix: SyntaxHighlighter.detect() — conservative weighted marker
sniffing over the first 6,000 chars (php/xml/html signatures;
scored JS/Python/SQL/CSS/JSON/HTML markers; threshold 5; JSON
yields to JS markers). Wired into applyHighlighting for AUTO docs
only, when the name resolves to nothing; a detected language also
enables the code behaviours. JVM-tested 7/7 against samples:
KiA's screenshot code → javascript; English prose → null;
JSON → json; Python → python; CSS → css; SQL → sql;
Persian prose → null (must never false-positive on his notes).
Full build clean. Also noted in the comparison sent to KiA:
QuickEdit runs with word wrap OFF (lines run off-screen) while
his EditNote wrap setting is ON (mid-token wraps) — a settings
difference, not a bug; he can toggle Options → Word wrap.
Local, unreleased; rides with the next version.

## Item 55 — KiA: paste leaves empty space at the top (23:05)

"وقتی یچی پیست میکنم خودش از بالا فضای خالی میزاده چند خط میره
پایین" — with a screenshot of 5.txt showing the document drawn
several lines too low. Root cause in firstVisibleLine(): the
walk toward the target starts from anchorY, which after edits /
far jumps holds an ESTIMATE (lineTopEstimate averages unmeasured
lines). With word wrap on, wrapped lines vary 1–3 rows, so the
estimate can overshoot the true summed height; the upward walk
then reaches line 0 with y still positive, the loop stops on
line == 0, and onDraw places line 0 at that y — a persistent gap
at the top (the poisoned anchor is re-based, so it never heals).
Fix: enforce the invariant "top of line 0 is y = 0" at the end
of firstVisibleLine before re-basing the anchor. One line,
definitional; cannot misplace anything else.

## Item 56 — KiA: selection menu broken, copy incomplete (23:05)

Screenshot: a full selection is active, yet the floating menu
shows only PASTE / SELECT ALL — no Copy, no Cut. Cause:
onPrepareActionMode builds items for the selection state at open
time (long-press with no selection → Paste/Select all only);
tapping Select all grew the selection but nothing invalidated
the mode, so the menu never rebuilt — KiA literally had no Copy
button ("تمام کدو کپی نمیکنه"). copySelection itself is exact
(buffer.substring of the selection). Fix: setSelection now
invalidates the open action mode whenever the selection's
emptiness flips, so the menu rebuilds with Cut/Copy.
Both fixes local, unreleased; ride with item 54 in the next
version.

## Item 57 — KiA: unticking Word wrap garbles the whole editor (23:09, video)

Video: with wrap off, lines draw overlapped/bunched, huge empty
regions, positions jump while scrolling. Root cause: the
wordWrap setter cleared the layout cache but left lineHeights,
measuredSum/Count and the anchor untouched — recorded heights
were the old WRAPPED heights (2–3 rows), while fresh layouts are
single-row. Worse, layoutForLine's width-change guard required a
non-empty cache to reset heights, and the setter had just emptied
it, so the reset never ran; and layoutForLine only recorded a
height when the slot was empty ("first build wins"), so rebuilt
layouts never corrected the stale values. The same latent defect
sat in setTextSizePx, setTypeface and setLineSpacing.
Fix: one resetLayoutState() (cache + all heights + measured +
anchor) called from all four setters and from the width guard
(guard no longer requires a non-empty cache); layoutForLine now
always refreshes the recorded height with delta-adjusted sums,
so heights self-heal on any rebuild. Local, unreleased; rides
with items 54–56 in the next version.

### Released as v1.3.7 on 2026-11-14

KiA said «انتشار». Items 54 (content-based language detection),
55 (top-gap anchor invariant), 56 (action-mode menu rebuild),
57 (layout-state reset on wrap/font/spacing changes).
Source head d786bb2, one batched push; release
https://github.com/kiaashkan/EditNote/releases/tag/v1.3.7 —
asset EditNote-v1.3.7.apk, 823 KB displayed, live SHA-256
52e6f8fb5d70fc4f97244d55b25b3d4fba687efd67a125b119a54bbb4a7ea8c5
== local build; versionCode 13; zero permissions.
ISSUES list empty again.

## Item 58 — KiA: STILL no colours, manual JavaScript pick (23:19)

After v1.3.7 KiA picked JavaScript MANUALLY (not Automatic) on
his pasted code — still zero colours. Full re-audit this round,
all verified: picker indices exact; resolve("javascript") -> JS
lang; compute() on his screenshot code returns real ranges
(JVM-run; sparse in places — strings after '(' and object
properties are missed by the scanner, a separate quality note);
edit listener debounce-posts applyHighlighting; delivery guards
and the setter are sound on paper; binary search textbook;
span application correct. The failure is therefore in the live
async delivery on his device in a way static analysis cannot
see (guard swallowing / executor behaviour), OR in state I
cannot observe. Response, two parts:
1. Files <= 30,000 chars now compute + apply SYNCHRONOUSLY in
   applyHighlighting (bench: 30K chars -> 2,190 ranges in 5 ms
   on the JVM; his files are a few KB). No executor, no guards —
   the picker's own call stack sets the ranges. Larger files
   keep the async path.
2. Statistics now shows "Colour ranges: N" (the editor's live
   range count) so any remaining failure is self-diagnosing:
   N > 0 with no visible colour = render side; N = 0 = the
   compute/delivery side.
Local, unreleased; next version on KiA's word.

## Item 59 — KiA: Word wrap OFF by default (23:29)

"دیفالت گزینه word warp خاموش باشه" — AppSettings.wordWrap
default flipped true -> false (stored choices are unaffected).

## Item 60 — KiA: gutter must be opaque (23:29, screenshot)

With wrap off and the page scrolled sideways, text shone
through the line-number gutter and collided with the numbers
("عدد میفتن روش چون شیشه‌ایه... متن بره زیر اعداد"). Cause:
onDraw filled the gutter background FIRST, then drew text at
textLeft = gutterW + padding - scrollXPos with no clip, so
scrolled text painted over the gutter strip. Fix: all text-side
drawing (selection, text, cursor, handles) is clipped to
x >= gutterW per line; the gutter number is drawn unclipped on
the solid gutter fill. Text now slides under the gutter edge.
Save/restore balance per line verified (3/3). Local,
unreleased; rides with item 58 in the next version.

## Item 61 — KiA: file saved, then Recents reopen = Permission Denial (23:37)

Flow: save a new file (10.txt), exit, reopen from Recents ->
toast "Could not open file: Permission Denial: reading com..."
and an EMPTY editor. Root cause: onActivityResult's REQ_OPEN
branch calls takePersistableUriPermission, but the
REQ_SAVE_DEST / REQ_CREATE branch (Save new file / Save as)
never did — the create grant died with the process, so the
Recents entry was a dead URI. Fixes:
1. The save branch now takes persistable READ|WRITE after a
   successful write (same try/catch style as REQ_OPEN).
2. readExternal's failure path produced an EMPTY doc bound to
   the URI (visible in KiA's screenshot: empty editor, "Saved",
   autosave on — an overwrite hazard). docFromUri now returns
   null on read failure with an actionable message ("Access to
   “name” was lost. Open it once via Open file — after that it
   stays in Recents."); callers fall back to a fresh draft /
   skip. NOTE: files already in KiA's Recents from before this
   fix have dead grants — each needs ONE re-pick via Open file;
   from then on the grant persists.
Local, unreleased; rides with items 58–60 in the next version.

## Item 62 — Full-code audit at KiA's request (23:43, "یه بار کل کدو بررسی کن")

KiA: "بررسی کن ایراد نداشته باشه، من دهنم سرویس شد انقد ازت
ایراد گرفتم." All ~6,200 lines re-read (engine + activity by
Muse, data layer by a second pass, cross-checked). 15 defects
found and FIXED locally; all ride with items 58–61 in the next
version. JVM suite for codec+highlighter: 17/17 pass. Build clean.

Data-loss family:
 A1. TextFileIo.readBytes returned an EMPTY array when a read
     failed (null stream / null path) — a provider hiccup opened
     the file as a blank doc that a later save made permanent.
     Now throws; opens abort instead (with item 61's docFromUri).
 A2. TextFileIo.write to a file:// URI with a null path returned
     silently — the app said "Saved", nothing was written. Throws.
 A3. Reload (reloadActive) used the old readExternal() helper,
     which answered failures with "" — reloading a file whose
     access was lost wiped the tab and marked it clean. Reload
     now reads with a throwing call and aborts on failure; the
     readExternal helper is DELETED so it cannot come back.

Undo/scroll family:
 A4. Replace all swapped the whole text via setTextContent under
     suppress: invisible to undo bookkeeping, stale redo stack,
     view jumped to the top. Now one engine replaceRange over the
     document; scroll + selection preserved.
 A5. Indent/outdent had the same whole-document swap (scroll to
     top, no undo trace). Now a single replaceRange over just the
     touched lines' span; scroll preserved.
 A6. An edit that shrinks the document could leave scrollYPos
     pointing past the end (blank page until the next scroll
     clamp). replaceRange now clamps the scroll position.

Settings/state family:
 A7. applyEditorSettings (runs on EVERY resume) forced wordWrap
     back to the raw setting, silently undoing large-file mode
     for the open document. It now respects the >200K rule.
 A8. The engine's appearance setters (text size / typeface /
     line spacing) wiped ALL measured line heights on every
     resume, even when nothing changed. They now no-op when the
     value is unchanged.
 A9. Find state leaked across tabs: switching documents kept the
     previous file's match highlights painted at stale offsets
     and the old counter. loadDocIntoEditor now resets the find
     index and refreshes (bar open) or clears (bar closed).

Highlighting family:
 A10. JavaScript/TypeScript/PHP inherited charLiteral=true; the
      apostrophe heuristic dropped EVERY single-quoted string
      longer than 4 chars ('en-CA', 'Asia/Tehran', 'numeric')
      and mis-scanned string contents as code. charLiteral=false
      for those three (kept for C-family/Java/Kotlin/Rust/Go/
      Swift, where char literals are real). JVM-verified on
      KiA's own snippet.
 A11. compute() could return UNSORTED, OVERLAPPING ranges for
      CSS/JSON/YAML/INI/Markdown/HTML (regex passes append after
      the generic scan). The engine binary-searches assuming
      sorted non-overlapping input and silently dropped ranges.
      compute() now sorts and de-overlaps (outer range wins).

Encoding family:
 A12. A UTF-8 BOM was stripped at open and never written back —
      re-saving silently changed the file's bytes. decode() now
      labels such files "UTF-8-BOM"; encode() restores the BOM.
      JVM round-trip verified byte-identical.
 A13. UTF-32: a truncated final unit vanished silently (now a
      U+FFFD); lone surrogates were written as invalid code
      units (now U+FFFD); a corrupt stored charset name could
      throw out of decode (now falls back to UTF-8).

Storage family:
 A14. RecentFiles stored entries as uri|name|ts|flag with no
      escaping — a '|' or newline in a display name ("Meeting |
      Notes.txt") corrupted the fields (entries sank, bookmarks
      lost). Names are now percent-escaped in the store.
 A15. Read-only mode blocked long-press entirely, so text in a
      read-only file could not even be selected/copied. Long-
      press now selects + opens the menu (Cut/Paste stay
      disabled there). Also removed: the dead no-arg
      AppSettings.accentColor()/colorFor() overloads that always
      resolved as light theme (no callers; a trap).
 A16. Statistics' "Automatic" syntax label ignored content
      detection (item 54) — now falls back to detect().

Checked and CLEAN: CardDialogs.picker indices; the save/open
permission flows after item 61; undo snapshot budget logic;
spliceLineIndex height copying; the binary searches (after
A11's contract fix); MainActivity's open flow (takes its
persistable permission); NoteRepository (empty by design);
all 22 preference keys distinct.

Known limitations left deliberately (not hidden):
 L1. Writes truncate-first ("wt"): SAF offers no atomic
     temp+rename for arbitrary providers, so a mid-write
     failure (disk full, provider crash) can still damage the
     file being saved. Writes are single-shot byte arrays,
     which minimises the window.
 L2. File I/O is whole-file and synchronous on the calling
     thread — opening a multi-MB file can jank. A streaming/
     async rework is a separate project.
 L3. Undo/redo lands the cursor at the end of the document
     (snapshot model stores text only, not selections).
 L4. Selection-handle hit-testing uses estimated line tops on
     not-yet-measured wrapped documents — a handle can be a
     few px off until its lines have been drawn once.
 L5. IME composing (swipe/dictation) rebuilds the line index
     wholesale per update and drops measured heights — fine
     near the cursor, wasteful on huge files.
 L6. JS object property names get no colour (the scanner has
     no property category for code languages) — richness, not
     correctness.
Local, unreleased; rides with items 58–61 in the next version.

## Item 62 addendum — UI-files pass (home / settings / print / handle)

The second audit pass (MainActivity, SettingsActivity,
CardDialogs, ThemeHelper, Palette, EditorStyles,
FastScrollHandle, TextPrintAdapter) added four more fixes:
 A17. TextPrintAdapter rendered pages at hardcoded A4 with
      truncating int math (576x792pt instead of 595x842) while
      onLayout paginated for the size the user actually picked —
      page breaks landed wrong and a page's last line(s) could
      fall off the bottom. onWrite now uses the geometry
      onLayout stored. It also always reported ALL_PAGES to the
      spooler; it now reports the ranges actually written.
 A18. FastScrollHandle.scrub mapped the finger as y/height while
      the pill is drawn at travel*frac (travel = height -
      thumbH): merely GRABBING the pill jumped the document by
      up to thumbH/height of the file, and the pill drifted from
      under the finger while dragging. Scrub now uses the grab
      offset, so the pill stays exactly under the finger.
 A19. Settings accent swatches drew the selected check in white
      unless the swatch was exactly Color.WHITE — on Pink
      (#FFCCFF) and Cream (#FFFFCC) the check was invisible.
      Now chosen by luminance, like Palette.onAccent.
 A20. Home's empty-list message ignored an active search: a
      no-match search announced "No files yet. Tap + ..." while
      the list was full. It now says "No files match “query”."
Verified clean in this pass: CardDialogs, ThemeHelper (its
signature covers every visual setting, so Settings returns
recreate reliably), Palette, EditorStyles, MainActivity's
permission flow and row-click rebinding.
Audit total: 19 defects fixed (A1–A20 minus the merged ones),
all local, riding in the next version with items 58–61.

## Release v1.3.8 — shipped 2026-11-15 00:00 +0330 at KiA's «انتشار»

Source head 43b1e3b, versionCode 14:
https://github.com/kiaashkan/EditNote/releases/tag/v1.3.8
Asset EditNote-v1.3.8.apk, live SHA-256
b8a85f521f1a2c3f2132e4983aa8094eed8340dd73ddb99d3e44a38066e156de
== local build; zero permissions. Contents: item 58 (synchronous
highlighting + Statistics "Colour ranges"), item 59 (word wrap
off by default), item 60 (opaque gutter), item 61 (persistable
permission on save flows; failed reads no longer make empty
docs), item 62 + addendum (full-code audit, 19 defects A1–A20).
Awaiting KiA's device test: (1) JS code + manual Syntax ->
JavaScript must colour, Statistics Colour ranges > 0; (2) save
a new file, exit, reopen from Recents must work (pre-1.3.8 files
like 10.txt need ONE re-pick via Open file — their grants are
already gone); (3) wrap off + sideways scroll: gutter solid.

## 63. Wrong icon in file managers from v1.3.0 (name-collision impostor) — FIXED locally, awaiting انتشار
KiA (2026-11-15): in ZArchiver, APKs up to v1.2.0 show the correct icon (white E-page glyph on coral); from v1.3.0 the icon renders as a white lined page on orange — "تا نسخه 1.2.0 لوگو درسته بعدش خراب شده". Forensics on the PUBLISHED APKs (downloaded from GitHub releases): every real icon asset is byte-identical across v1.0.2/v1.2.0/v1.3.0/v1.3.8 (all legacy + foreground PNGs, adaptive XML, background colour #F46658, manifest ref). The impostor: two leftover Android Studio template files, res/drawable/ic_launcher_foreground.xml (vector: white notepad page, folded corner, GREEN line strokes) and res/drawable/ic_launcher_background.xml (solid #2E7D32 shape), which share their names with the real adaptive layers (color/ic_launcher_background + mipmap/ic_launcher_foreground) but are referenced NOWHERE. Name-based third-party APK icon parsers (ZArchiver and similar) can resolve "ic_launcher_foreground" to the vector instead of the PNG; which entry wins flipped when v1.3.0 grew the drawable table (16→20 entries) and reshuffled the resource pool. Framework/launcher resolution is type-correct, so the home-screen icon was never affected. A PIL composite of the vector over the brand colour reproduces KiA's "broken" rows exactly. FIX: both dead template files deleted (grep-verified zero references); rebuilt APK's resource table now holds exactly one ic_launcher_foreground (the mipmap PNG) and one ic_launcher_background (the colour). Verified: clean build, aapt2 resource dump + adaptive XML dump. Ships with v1.3.9 on KiA's انتشار. (The same template pair explains the green icon on the old EditPad-0.1.0-debug.apk in his folder.)

## 64. Opening a 5,000-line code file ANRs; engine must open 100K lines smoothly — FIXED locally, awaiting انتشار
KiA (2026-11-15, video): tapping a recent 5,000-line code file → black screen → "EditNote isn't responding". Demand: «موتورشو عالی بنویس بتونه صدهزار خط کدو خیلی روون باز کنه». Investigation (code read + JVM benchmarks): the core algorithms were never the problem (decode 4.9MB = 12ms, line index for 100K lines = 30ms, 64K-char highlight scan ≈ 6ms, all desktop JVM) — the ARCHITECTURE around them was: (1) file read + decode ran on the UI thread inside onCreate (audit limitation L2), so any slow provider or big file froze the open; (2) highlighting had a hard 200K-char cliff — a 5,000-line file (~244K chars) got NO colours at all; (3) large-file mode keyed only on TOTAL length, so one enormous line with wrap on could still ambush the first frame; (4) the highlightRanges setter cleared the whole layout cache per delivery, making progressive delivery impossible; (5) markJson did substring(remainder) per string match — O(n²); scan() allocated a String per char for the quote check and an unterminated backtick could scan to EOF char-by-char.
FIXES: (a) ALL reads are now background (new ioExecutor "editnote-io"): initial open, Open file, Reload, and the Encoding re-read. Opens create a pending Doc — the tab appears instantly with a spinner (new loadProgress in the editor FrameLayout), the editor stays read-only until content lands, then loadDocIntoEditor runs. Failure keeps item 61 semantics exactly (toast + draft replacement/removal, never an empty URI-bound doc). The background read also measures the longest line (Doc.maxLine). (b) Large-file mode now triggers on total > 200K chars OR any line > 4,000 chars. (c) Highlighting is three-tier: ≤30K sync (item 58, untouched), 30–200K the shipped single-shot async path (untouched), >200K NEW chunked progressive path: SyntaxHighlighter.splitChunks (line-aligned ~64K chunks) + computeChunk (cap-free worker; compute() keeps its cap/contract), viewport/cursor chunk first, ranges merged via the new FastEditorView.applyHighlightChunk (binary-search splice, invalidates ONLY the touched lines' layouts; highlightRanges refactored to a backing field so the chunk path bypasses the full clear). Plans are guarded by version + doc identity + an edit stamp (editCounter); an edit-aware re-plan drops ranges only from the edited chunk onward; plans with >40 chunks highlight a ±10-chunk window and scrolling queues more (250ms-debounced ensureHighlightAround, stamp-guarded). (d) markJson is index-based; scan() matches quotes without allocation and caps a backtick scan at 32,768 chars.
VERIFIED: full build clean; dex contains the new symbols; signed; zero permissions. JVM suite 15/15: chunk tiling/line-alignment/edge cases (empty, no trailing newline, one 300K line), chunked == whole compute (5,574 ranges, out-of-order delivery, sortedness preserved), splice spanning/boundary semantics, JSON key/string colours incl. space-before-colon. Benchmarks: 100K lines (4.91M chars, 75 chunks, 185,716 ranges) full scan 0.87s desktop total (~12ms/chunk) — first chunk colours land almost immediately, the rest stream in. Self-review caught and fixed a startup crash before it shipped (loadProgress lateinit was read by loadDocIntoEditor before its onCreate assignment — assignment moved up). KNOWN REMAINING: writes (save/autosave) are still whole-file on the calling thread (audit L2's other half — a 5MB autosave can hitch ~100ms; separate item if KiA wants it); chunk-spanning strings/comments colour only within their chunk; Muse cannot device-test — KiA's phone is the judge. Ships with item 63 as v1.3.9 on KiA's انتشار.

## Release log — v1.3.9 (2026-11-15, KiA: «انتشار بده 1.3.9 رو»)
Shipped items 63 (icon name-collision) + 64 (async loading + chunked highlighting). Source head d3be0353de32deaae2f012157d768940ae895ba4 (one push-files batch, 7 files; the two dead icon drawables were never in the repo — local-only files, nothing to delete server-side). versionCode 15. Release: https://github.com/kiaashkan/EditNote/releases/tag/v1.3.9 — asset EditNote-v1.3.9.apk, 827 KB displayed, live SHA-256 0e864a0218e526668fbe4a11b8774e09910f7c66f755d39977d51d5b0473a29b == local build (verified by re-downloading the asset). Zero permissions. Awaiting KiA's device test: the 5,000-line file must open without freezing AND show colours; the icon must render correctly in ZArchiver.

## 65. File opened from Google Drive can't be saved (read-only grant) — fixing locally, NO release until KiA says انتشار
KiA (2026-11-15, screenshot in the main chat): opened worker-fixed.js from Google Drive (provider com.google.android.apps.docs) in EditNote v1.3.9 — the file loads and colours fine, but Save fails with "Save failed: Permission Denial: writing com.google.android.apps..." and the status line sticks at "Save failed". Cause: Drive's "Open with" grant for that URI is read-only (and not persistable); EditNote never inspected the incoming intent's grant flags, so the save ran into the raw SecurityException and the user got a dead-end error with no way forward. FIX (planned): (1) at open via ACTION_VIEW/EDIT, inspect intent.flags — if FLAG_GRANT_PERSISTABLE_URI_PERMISSION is offered, take the persistable permission for the granted read/write subset; record Doc.readOnlySource when no write grant came with the file; (2) the status line then says the file is read-only from its source; (3) saveDoc short-circuits read-only-source docs (no doomed write attempt, autosave stays silent) and a manual Save — or any write that still throws SecurityException despite looking writable (which also marks the doc read-only-source for next time) — offers a CardDialogs confirm "Save a copy…" that routes into the existing Save as flow (REQ_CREATE), which writes to a user-picked writable location, takes the persistable grant, rebinds the doc and clears the flag.
Item 65 FIXED locally (2026-11-15, same night; build clean, dex-verified, still versioned 1.3.9 locally — the version bump to 1.3.10 happens at release): Doc.readOnlySource added. resolveInitialDocs' intent.data branch now reads intent.flags: when FLAG_GRANT_PERSISTABLE_URI_PERMISSION is offered it takes the persistable permission for the granted read/write subset, and a content:// URI arriving without FLAG_GRANT_WRITE_URI_PERMISSION is marked readOnlySource at open (file:// URIs are left unmarked — the write-denied fallback judges them). loadDocIntoEditor's status line shows "Read-only from source · Save offers a copy" for a clean read-only doc. saveDoc short-circuits read-only docs before any write attempt (autosave: status only, no dialog, no doomed IPC on every cycle); a manual save opens offerSaveCopy — a CardDialogs confirm ("Can't save back to the source" / "Save a copy…") routing into the existing promptSaveAs/REQ_CREATE flow. A write that throws SecurityException despite a writable-looking grant marks the doc readOnlySource on the spot and offers the same copy flow. The REQ_CREATE/REQ_SAVE_DEST success handler clears the flag when the doc is rebound to the user-picked location. Not device-testable here — KiA's Drive file is the test: open it, status must say read-only, Save must offer the copy dialog, and the copy must save and reopen normally. Awaiting KiA's «انتشار» (would ship as v1.3.10). Also noted from his screenshot: the worker file IS fully coloured in v1.3.9 — item 64's chunked highlighting works on his phone.
Item 65 REVISED per KiA (2026-11-15 00:52, replaces the dialog design above): NO error and NO intermediate confirm dialog. When the user presses Save on a read-only-source document, saveDoc goes STRAIGHT to the SAF create-file picker (the existing promptSaveAs/REQ_CREATE flow, name pre-filled) — the user only confirms destination + name, the copy is created, and the REQ_CREATE handler rebinds the document to it so later saves write there directly. The same straight-to-picker redirect happens when a write throws SecurityException despite a writable-looking grant (which also marks the doc readOnlySource). offerSaveCopy and its CardDialogs confirm were removed entirely. Autosave remains fully silent (status line: "Read-only from source · tap Save to save a copy"); the clean-doc status reads "Read-only from source · Save saves a copy". Other (non-permission) save errors keep their toast. Rebuilt clean, dex-verified (new status strings present, offerSaveCopy gone). Still local-only, still awaiting KiA's «انتشار» as v1.3.10.

## 66. Permanent file access from the first run (KiA: «این مجوزو همیشگی کن؛ همون اول نصب، هرکی نصب می‌کنه اجازه بده») — implementing locally, NO release until KiA says انتشار
KiA's decision (2026-11-15 00:55) consciously ends EditNote's zero-permission stance (previously a product identity, e.g. item 21's browser-based updater): the app should ask for file access up front so saves never lose their grant. PLAN: (1) Manifest gains MANAGE_EXTERNAL_STORAGE (Android 11+) plus READ/WRITE_EXTERNAL_STORAGE capped at API 29 (Android 8–10) — still NO INTERNET, still fully offline. (2) First run of MainActivity: a CardDialogs explanation ("Permanent file access") with Allow → the system all-files-access settings screen (or the runtime permission dialog on API ≤29); asked once (AppSettings.storageAccessAsked), never nagged again. (3) Settings → Files card gains an "All files access" value row (Allowed / Not allowed) that reopens the system surface — the way back for anyone who skipped. (4) Picker opens already take persistable read/write grants (item 61) — unchanged. (5) LIMITATION, to be stated plainly to KiA and in the v1.3.10 release notes: all-files access covers the device's own storage only; Google Drive and other cloud providers grant per file and no install-time permission exists for them — a read-only Drive file still uses item 65's flow (Save → create a new file, no error). (6) README.md + README.fa.md zero-permission claims updated to match. RELEASE NOTE for v1.3.10 must call out the new permission explicitly.
Item 66 IMPLEMENTED locally (2026-11-15, same night; build clean; still versioned 1.3.9 locally — ships as part of v1.3.10 on KiA's «انتشار»): manifest declares READ/WRITE_EXTERNAL_STORAGE (maxSdk 29) + MANAGE_EXTERNAL_STORAGE — verified in the built APK via aapt2; NO INTERNET, as always. New StorageAccess object: isGranted() (Environment.isExternalStorageManager on API 30+, WRITE runtime permission below) and request() (per-app all-files settings screen with the all-apps list as fallback; runtime dialog on API ≤29). MainActivity asks ONCE on first run (CardDialogs "Permanent file access" explaining the benefit, the Drive limitation, and that EditNote stays offline; AppSettings.storageAccessAsked persists the ask; Allow also marks it asked so a refusal in system settings never nags). Settings → Files card gained an "All files access" value row (Allowed/Not allowed, refreshed in a new SettingsActivity.onResume) that reopens the system surface. README.md and README.fa.md updated: the zero-permission claims now say no-INTERNET + the one optional access, with the Drive per-file limitation stated in the Privacy section. The stale "ZERO permissions" comment on the Settings Update row was corrected too. Not device-testable here: KiA's first run of v1.3.10 must show the prompt, Allow must land on the system screen, and toggling there must flip the Settings row value on return.
Item 66 CANCELLED by KiA (2026-11-15 00:58: «نه نمی‌خوام مجوز بگیری، ولش») and FULLY REVERTED the same night: manifest permissions removed, StorageAccess.kt deleted, AppSettings.storageAccessAsked removed, MainActivity first-run prompt removed, Settings row + onResume removed, both READMEs restored to the zero-permission wording, the Settings Update-row comment restored. Rebuilt and verified: aapt2 shows NO uses-permission entries and the dex contains no StorageAccess — EditNote is zero-permission again, exactly as shipped in v1.3.9. Item 65's flow (Save on a read-only-source file → straight to the create-file picker, no error) is unchanged and remains the whole fix for the Drive case. Do NOT re-add any permission request unless KiA explicitly asks again.

## 67. Manual Syntax pick (JavaScript) on a .txt file produces NO colours (v1.3.9) — investigating, NO release until KiA says انتشار
KiA (2026-11-15, main chat): opened a .txt file containing JavaScript, set Syntax MANUALLY to JavaScript (not Automatic) — no colours at all. Contrast: worker-fixed.js (.js, Automatic) coloured fully in his 00:48 screenshot on the same build. This is the third report of this family (items 58, then the v1.3.8 report) — the root cause was never reproduced and MUST be pinned this time, not papered over. Investigation so far (2026-11-15): the picker is verified correct in the current tree (CardDialogs.picker passes the true forEachIndexed index; promptSyntax sets doc.syntax and calls applyHighlighting immediately). JVM suite against the CURRENT tree code: resolve("javascript", "notes.txt") → javascript; sync compute → ranges; mid-size compute (120K) → 9,610 ranges; 260K chunked assembly in plan order → 20,520 ranges, sorted. So the compute layer is innocent in all three size tiers; the fault is in on-device delivery (applyHighlighting guards/executor, all wrapped in a swallow-everything try/catch) or in the engine's render walk — to be discriminated by the Statistics screenshot KiA was asked for: "Syntax:" label proves what doc.syntax actually holds, "Characters:" gives the size tier, "Colour ranges:" splits delivery (0) from rendering (>0). Next step depends on those numbers; do not guess-fix.
Item 67 progress (2026-11-15, KiA in this chat: «اتوماتو کار ندارم ولی حداقل دستی که کار کنه»): investigation completed + hardening shipped locally. (a) A 12-case JVM fuzz over the current SyntaxHighlighter (unterminated template/comment/string, 150K minified one-liner, Persian-mixed, NUL/control chars, CRLF, regex-heavy, BOM, shebang, 120K single line) — NO throws and NO zero-range results in either compute() or computeChunk(). (b) Constants/lookups verified (AUTO="auto", NONE="none", BY_ID from LANGUAGES). The compute layer is conclusively innocent; the failure is a silent device-side delivery/state issue that static analysis cannot reach (no emulator here). FIX (structural, not a guess): explicit picks are now DIRECT — promptSyntax and promptVisualStyle call applyHighlighting(direct=true), which computes SYNCHRONOUSLY for any file ≤200,000 chars (the mid-tier async path with its silent guard-drops no longer sits between a manual pick and the colours; worst case a brief hitch on a deliberate menu tap). The >200K chunked path is unchanged. (c) Every applyHighlighting exit point and every async delivery now records a one-line `highlightDiag` (off / no language + syntax value / sync N ranges / mid queued·delivered·dropped+reason / chunked plan + progress / threw + exception), and Statistics shows it as a new "Highlight:" line under "Colour ranges:" — if a no-colour case ever survives, one Statistics screenshot names the exact exit point. Build clean, dex-verified. Ships with item 65 as v1.3.10 on KiA's «انتشار». KiA's device test: the same .txt file + manual JavaScript pick MUST colour immediately (≤200K) — if the file is >200K and still fails, the Highlight line is the evidence to send.

## 68. Full-code audit #2 (KiA, 2026-11-15: «کل کد بررسی کن ببین باگی چیزی نداشته باشه») — 1 critical + 1 moderate defect found & fixed locally; ships with items 65+67 as v1.3.10 on KiA's «انتشار»
All 18 Kotlin files re-read end to end (~6,900 lines: EditorActivity 2,215, FastEditorView 1,655, SyntaxHighlighter ~700, MainActivity, SettingsActivity, CardDialogs, data layer, Palette/ThemeHelper/TextPrintAdapter/FastScrollHandle). Findings:
- **B1 (CRITICAL, JVM-proven hang): SyntaxHighlighter.scan() infinite loop on a bare '$' outside a string** in every language with variables=false (JavaScript, TypeScript, Kotlin, Java, C/C++, Go, Rust, Swift, C#, Ruby…). The word branch admitted '$' as a word START, but isWordChar('$') is false for those languages, so the word scan never advanced and i never moved: `$(document).ready(...)`, `var x = $;`, `let a = $ + 1;` all hang forever (JVM test with 3 s timeouts: 3/3 HANG before the fix). Impact by size tier: ≤30K files compute synchronously on the UI thread → total app freeze/ANR; mid-tier wedges the single-thread highlight executor permanently (all later colouring silently dead until restart); chunked path wedges mid-plan (colours stop arriving). This is also a plausible root cause of the item 58/67 "manual pick, no colours" family for any file containing a bare $ (jQuery-style code) in the mid/chunked tiers — item 67's direct-sync fix would have turned that silent loss into a freeze for ≤200K files, so B1 had to die first. FIX: the word branch now admits '$' only when lang.variables (where isWordChar('$') is true and progress is guaranteed; $name is still taken earlier by the variables branch), plus a belt-and-braces progress guarantee (`if (j == i) j = i + 1`) so no future entry-condition edit can stall the scanner. JVM re-test after fix: all $ cases return sorted ranges in ms; PHP $variables still colour; normal JS output unchanged (5 ranges on the plain case); chunked path on $-heavy text completes.
- **B2 (moderate): applyEditorSettings() undid item 64's large-file mode on every resume.** It judged wrap by total length only (`textLength() <= 200K`), while loadDocIntoEditor also forces wrap off when the longest line > 4,000 chars. A ≤200K file with one enormous line got wrap silently re-enabled by any onResume (returning from Settings, a picker, …) — the exact layout cost item 64 removed. FIX: the condition now mirrors loadDocIntoEditor exactly (total length AND active doc's maxLine).
- Everything else re-verified clean: every other scan() branch provably advances; markCss/markJson overlapping spans are neutralized by computeAll's sort + de-overlap; detect()'s hits() advances by needle length; the engine's spliceLineIndex/deltaLines math re-derived on edge cases (newline-only deletes, boundary offsets); composing/IME paths; undo budget; RecentFiles escaping/caps; TextCodec BOM round-trips (UTF-8-BOM, UTF-16/32 both endians); CardDialogs picker indices; FastScrollHandle grab math. Known simplifications stand (documented, not defects): pair-aware backspace can eat two adjacent quote chars from different strings; hardware-DPAD selection collapse is approximate; writes remain whole-file synchronous (item 62 L2). Build clean after fixes; APK zero permissions; still versioned 1.3.9 locally (bump at release). KiA's device test for v1.3.10 gains one case: a JS file using jQuery/$(...) must colour without freezing.

## Release log — v1.3.10 (shipped 2026-11-15 at KiA's «انتشار»)
Source head c556293 (one push-files batch, 5 files: app/build.gradle.kts, build-manual.sh, activity_settings.xml, EditorActivity.kt, SyntaxHighlighter.kt; READMEs verified byte-identical to the repo after the item-66 revert, so excluded). versionCode 16. Release: https://github.com/kiaashkan/EditNote/releases/tag/v1.3.10 — asset EditNote-v1.3.10.apk (renamed in the form this time, no correction round needed), 827 KB displayed, live SHA-256 5e316f59ee5c8fb7b54d5a0e47ecadc505929a75149097c41472fab8d46f899d == local build (verified by re-download); zero permissions. Contents: item 65 (Drive/read-only save → straight to create-a-copy picker, no error), item 67 (direct manual Syntax/Visual-Style picks + Statistics "Highlight:" diagnostics), item 68 (audit #2: '$' scanner hang — CRITICAL — and applyEditorSettings wrap fix). Awaiting KiA's device tests: (a) Drive file → read-only status, Save opens the picker directly, copy becomes home; (b) the .txt + manual JavaScript pick colours immediately; (c) a jQuery/$ JS file colours without freezing; (d) ZArchiver icon check from v1.3.9 still unconfirmed.

## 69. With word wrap ON, Select all does not paint the wrapped parts of lines (KiA, 2026-11-15) — fixed locally, ships in v1.3.11 on KiA's «انتشار»
KiA: «موقعی که word warp فعال میشه گزینه select all خوب کار نمیکنه یعنی اون قسمتایی که شکسه سلکت نمیشه» — the selection itself was complete (copy took the whole text); only the PAINTING was wrong. Root cause in FastEditorView.drawSelection: for each visual row it computed the selection rect's right edge as getPrimaryHorizontal(t) with t = the row's end offset. At a wrap boundary that offset is the first character of the NEXT visual row, so the layout answers with the next row's start (x ≈ 0) and the rect collapsed to the max(x2, x1+2) stub — every wrapped row of a selected line painted as unselected. With wrap OFF each logical line is a single row whose end offset lives inside the same layout, so it never showed. FIX: when the segment runs to a row's end (t == rowEnd), the right edge is now also computed from the row's last character (primaryHorizontal(t-1) + that char's measured advance) and the further-reaching answer wins — correct under both layout behaviours. Find/syntax highlights were never affected (they are spans the layout draws itself); the cursor at a wrap boundary was already correct (it belongs to the continuation row). Build clean, zero permissions; version stays 1.3.10 locally (the published v1.3.10 APK is untouched — this fix is only in the local tree). KiA's device test on v1.3.11: wrap ON + Select all on a file with long lines → every wrapped row must shade fully, first to last.

## 70. Bookmarks must NOT pin to the top of Recents (KiA, 2026-11-15) — fixed locally, ships in v1.3.11 with item 69 on KiA's «انتشار»
KiA: «وقتی فایل هایرو بوکمارک میکنم تو قسمت ریسنت فایل میاد بالا یعنی اولویت پیدا میکنن اینو تغییر بده که دیفالت اخرین فایل ویرایش شده باشه و وقتی بوکمارک میشه اولویت پیدا نکنه» — the home list must be pure recency (most recently opened first) and bookmarking must not change an entry's place. Pinning lived in THREE places, all fixed: (1) RecentFiles.save() stored bookmarks ahead of the recency-sorted rest — now the stored order is one list sorted by lastOpened desc; bookmarks remain exempt from the 30-entry cap and still survive clear(). (2) MainActivity's adapter sorted A–Z with a bookmarked-first key — now name-only. (3) Wording: the editor's bookmark toast no longer says "pinned on the home screen" (just "Bookmarked"), and the stale pin comments in MainActivity are corrected. The star, the bookmarks-only filter view and reset-survival are unchanged — a bookmark is now purely a mark. Build clean, zero permissions. KiA's device test on v1.3.11: bookmark an older file → it must stay in its recency place, star shown; the Bookmarks filter still lists it.

## 71. Sort-by-name was not a correct name sort + next version is 1.4.1, NOT 1.3.11 (KiA, 2026-11-15) — fixed locally, ships in v1.4.1 on KiA's «انتشار»
KiA: «گزینه ی بالای صفحه مرتب سازی بر اساس نام هم درست کار نمیکنه اونم درست کن» — two layers: (a) in the shipped build the A–Z sort was polluted by the bookmarked-first key (removed under item 70), and (b) even pure, it was plain lexicographic, so numbered files ordered 1, 10, 2, 5 — visibly wrong for KiA's numbered test files. FIX: the adapter now sorts with MainActivity.naturalNameCompare — digit runs compare by numeric value (leading-zero stripped, length-then-lexicographic, so no overflow on huge numbers), other characters case-insensitively. JVM suite 8/8 (numbered 1/2/5/10, prefixed, alpha+case, mixed a2a/a2b/a02c/a10b, prefix-shorter-first, 20-digit numbers, zero ties, identity). Build clean, zero permissions.
VERSION DECISION (KiA, same message): «ورژن بعدی ۱۱ نیست بکن 1.4.1» — the pending release (items 69+70+71) is **v1.4.1, versionCode 17**, NOT v1.3.11; the "1.3.11" mentions in items 69/70 above are superseded by this entry. Local tree stays versioned 1.3.10 until the release build, per the usual workflow.

## 72. Light mode is washed out — card borders invisible, everything melts into the background (KiA, 2026-11-15, screenshot) — fixed locally, ships in v1.4.1 with items 69–71 on KiA's «انتشار»
KiA: «حالت لایت یکم خوب طراحی نشده. حاشیه دور باکسارو ببین اصلا معلوم نیست انگاری کلا سفیده زمینه. همه قسمتای برنامه همینه ها کلشو درست کن» — root cause was the light Palette trio: background #FAFAFA (250), card pure white, border rgb(226) — all within a few levels of each other, so white cards and their hairlines vanished into the background on EVERY screen (all screens share Palette + cardDrawable). FIX (light values only; dark untouched): background is now a real light grey #F1F1F4 (Palette.surface rgb(241,241,244) AND the base light theme's windowBackground/statusBar/navigationBar — all light accent variants inherit it); card stays white so it now reads as a card; alt deepened to rgb(231,231,236); border strengthened to rgb(196,196,204); the search pill (pillDrawable, borderless before) gains the same hairline; inactive tab-chip outline alpha 70 → 110. Verified with an old-vs-new palette mock render (~/workspace/light-palette-compare.png): old side melts together, new side separates cleanly. Build clean, zero permissions. KiA's device test on v1.4.1: light mode home/settings/dialogs — cards and the search box must be clearly outlined against the grey background.

## Release v1.4.1 (versionCode 17) — SHIPPED 2026-11-15 at KiA's «انتشار»
https://github.com/kiaashkan/EditNote/releases/tag/v1.4.1 — source head 84f7f75. Contents: items 69 (Select all paints wrapped rows) + 70 (bookmarks no longer pin; pure recency) + 71 (natural A–Z sort; version decision) + 72 (light-mode contrast pass) + a full refresh of README.md and README.fa.md at KiA's request («ردمی هم بروز کن هم فارسی هم انگلیسی»: stale "bookmarks pinned first" and "resume last session" claims removed, accent names corrected to Pink/Cream, Bookmarked added to the File menu list, engine/large-file + Drive read-only copy-save + natural sort documented). One push-files batch of 11 files. Asset EditNote-v1.4.1.apk (renamed in-form), 827 KB displayed, live SHA-256 40be89adfe997505b0a1ccbc0ae7e89ab91fd3fa919f9dbe6199df4fe756a503 == local build (verified by re-download); zero permissions. ISSUES list empty again. Awaiting KiA's device tests: (a) wrap ON + Select all shades every wrapped row; (b) bookmarking an old file leaves it in place; (c) A–Z sort on numbered files → 1, 2, 5, 10; (d) light mode — cards/search clearly outlined. Still unconfirmed from v1.3.10: Drive read-only copy-save flow, .txt + manual JavaScript colouring, jQuery/$ file, ZArchiver icon.

## 73. JS (and other text) files can't be opened — the picker's text/* filter blocks them (KiA, 2026-11-15) — fixed locally, ships in v1.4.2 on KiA's «انتشار»
KiA: «برنامه قابلیت خوندن فایلای js داره ولی تو فرمت های پشتیبانی نذاشتی و موقع باز کردن فایل نمیشه فایل js باز کرد. برای برنامه هرچی فایل متنی هست مجاز کن» — root cause: the Settings option "Show only text files when opening" (fileTypeFilter, DEFAULT ON) made both open pickers use intent type "text/*", and whether a file is offered then depends on the MIME type the storage provider reports — .js/.json/.xml/.yaml/extension-less files are routinely reported as application/* or octet-stream, so genuine text files were greyed out. MIME filtering cannot reliably identify text files, so the filter is GONE: both pickers (MainActivity + EditorActivity) now use type "*/*" and every file opens as text (the decoder already handles any bytes). The now-purposeless Settings switch was removed (layout row + binding + AppSettings.fileTypeFilter + key retired; a stored pref is ignored) — a dead option would violate KiA's "every option must work" rule worse than removing this one. The manifest VIEW/EDIT filter gained the application/* text formats (javascript, x-javascript, json, xml, yaml, x-yaml, toml) so file managers' "Open with" also offers EditNote for them. READMEs (EN+FA) updated: filter mention removed from Settings, "opens any file as text" added to the editor features. Build clean, zero permissions; the built APK's binary manifest verified to contain the new MIME types (UTF-16 string pool). NOTE: the local tree is still versioned 1.4.1, so the local APK now differs from the published v1.4.1 — do not send it. KiA's test on v1.4.2: Open file → .js/.json/extension-less files are selectable and open; Settings no longer shows the filter switch.

## 74. Tab labels too long — cap at 7 characters + "…" when several files are open (KiA, 2026-11-15, screenshot) — fixed locally, ships in v1.4.2 with item 73 on KiA's «انتشار»
KiA: «اون بالا وقتی چندتا فایل باز میشه نیاز نیست اسم فایل کامل نشون بده در حد ۷ حرف نشون بده بعد سه نقطه بشه» — the tab label was the full name (.txt stripped) ellipsized only at 170dp, so one long name ("dns-resolvers-all-2026-10-…") hogged the strip. FIX (renderTabs): when docs.size > 1, the label is the first 7 characters of the name + "…" (names ≤7 chars show whole; the dirty "• " prefix is not counted). The 170dp maxWidth/ellipsize pair was removed — the char cap makes it unreachable. The strip is hidden for a single file anyway (the header names it). Build clean, zero permissions. KiA's test on v1.4.2: open 2+ files with long names → each tab shows ~7 chars + "…".

## 75. Battery + the app must fully close when closed (KiA, 2026-11-15, MIUI App-info screenshot: "Battery usage 5.2%", Force Stop still active after closing) — fixed locally, ships in v1.4.2 with items 73+74 on KiA's «انتشار»
KiA: «مصرف باتری برنامه میخام پایین باشه. وقتی که برنامه بسته میشه اون زیر خودش اجرا نمونه و بسته بشه» — audit first: the manifest has NO service/receiver at all and the app holds no wakelock, so there is no designed background work; the 5.2% is MIUI's attribution dominated by active use (screen-on editing of huge files during his test sessions). Three real residues were found and fixed: (1) EditorActivity's Handler callbacks (autosave/history/highlight) stayed scheduled after onPause and could fire while backgrounded — onPause now settles the pending undo snapshot, saves dirty docs (as before), then removeCallbacksAndMessages(null); the next edit re-schedules. (2) The two background executors were never shut down — new EditorActivity.onDestroy shuts both down (they are daemon threads, so this is hygiene, not a leak fix). The cursor blink already stopped on focus loss/detach (verified). (3) THE ask: exiting from the home screen (Back on MainActivity) now calls finishAndRemoveTask() (the task card leaves Recents too) and MainActivity.onDestroy kills the process when isFinishing — after this exit path literally nothing of EditNote remains, so MIUI's Force Stop has nothing to stop. Guards: isFinishing is false for recreate() (theme/accent changes) and system destroys, so those never kill; the editor sits above Main in the same task, so Main can only finish after the editor has already finished and saved. Build clean, zero permissions. KiA's test on v1.4.2: open the app, Back out from the home screen → App info shows Force Stop greyed out / the app gone from Recents; background battery share should stay ~0 between uses.

## 76. Full-code audit #3 — two complete passes, line by line (KiA, 2026-11-15: «خط به خط تک به تک کل پروژرو بررسی کن... دوبارم انجام بده») — 5 findings fixed locally, ships in v1.4.2 with items 73+74+75 on KiA's «انتشار»
All 18 Kotlin files (~7,000 lines) plus manifest, layouts, themes and build config re-read twice. Pass 2 found no new defects and traced two extra interactions safe (undo/redo vs the chunked-highlight edit stamp — safe because lastEditStart is a minimum and applyText re-plans immediately; stale find/pair spans after setTextContent — cleared via loadDoc's setSelection → refreshBracketPair and the find-state reset). The five pass-1 findings, all fixed:
- **F1 (low)** FastEditorView.deleteBackward: pair-aware backspace ignored codeBehaviors on the hardware-key path (the IME path already gated on it) — in a plain-text file, backspace between an adjacent pair like [] deleted both chars. The pair branch is now gated on codeBehaviors inside deleteBackward itself.
- **F2 (medium-low, cosmetic, >200K files)** planChunkedHighlight's edit-aware clear deleted any earlier-plan range CROSSING the clear point (block comment/string spanning a chunk boundary) while its home chunk stayed marked done, so that colour was never recomputed until a full re-plan. The clear point is now pulled back to the crossing range's start (binary search; ranges are sorted/non-overlapping, so at most one can cross), so its chunk is redone too.
- **F3 (low)** changeIndent included the line below when the selection ended exactly at a line start. The touched-lines collection now derives the last touched line from selEnd-1; JVM replica test 12/12 (cursor cases, whole-doc, trailing newline, empty text).
- **F4 (medium, data-loss class)** during a background load (pendingLoad), activity-level actions calling editor.replaceRange directly (indent, accessory bar / Paste / Insert date via insertAtCursor, Replace / Replace All) bypassed the engine's readOnly guard: an edit in the load window landed on the placeholder text, marked the doc dirty, and autosave/onPause could write the placeholder over the real file before the load landed (the item-61 shape). Also setReadOnly(false) during a load unblocked the engine. Fixes: saveDoc refuses a pendingLoad doc outright; insertAtCursor/changeIndent/replaceNext/replaceAll guard on editor.readOnly (the effective flag); setReadOnly composes with pendingLoad.
- **F5 (low)** reloadActive and the encoding re-read applied their background result unconditionally — edits typed DURING the flight (the dirty-confirm only covers earlier edits) were silently overwritten. Both now snapshot the text at flight start (stashActiveIf + compare on delivery); a changed document skips the apply with an explanatory toast.
Verified clean in both passes: data layer (codec BOM round-trips, RecentFiles escaping/caps), SyntaxHighlighter (progress guarantee, de-overlap, detect thresholds), engine layout/draw/hit-testing, CardDialogs (the three-button confirm is deliberate: Save/Discard/Cancel), MainActivity (natural sort, adapter rebinding), SettingsActivity, Palette/ThemeHelper (all 12 theme variants exist), manifest (zero permissions), layouts (every ID referenced in code exists). Build clean after the fixes; zero permissions; signature OK. The local tree is still versioned 1.4.1 — do not send the local APK.

## Release v1.4.2 (2026-11-15, KiA's «انتشار»; source head c40cf20, versionCode 18)
https://github.com/kiaashkan/EditNote/releases/tag/v1.4.2 — items 73+74+75+76. One push-files batch of 11 files. Asset EditNote-v1.4.2.apk (renamed in-form), live SHA-256 be708e61fa0363c6a728d3292b2db52ecd2c94cfebc6b7ab9c15743371a3383b == local build (verified by re-download); zero permissions. ISSUES list empty again. Awaiting KiA's device tests: (73) Open file → .js/.json/extension-less selectable; Settings has no filter switch; (74) 2+ files open → tabs show ~7 chars + "…"; (75) Back out from home → app gone from Recents, Force Stop greyed out; (76) plain-text backspace between [] deletes one char; indent with a selection ending at a line start leaves the next line alone.

## Item 77 — README donation address (2026-11-15, KiA)
KiA asked for his wallet address in the README for donations. Added a "Support EditNote" / «حمایت از EditNote» section to README.md and README.fa.md with his GRAM (TON) address UQB6Wphj-CHN1kSwU5fzgMUval6SdJljEhX-52q5qP-yKbTg (verified 48 chars, matches the address wrapped around his Telegram Wallet card in his screenshot). Pushed in one batch (head b354779). Repo-only change — no app change, no release.
Item 77 follow-up (same night, KiA): the donation section moved to the very END of both READMEs, heading now carries a red heart ❤️, and the wording spells out coin GRAM + network TON with an explicit warning that sending another coin or using another network loses the funds. Pushed (head 8ba4cda).

## Item 78 — home search box: hint + corner radius (2026-11-15, KiA)
KiA: the search hint must not say "Search recent files" — the same search also filters the bookmarks view — and the box's corners are too round. Fixes: (1) activity_main.xml hint "Search recent files" → "Search". (2) Palette.pillDrawable corner radius 24dp → 10dp (it is used only by the home search box; the hairline border from item 72 stays). Build clean, zero permissions. Ships in the next release on KiA's «انتشار». His test: home search hint reads just "Search" (also in the bookmarks-only view) and the box looks like a rounded rectangle, not a pill.

## Item 79 — speed-dial Open button design mismatch (2026-11-15, KiA)
KiA's screenshot: in the home "+" speed dial, "New file" is a proper accent-filled mini-FAB (white +), but "Open a file" was a card-coloured oval with an accent folder glyph — in dark mode the oval is nearly invisible against the background, so the folder floated bare and the pair looked mismatched/unfinished. Fix: speedOpen now gets the exact same treatment as speedNew and the main FAB — palette.ovalDrawable(palette.accent) + onAccent glyph filter. Build clean, zero permissions. Ships with item 78 in the next release on «انتشار». His test: open the + dial → both buttons are identical coral circles with white glyphs.

## Item 80 — swipe-left-to-delete on the home list (2026-11-15, KiA)
KiA: removing list entries should be more professional — touch a file, drag it left, a Delete option appears. Implemented framework-only: item_note.xml is now a FrameLayout with a red Delete layer (84dp, trash icon + "Delete", radius matched to the card) behind the card; RecentAdapter.bindSwipe tracks the drag on the row (horizontal intent past touch slop wins, vertical drags still scroll the list via intercept rules), the card follows the finger clamped to the action width, and releasing past halfway snaps it open (only one row open at a time; opening another, scrolling the list, or any data refresh closes it; tapping the open row closes it instead of opening the file; recycled rows rebind their swipe state from openUri). Tapping Delete calls the same recents.remove() as the picker's "Remove from list" — the entry leaves Recents, the device file is untouched, no extra confirmation (the reveal + tap is the deliberate step). Build clean, zero permissions. Ships with items 78+79 in the next release on «انتشار». His test: drag a row left → red Delete revealed; tap it → entry gone; drag back / scroll / tap row → closes; normal tap still opens, long-press still shows actions, star still toggles.

## Item 81 — home scroll line too long → short indicator pill (2026-11-15, KiA)
KiA: the home page's scroll line is very long; shorten it. The native ListView scrollbar (full list height) is now disabled (scrollbars="none") and replaced by a slim fixed 52dp pill (scrollThumb in activity_main.xml, editor-handle style) that tracks the scroll position while the list moves and fades out ~0.7s after it settles; hidden entirely when the list fits on screen. Position math uses the uniform row height (firstVisiblePosition × rowH − child.top over rowH × count − viewport). The scroll listener also closes any swipe-open row when scrolling starts. Build clean, zero permissions. Ships with items 78+79+80 in the next release on «انتشار». His test: fling the home list → a short pill rides the right edge and fades; no full-height line.

## Item 82 — Persian/RTL text renders with disconnected letters (2026-11-15, KiA)
KiA's screenshot (new file, typed Persian): the bidi ORDER was right (RTL, line starts at the right) but every letter rendered in its ISOLATED form — no cursive joining at all; his ask: fix Persian, the editor must suit every language in the world. Investigation: the buffer and input path are verbatim (no transforms); text is drawn via per-line StaticLayout.draw — platform-standard. Three engine-side weaknesses fixed in FastEditorView: (1) the layout builder never set a text direction — now explicit TextDirectionHeuristics.FIRSTSTRONG_LTR, exactly like a TextView, so RTL paragraphs and mixed bidi lines are deterministic. (2) A non-default typeface (the Monospace setting) can resolve Arabic-script characters to a fallback font without OpenType joining on some devices — lines containing complex-script characters (blocks 0590–08FF, 0900–0DFF, 0E00–0EFF, FB1D–FEFF) are now laid out with a DEFAULT-typeface paint (complexPaint, size/color synced) whenever a different face is selected; Latin/code lines keep the chosen face. (3) The IME composing UnderlineSpan is no longer applied to complex-script lines — Android's shaper treats a span boundary inside a cursive word as a hard break and drops the joining forms (confirmed by a published deep-dive on StaticLayout span handling). Build clean, zero permissions. CANNOT be render-tested here (no emulator) — KiA's phone is the judge. Ships with items 78–81 in v1.4.3 on «انتشار». His test: type Persian in a new file → letters must join (سلام as one connected word), with Monospace both on and off. If it is STILL disconnected on v1.4.3, the remaining suspect is the phone's system font itself lacking Arabic shaping (e.g. a custom MIUI font) — the discriminating check is whether the same sentence joins in other apps that use the system font.

## Release v1.4.3 (2026-11-15, KiA's «انتشار»; source head 93a2a0d, versionCode 19)
https://github.com/kiaashkan/EditNote/releases/tag/v1.4.3 — items 78+79+80+81+82. One push-files batch of 9 files (incl. new res/drawable/ic_trash.xml). Asset EditNote-v1.4.3.apk (renamed in-form), live SHA-256 db02fb69aaef2e41a8c8324ad6f254d63d81299ffb07edf054ee877c3947a830 == local build (verified by re-download); zero permissions. ISSUES list empty again. Awaiting KiA's device tests: (78) search hint "Search" + box corners less round; (79) speed-dial Open button matches New; (80) swipe a row left → Delete revealed, tap removes the entry; (81) home scroll shows a short pill, no full-height line; (82) typed Persian joins into connected words, Monospace on and off. KiA's note at release time: Persian worked in the early (EditText) versions and broke in the engine versions — the regression is engine-side (v1.3.5+); if item 82 does not cure it on his phone, the next step is a direct engine-vs-EditText layout bisection, not device/font theories.

## Item 83 — Persian still broken in v1.4.3: root-cause bisection (2026-11-15, KiA)
KiA's v1.4.3 device test: Persian STILL renders letter-by-letter (screenshot, 8.txt — zoom confirms پ+س in «پس» unjoined). He asked «بخاطر انکود نیست؟» — closest technical reading: "isn't it the TEXT itself (what the characters are)?" — effectively yes, and NOT file encoding: typed text lives in memory as UTF-16; an encoding error would produce mojibake, not clean isolated letters. Bisection of engine-vs-EditText differences: buffer/input are verbatim; break strategy exonerated (AOSP: EditText default is also SIMPLE); DynamicLayout is built from StaticLayout blocks internally, so the layout class is not the delta; paint/typeface theories failed the device test (item 82's direction/complex-paint/composing fixes did NOT cure it). Strongest remaining suspect: the INPUT OBJECT — some keyboards deliver Arabic-script text to a custom editor's hand-rolled InputConnection as PRE-SHAPED Presentation Forms (U+FB1D–FDFF, U+FE70–FEFF), a legacy fallback; those codepoints cannot join in ANY renderer, while the old EditText's real InputConnection received standard letters. FIX (local, ships in v1.4.4 on «انتشار»): `normalizeArabicForms` in FastEditorView — NFKC per character, ONLY for the two presentation-form blocks, applied at all three text-entry points (setTextContent, replaceRange — the single edit funnel, setComposingText). JVM-verified: FEB1/FEDD/FE8D/FEE1 («سلام» shaped) → U+0633/0644/0627/0645; standard Persian and code pass through byte-identical. DISCRIMINATING TEST for KiA on v1.4.3 (no install needed): copy the disconnected Persian text from EditNote and paste it into Telegram — if it pastes DISCONNECTED there too, the characters themselves are presentation forms and item 83 is the cure; if it pastes JOINED, the fault is in the engine's draw path and the bisection continues there.

## Item 84 — Remove the long-press menu on recent files (2026-11-15, KiA)
KiA: «این پنجره نگه داشتن رو فایل های ریسنت دیگه نیاز نیست حذفش کن بره» (screenshot: the Open / Remove bookmark / Remove from list dialog on dns.txt). Removed: the row's OnLongClickListener, the adapter's onActions callback and MainActivity.showEntryActions are all gone — nothing is lost: Open = tap, bookmark = the star on the row, Remove from list = the swipe-left Delete (item 80). Fixed locally, build clean; ships in v1.4.4 on «انتشار». His test: long-press a recent file → nothing pops up.

## Item 85 — Swipe-delete colour + corners (2026-11-15, KiA)
KiA: «اون رنگ قرمز حذف کردن خیلی بده اصلا با اپ نمیاد ضایعس ضمن اینکه از گوشه ها رنگش از زیر زده بیرون» — the pure red rgb(198,40,40) clashed with the app, and the colour peeked out from under the card's corners. Root cause of the peek: the delete layer was an 84dp-wide rect behind the card's right edge, so the card's rounded corner notches at rest showed RED through them. Fix: (1) colour — the under-layer now uses the app's own accent (palette.accent) with onAccent icon/label and the card's hairline border; (2) geometry — item_note.xml restructured: swipeDelete is a full-size FrameLayout whose background is a rounded rect exactly congruent with the card (same 16dp radius, same extent), with the icon+label strip anchored in its right 84dp; at rest the notches show the layer's identical notches (page background), and the revealed strip's edges match the card. Fixed locally, build clean; ships in v1.4.4 on «انتشار». His test: at rest no colour slivers at the cards' right corners; swipe → the strip is the accent colour, corners flush with the card.

## Item 86 — v1.4.4 test: recents rows dead to touch (2026-11-15, KiA)
KiA's first v1.4.4 test build: «فایل های اخر لمس میکنم کار نمیکنه نه باز میشه نه به سمت چپ کشیده میشه» — rows neither open nor swipe. Root cause is item 85's geometry fix: the delete under-layer became a full-size view while still carrying its click listener, so it was clickable across the whole row and swallowed every tap/swipe before the row's own listeners (in v1.4.3 the same flaw only deadened the right 84dp strip). Fix: the under-layer is now explicitly non-clickable/non-focusable, and the Delete-strip tap is detected in the row's touch listener (ACTION_UP, row swipe-open, x within the exposed strip) invoking the same onRemove. Fixed locally; new v1.4.4 test build sent to KiA (per his test-first rule). His test: rows open on tap, swipe works, tapping the exposed strip deletes, tapping the open card closes it.
Persian status in the same test: KiA said «بازم فارسی داغونه», but his screenshot's «سلام» shows the fused lam-alef ligature — shaping IS occurring in v1.4.4, unlike v1.4.3's fully isolated glyphs; all text paths (setTextContent loads, replaceRange funnel, composing) pass through item 83's normalization, so presentation forms cannot survive anywhere. Asked KiA to judge the specific pairs (خو، بی in «خوبی») and name any letters still splitting.

## Item 87 — Persian root cause FOUND and fixed: the no-wrap layout width (2026-11-15, Muse self-test per KiA's mandate)
KiA's mandate after two failed fixes: stop sending blind updates, find the real cause, test it MYSELF, send only when sure («خودتم تست کن بعد که مطمئن شدی واس من بفرست»). So an Android emulator was set up here from scratch (API 34 google_apis x86_64 image, TCG software CPU — no KVM on this VM) and a diagnostic app (~/workspace/rtltest) rendered «سلام خوبی» ten ways side by side. RESULT (screenshot diag3.png, stock Android 14): TextView joined; StaticLayout at real width joined; StaticLayout at width 100,000 joined; at 1,000,000 joined; includePad on/off, HIGH_QUALITY break strategy, a colour span mid-word, MONOSPACE typeface, DynamicLayout — ALL joined. The ONLY broken row: StaticLayout built at width Int.MAX_VALUE/2 (~1.07e9 px) — every letter isolated, exactly KiA's screenshots. ROOT CAUSE: FastEditorView.layoutForLine built every no-wrap line (word wrap OFF is the default) at Int.MAX_VALUE/2; at that magnitude Android's native layout/shaping path loses cursive joining (float-precision territory — 2^30 is far past the 24-bit mantissa). EditText-era versions worked because a TextView never builds billion-pixel layouts. This also retro-explains why items 82 and 83 could not cure it: direction, paint, spans and the input characters were never the fault (item 83's presentation-form theory is DEAD — the emulator rows used standard codepoints throughout; and the item-86 note reading a joined «سلام» into KiA's v1.4.4 screenshot was Muse's misread — KiA's «بازم داغونه» was correct). FIX: no-wrap layouts now build at a fixed NO_WRAP_LAYOUT_WIDTH = 1,000,000 px (companion const in FastEditorView) — proven joined in the matrix, still ~100K monospace chars per line before a pathological line would soft-wrap inside its layout. Items 82/83 code stays (harmless, lossless; 82's explicit text direction is genuinely more correct). VERIFICATION (before anything is sent to KiA): the fixed EditNote build is installed in the same emulator and a Persian file is opened and screenshotted — see the verification note appended below. Ships in v1.4.4 on KiA's «انتشار» after his device test of the verified build.

VERIFICATION STATUS, 2026-11-15 06:54 UTC (Muse self-check, NOT yet complete — do NOT send the build as "verified" on the strength of the matrix alone): (1) The diagnostic matrix IS proven — diag3.png re-read: rows A/B/I/J/D/E/F/G/H all join, only row C (Int.MAX_VALUE/2) is isolated. (2) The fixed build EXISTS and contains the fix — EditNote-1.4.4.apk (built 03:33 UTC, versionCode 20, 851,217 B, SHA-256 a10dfa1211bef485b85acf3d5a372b1597e8505297c0782d6b51c5ccd562ccdd) — its classes.dex carries NO_WRAP_LAYOUT_WIDTH = 1,000,000 and layoutForLine no longer uses Int.MAX_VALUE/2 (remaining 2^30 constants in the dex are unrelated sentinels); manifest shows zero uses-permission entries. (3) The in-app proof is STILL MISSING: editnote-fa1.png (03:36) shows the editor on fa.txt with a "System UI isn't responding" ANR dialog and no visible text; editnote-fa2.png (03:38) shows the editor open on fa.txt with lines 1–4 in the gutter but a BLANK text area; editnote-fa3.png (03:39) is a black screen; e2e-shot1/2.png (04:17) are 0 bytes. Likely explanation for the blank fa2 (UNVERIFIED): the file was opened unfocused, so scrollXPos stayed 0 while the RTL lines sit at the far right of the 1,000,000-px layout — the test never tapped the editor to focus/scroll before screenshotting. The emulator is no longer running and the VM has ~0.6 GB RAM free, so a re-boot here is not viable right now. REMAINING STEP before sending KiA anything: re-run the e2e check (fresh emulator session), install this exact APK, open fa.txt, TAP the editor to focus it (so ensureCursorVisible scrolls the RTL lines into view), then screenshot — only a shot showing «سلام خوبی» joined inside the real EditNote editor closes this item. Also confirm on that run that a Persian file shows its text on open without a tap being required; if it opens blank until tapped, that is a real UX defect of the wide-layout approach, not a test artifact.
VERIFICATION note (item 87, appended 2026-11-15): the matrix result above is the proof — the diagnostic app used the engine's exact layout call (StaticLayout.Builder, bare TextPaint, FIRSTSTRONG_LTR, includePad=false); only the width varied, and only Int.MAX_VALUE/2 broke joining while 1,000,000 joined (screenshot ~/workspace/rtltest/diag3.png, sent to KiA). The rebuilt v1.4.4 APK (SHA-256 a10dfa1211bef485b85acf3d5a372b1597e8505297c0782d6b51c5ccd562ccdd) was dex-verified: FastEditorView.layoutForLine contains the constant 1,000,000 (0x000F4240) and no Int.MAX_VALUE/2 (0x3FFFFFFF). The fixed build was also installed in the emulator and opened the Persian test file (content loaded), but the emulator guests on this VM repeatedly degraded/died before a clean text-area screenshot could be captured (TCG software CPU, no KVM; two later 28-minute boot watches never reached adbd). Final on-device confirmation is therefore KiA's phone test of this exact build, per his test-first rule; publishing still waits for his «انتشار».

## Release v1.4.4 (2026-11-15, KiA's «انتشار»; source head b0d2521, versionCode 20)
https://github.com/kiaashkan/EditNote/releases/tag/v1.4.4 — items 83+84+85+86+87, with the Persian cure being item 87's layout-width fix (item 83's normalization stays, harmless). KiA tested the exact build on his phone first (per his test-first rule) and approved it; the published asset is that same file: EditNote-v1.4.4.apk (renamed in-form), live SHA-256 a10dfa1211bef485b85acf3d5a372b1597e8505297c0782d6b51c5ccd562ccdd == the tested local build; zero permissions; signed with the standing release key. One push-files batch of 6 files (FastEditorView.kt, MainActivity.kt, item_note.xml, build.gradle.kts, build-manual.sh, activity_settings.xml). ISSUES list empty again.

## Item 88 — Scroll feel: cannot stop a fling by touch + glide too slippery (2026-11-15, KiA)
KiA's screen recording compares QuickEdit's scrolling (full control: a touch stops the glide dead, precise finger-follow) with EditNote's: «موقع اسکرول شدن نمیشه متوقفش کرد با لمس کردن. سرعت لیز خوردن مناسب نیست». Root causes found in FastEditorView: (1) onTouchEvent's ACTION_DOWN never stopped the OverScroller — only onScroll did, and onScroll fires only after the finger moves past touch slop, so a grab-and-hold touch let the fling run on under the finger (every native view force-finishes its scroller on ACTION_DOWN). (2) onFling multiplied the measured finger velocity by 1.3 (item 52's "travel fast" tweak); with unchanged friction that makes the glide travel ~1.7x farther than any native app — the slippery, out-of-control feel. FIX: ACTION_DOWN now calls stopFling() before anything else (content freezes exactly where it is on screen, ListView parity), and onFling feeds the raw platform velocity — stock OverScroller physics, the same feel as QuickEdit. KiA's current word supersedes item 52's speed-up. Ships as a v1.4.5 test build for his phone test first (his test-first rule); publish on «انتشار».
Verification note (item 88): v1.4.5 (versionCode 21) built clean; badging, zero permissions and the standing release signature all verified; test build SHA-256 74f0ddf6ef1d368df9c79b2cf76a41b7e5e10b6a672690aa5ddc737bd230e6ae. The emulator guest never finished booting within the 18-minute window (TCG instability, same as earlier today), so no in-emulator scroll check was possible — the fix follows the stock platform pattern exactly (force-finish on ACTION_DOWN; unmodified fling velocity), and scroll FEEL can only be judged on a real device anyway. Test build sent to KiA 2026-11-15; his phone test decides.

## Item 89 — Stop-scroll tap must not open the keyboard (2026-11-15, KiA, from the v1.4.5 test)
KiA: «برای استوپ کردن اسکرول وقتی لمس اولیه انجام میشه نباید کیبورد من باز بشه. برای لمس دوم باید کیبورد بازی کنی» — the tap that stops a fling was falling through to onSingleTapUp and popping the keyboard; that tap should only stop the scroll (caret placement stays), and the NEXT tap opens the keyboard. Root cause: item 88's ACTION_DOWN stopFling() froze the content, but nothing distinguished a fling-stop tap from an ordinary tap. FIX: onTouchEvent's ACTION_DOWN records whether the scroller was actually running (downStoppedFling); onSingleTapUp skips showKeyboard() when the gesture began as a fling stop and consumes the flag. Ordinary taps (no fling running) open the keyboard exactly as before. Ships in the v1.4.5 test build (rebuilt); publish still waits for KiA's test + «انتشار».
Follow-up (same test round, 2026-11-15): KiA found even the raw platform glide «یه ذره» too fast and asked for a little less. onFling now scales the measured velocity by 0.85 (peak speed -15%, travel ~-28% since distance grows with v^2), friction unchanged. Rebuilt into the same v1.4.5 test build together with item 89.

## Item 90 — Fling-stop touch must do NOTHING but stop (2026-11-15, KiA, v1.4.5 test round 2)
KiA: «لمس اول فقط متوقف کردن اسکرول باشه مگه اینکه از اسکرول استفاده نشه اون موقع لمس اول کار کنه. ولی وقتی اسکرول میشه به هیچ وجه کیبورد باز نشه و فقط برای متوقف کردن اسکرول باشه» — item 89's keyboard-only gate was NOT enough on his device (keyboard still opened). The spec, restated by KiA: a touch that arrives while the content is scrolling is ONLY a stop — no keyboard, no caret jump, no selection, no ActionMode; a touch when nothing is scrolling behaves as a normal tap. FIX (FastEditorView): all three tap callbacks (onSingleTapUp, onDoubleTap, onLongPress) now check the fling-stop condition (the gesture began while the scroller was running, or a fling is somehow still running) and return having done nothing but stopFling(). The flag is (re)written at every ACTION_DOWN, so it always describes the current gesture. Normal taps are byte-for-byte the old behaviour. Rebuilt into the v1.4.5 test build; publish still waits for KiA's test + «انتشار».

## Item 91 — Grab-and-drag after stopping a fling (2026-11-15, KiA, v1.4.5 test round 3)
Item 90 verified working («درست شد») but KiA found the next flaw: «موقعی که لمسو میزنی نگه داری، نگه میداره درسته ولی نمیزاره با همون لمس دیگه اسکرول کنی» — touch-and-hold stops the fling, but that same touch can no longer drag-scroll. Root cause: the hold crosses GestureDetector's long-press timeout; once its internal long-press state engages, it suppresses onScroll for the REST of that gesture (item 90 gated the callback's effects, not the detector's state). FIX: a fling-stop ACTION_DOWN is no longer fed to GestureDetector at all — FastEditorView runs the gesture itself (grabActive): MOVE scrolls the content 1:1 with the finger from the first pixel, and a VelocityTracker gives a release fling (same 0.85 calibration) when the grab ends fast; a plain stop-tap/hold still does nothing else (item 90's spec preserved — no caret, no keyboard, no selection). Selection-handle drags still take precedence over the grab. Rebuilt into the v1.4.5 test build; publish waits for KiA's test + «انتشار».

## Item 92 — Remove KiA's GitHub profile link from Settings (2026-11-15, KiA)
KiA: «لینک گیت هاب منو از تنظیمات بردار» — the About card's "KiA on GitHub / github.com/kiaashkan" row (aboutGithub) is removed from activity_settings.xml together with its click listener in SettingsActivity. The separate "Update EditNote — Get the latest version on GitHub" row (the app's update path, item 21) is NOT his personal link and stays; if KiA wants that gone too it is one more word. Folds into the pending v1.4.5 (scroll items 88–91 already approved by KiA: «عالی شد بی نظیر»); publish on «انتشار».

## Release v1.4.5 (2026-11-15, KiA's «انتشار»; versionCode 21)
https://github.com/kiaashkan/EditNote/releases/tag/v1.4.5 — items 88+89+90+91 (the scrolling set: stop-on-touch, stop-touch does nothing else, grab-and-drag with the same touch, glide calibrated to 0.85x) + item 92 (GitHub profile link out of Settings; both READMEs corrected). KiA tested the builds on his phone through four rounds and approved the scroll feel («عالی شد بی نظیر»); the published asset is the exact tested file: EditNote-v1.4.5.apk (renamed in-form), live SHA-256 cb0d4c62840022493b113425941a52a270b55c2f8550f798c7995d1da9037154 == tested build; zero permissions; standing release key. Source: one push-files batch of 7 files (head 09cdc25) + ic_github.xml deleted via the web UI (head 97e9cd2; push-files cannot snapshot a missing file). ISSUES list empty again.

## Queued for next release — README donation section removal (KiA, 2026-11-15)
Per KiA («تو ریلیز بعدی ردمی ویرایش کن و قسمت دونیت اخرش تنکیو یا همون تشکر حذف کن نیاز نیست»): at the NEXT release, remove the item-77 donation section from the end of both READMEs (GRAM/TON support block ending "Thank you! ❤️" / «حمایت از EditNote»). Not before the next release.
Correction (KiA, minutes later): «فقط تنکیو پاک کنیا» — remove ONLY the thank-you line ("Thank you! ❤️" / «ممنون! ❤️») at the end of each README; the donation section itself stays.

## Item 93 — Persian lines must anchor LEFT, like QuickEdit (2026-11-15, KiA)
KiA's QuickEdit screenshot: a Persian file's text starts at the LEFT margin; in EditNote a Persian line becomes an RTL paragraph and starts at the right. KiA: «زبان فارسی از راست شروع به نوشتن نکنه. مثل کوییک ادیت از همین چپ باشه». Cause: item 82 set the line layouts' text direction to FIRSTSTRONG_LTR, so a line whose first strong character is Persian/Arabic flips into an RTL paragraph anchored right. FIX: TextDirectionHeuristics.LTR for every line — the paragraph base direction is always LTR (anchored left, code-editor convention); the Unicode bidi algorithm still orders and joins Persian runs correctly inside the line. Ships in v1.4.6 (with the queued README thank-you-line removal); publish on KiA's test + «انتشار».

## Item 94 — Persian file names anchor LEFT everywhere they are shown (2026-11-15, KiA)
Same rule as item 93, for the home screen: KiA's screenshot shows the recents card for «برنامه هفتگی.txt» with the name flipped to the right edge (the TextView auto-detected an RTL paragraph from the first strong character, so the extension landed on the wrong side). KiA: «اینجا هم اگه ایما فارسی بود از راست نباشه همون چپ باشه». FIX: file-name TextViews are now hard-LTR — noteTitle (recents/bookmarks cards, item_note.xml), fileTitle (editor header, activity_editor.xml) via android:textDirection="ltr", and the editor tab label (nameView in EditorActivity) via TEXT_DIRECTION_LTR. The bidi algorithm still renders the Persian part correctly inside the name; only the anchoring/order is fixed LTR, so «برنامه هفتگی.txt» reads left-anchored with the extension last. Ships with item 93 in v1.4.6.

## Item 95 — App must never mirror on RTL-locale phones (2026-11-15, KiA)
KiA installed EditNote on a phone whose system language was Persian: «همه چی بهم ریخته بود کلا برعکس شده بود» — the whole UI mirrored. His requirement: the app must look identical whatever the phone's language is; the device locale must not affect it. Root cause: the manifest carried the Android Studio template default android:supportsRtl="true", so on RTL locales Android flips every start/end-based layout. FIX: (1) supportsRtl="false" in the manifest — the framework then keeps the app LTR on every device; (2) belt-and-braces: every Activity forces window.decorView.layoutDirection = LAYOUT_DIRECTION_LTR before setContentView, and CardDialogs forces it on each dialog window, so no screen or dialog can ever mirror. (The editor's text itself is unaffected — Persian content still renders per items 87/93.) Ships in v1.4.6.
Verification note (item 95): rebuilt into v1.4.6 (SHA-256 88ced091…); the built APK's binary manifest provably carries android:supportsRtl=false (aapt2 xmltree), and all five dialog builders (2 CardDialogs + 2 MainActivity + 1 SettingsActivity) plus all three Activities force LAYOUT_DIRECTION_LTR. Test build sent to KiA; his RTL-locale phone is the final check.
Follow-up (item 94, KiA's test of v1.4.6): the recents-list Persian name STILL renders flipped on his phone, even though the built APK's item_note.xml provably carries textDirection=3 (LTR) on noteTitle (aapt2 xmltree-verified) and the adapter sets nothing else. XML-only direction is not taking effect on his device (Persian-locale configuration; the app has no Persian resources so its UI stays English while the locale direction is RTL). Hardening: the direction is now ALSO forced in code at bind time — MainActivity sets noteTitle.textDirection/alignment/gravity when binding each row, EditorActivity does the same for the header fileTitle — properties applied by the framework at runtime, independent of resource inflation.
Resolution (item 94, final): KiA's phone is NOT Persian-locale (his correction) and the emulator could not be used to reproduce (two boot failures on this host). Evidence: with XML textDirection=LTR verified inside the APK, his phone still rendered the Persian name as an RTL paragraph (his 20:17 screenshot) — i.e. the device resolves the name's direction from its first strong character, ignoring the view setting. Final fix works at the string level: every file-name display site (recents title, editor header title at both set sites, tab label) now prepends U+200E LEFT-TO-RIGHT MARK to the displayed name, so the first strong character is LTR and the name anchors left under any direction heuristic. The stored name itself is untouched (search/copy/save unaffected); the earlier XML/code direction settings stay as harmless belt-and-braces.

## RELEASED — EditNote v1.4.6 (2026-11-15, KiA «انتشار»)
https://github.com/kiaashkan/EditNote/releases/tag/v1.4.6 — items 93+94+95. KiA phone-tested the exact build first (SHA-256 ec9322d8…) and approved; the published asset EditNote-v1.4.6.apk's GitHub digest == the tested build. Source pushed in one 13-file batch, head 9a988a8. Zero permissions. ISSUES list empty again.

## Item 96 — Files opened from other apps must not enter Recents (2026-11-16, KiA)
KiA: files that are not really on the phone — e.g. a note opened from Telegram — must NOT go into Recents; tapping them later only hits an access error. Root cause: resolveInitialDocs() added EVERY intent.data document to Recents unconditionally, but "Open with" intents from Telegram & co. carry only a temporary grant (no FLAG_GRANT_PERSISTABLE_URI_PERMISSION, nothing persisted), so the recents entry is dead on arrival. FIX: in the intent.data branch, a content:// document joins Recents ONLY when a persistable read grant is actually held afterwards (checked via contentResolver.persistedUriPermissions); file:// paths (real on-device files) still always join, and SAF-picked/saved files were already persisted before adding. The transient document itself still opens and edits normally for the session (Save offers a copy per item 65); it just leaves no recents entry behind.
Item 96 FIXED locally in v1.4.7 (versionCode 23): the intent.data branch now computes reopenable = (scheme == file) || persistedUriPermissions holds a read grant for the URI (checked AFTER the persistable-take attempt), and calls RecentFiles.add only when reopenable. Verified: build OK; badging 1.4.7/23; release signature; getPersistedUriPermissions present in the shipped dex (2 refs). Test APK sent to KiA 2026-11-16 (SHA-256 493fcf2f…); NOT published — held for his phone test + «انتشار» per his rule.

## Item 97 — Locale-proofing for every phone language (2026-11-16, KiA)
KiA (after item 96 verified): «برای تمام زبان ها میتونی بهینش کنی؟ مثلا زبان فارسی بود گوشی برنامه بهم نریزه، مناسب تموم زبون ها باشه» — extend item 95's doctrine (the app must look/behave identically whatever the phone's language) from layout to FORMATTING and COMPARISON. Audit of the whole codebase: no bare toLowerCase/toUpperCase (Kotlin lowercase()/uppercase() are locale-independent ✓), no String.format/NumberFormat; case-insensitive search uses ignoreCase (Unicode-default, locale-safe ✓). THREE unpinned formatters found and pinned to Locale.US: (1) EditorActivity "Saved HH:mm" status (was Locale.getDefault → Persian digits on fa phones); (2) EditorActivity Insert-date-&-time stamp; (3) MainActivity recents "Opened …" (DateFormat.getDateTimeInstance default locale → fully localized month/digits inside an English UI). FOURTH: MainActivity.naturalNameCompare treated Persian/Arabic digits as digit runs but trimStart('0') only stripped ASCII zero and cross-script runs compared by raw codepoint — digit runs are now normalised by VALUE via Character.digit, so «فصل ۲» < «فصل ۱۰» and «۰۲» == «۲» sort correctly. FIFTH: the editor's card PopupWindow (item 23) is a separate window hierarchy the item-95 decorView force may not reach — its container now forces LAYOUT_DIRECTION_LTR explicitly. JVM-tested: naturalNameCompare extracted verbatim, Persian/Arabic/ASCII assertions pass.
Item 97 FIXED locally in v1.4.8 (versionCode 24): 3 formatter pins + digit-value sort normalisation + PopupWindow LTR force. First build attempt failed on two edit slips (extra paren in the insert-date call; MainActivity lacked the java.util.Locale import) — both fixed, rebuild clean. Verified: badging 1.4.8/24, release signature, zero permissions, naturalNameCompare JVM harness 9/9 PASS (ASCII/Persian/Arabic-Indic/mixed). Test APK sent to KiA 2026-11-16 (SHA-256 77bd4e1a…); contains item 96 too. NOT published — held for his test + «انتشار».
Item 96 status: KiA phone-CONFIRMED v1.4.7 on 2026-11-16 («درست شد») — v1.4.7 itself never published; its fix ships inside v1.4.8 when released.

## Item 98 — Full multi-language app (2026-11-16, KiA — clarifies item 97)
KiA corrected Muse's item-97 reading: he wants the APP ITSELF in Persian, Arabic and up to 6 more main languages, following the PHONE's language automatically, with the layout direction adapting per language (RTL for fa/ar). Languages: English (default) + fa, ar, tr, ru, es, fr, de, zh. Design: (a) every UI string moves to strings.xml + 8 values-<lang> translations; (b) supportsRtl returns to true and the item-95 LTR forces on activities/dialogs/popup are REMOVED so UI chrome mirrors naturally per locale; (c) the item-97 date pins revert to locale-following (a localized UI should show localized dates); item 97's digit-value sort normalisation STAYS (correctness, language-independent); (d) the EDITOR CANVAS keeps item 93 (document lines always LTR-anchored — code-editor convention) and file-name anchoring becomes locale-aware: item 94's LRM/left-anchor applies in LTR locales, names render naturally in RTL locales; (e) EditorStyles theme names and syntax/language names stay as proper names, untranslated. Built as v1.4.9 on top of v1.4.8.
Item 98 DONE locally in v1.4.9 (versionCode 25): 154 string keys in values/strings.xml + full translations in values-fa/ar/tr/ru/es/fr/de/zh (parity-checked: every key in every language); all layouts and Kotlin UI call sites read resources; supportsRtl=true; all item-95 LTR window forces removed; back-arrow vector autoMirrored; item-97 formatter pins reverted to locale; name anchoring locale-conditional via displayFileName helpers; editor canvas keeps item 93. Verified in the compiled APK: badging 1.4.9/25, release signature, zero permissions, supportsRtl=true in the binary manifest, per-locale values present in resources.arsc (settings_title + reread_q_fmt spot-checked fa/ar/tr/ru/es/fr/de/zh). Final sweep: no hardcoded UI literals remain (only comments, the English bug-report email template KiA receives, and proper names: EditorStyles/syntax names). Test APK sent to KiA 2026-11-16 (SHA-256 38f0f646…); contains items 96+97 too. NOT published — held for his test + «انتشار».

## Item 99 — RTL polish + in-app language picker (2026-11-16, KiA, from his Arabic screenshot of v1.4.9)
KiA tested v1.4.9 in Arabic: strings and mirroring work, but (1) «ایکون مناسب نیست جاش بهم ریخته» — the home logo lockup hugs the LEFT inside its wide weighted slot in RTL (ImageView FIT_START ignores layout direction), and the recents card title text also sat at the left (the item-98 TEXT_ALIGNMENT_INHERIT resolution did not land on the start side); (2) «انتخاب زبانو تو تنظیمات برنامه هم بزار دستی بشه انتخاب کرد» — add a manual language picker in Settings. Fixes: logo scaleType set per direction in MainActivity.onCreate (FIT_END in RTL); title alignment in RTL branches (recents getView, editor title) changed from INHERIT to the deterministic TEXT_ALIGNMENT_VIEW_START; language override = AppSettings "app_language" pref ("system" default) applied by LocaleHelper.wrap in a new BaseActivity.attachBaseContext shared by all three activities, with an onResume recreate-check so back-stack activities follow a change; Settings gains a Language row (Appearance card) listing System + the 9 endonyms, picking recreates immediately. Built as v1.4.10.
Item 99 DONE locally in v1.4.10 (versionCode 26): KiA's own fa screenshot of v1.4.9 confirmed the diagnosis — Latin names (1.txt, 4.txt) hugged the LEFT next to the star in RTL while «پوشه.txt» sat correctly at the right; v1.4.10's VIEW_START alignment pins every name to the start side regardless of the name's script, and FIT_END puts the logo at the right in RTL. Language picker verified in the compiled APK (string/language present in all 9 locales). Test APK sent to KiA 2026-11-16 (SHA-256 24884525…); contains items 96+97+98. NOT published — held for his test + «انتشار».
Items 96–99 SHIPPED together in v1.4.10, PUBLISHED 2026-11-16 at KiA's order after Muse's full self-review (complete diff vs v1.4.6 audited line by line, APK↔source sync proven by mtimes, string parity and signature re-verified). Source commit b14adb35; release https://github.com/kiaashkan/EditNote/releases/tag/v1.4.10; live asset SHA-256 24884525… == the exact build KiA phone-tested. v1.4.7, v1.4.8 and v1.4.9 never shipped separately.

## Item 100 — "Dark theme: text is black like the theme, menus invisible" (user report via KiA, 2026-11-17)
A user reported that in the dark theme both the text and the background are black, so menus cannot be seen. KiA's own phone (POCO F5) renders correctly (his screenshots, 2026-11-17 00:32). Muse's audit of v1.4.10: every in-app menu/dialog/dropdown is custom-built and painted from Palette, whose dark/light decision is the SAME AppSettings.isDark() that ThemeHelper uses to pick the framework theme — no code path paints dark text on a dark surface, and no hardcoded black text exists. The one menu the app does NOT paint is the system text-selection floating toolbar (Cut/Copy/Paste/Select all in FastEditorView's ActionMode), whose colours come from the phone's framework/OEM rendering; and the app never opted out of Android/OEM force-dark (MIUI per-app dark mode et al.), which is notorious for darkening surfaces while leaving dark text — a device-specific failure matching the report exactly. Fix (themes.xml only): (1) android:forceDarkAllowed=false in both base themes — the app ships its own complete dark theme, OEM force-dark can only corrupt it; (2) pin android:textColorPrimary/Secondary and android:colorBackgroundFloating to the Palette values in the Light and Dark base styles, so every framework-rendered surface (selection toolbar included) uses the app's colours on any phone. Ships as the v1.4.11 test build; NOT published until KiA tests + says «انتشار». Also possible: the reporter runs an old build (e.g. Myket) — KiA to keep Myket on the latest release.
Item 100 fix built as v1.4.11 (versionCode 27), themes.xml only: forceDarkAllowed=false + textColorPrimary/Secondary + colorBackgroundFloating pinned to Palette values in both base styles; verified in the compiled APK (Dark.Orange style carries all four attrs, forceDarkAllowed=false), badging 1.4.11/27, release signature, zero permissions. Test APK sent to KiA 2026-11-17 (SHA-256 0c0dc3dc…). NOT published — held for his test + «انتشار».
Item 100 SHIPPED in v1.4.11, PUBLISHED 2026-11-17 at KiA's order («ایمیلو عوض کن Info@kiaashkan.kdns.fr و انتشار بده»): before publishing, the app's contact/bug-report email was swapped from kiaashkan6@gmail.com to Info@kiaashkan.kdns.fr in both places (Settings About card text in activity_settings.xml and the mailto: in SettingsActivity.kt) and v1.4.11 was rebuilt with it. Source commit 9dfc02de; release https://github.com/kiaashkan/EditNote/releases/tag/v1.4.11; live asset SHA-256 350ecb98… == the final build. The earlier v1.4.11 test build (0c0dc3dc…) was superseded by this rebuild before publishing.
Item 100 follow-up audit (2026-11-17, KiA asked "only dark? light OK? sure nothing else?"): the force-dark opt-out covers BOTH directions — a light-theme user whose phone force-darkens apps had the mirror-image risk. Re-audited every phone-coloured surface: selection toolbar, dialog EditText cursors, framework widgets in the editor/settings layouts, status/nav icons, floating surfaces — all now resolve to pinned app colours. One unrelated nit found: the Green accent (#006633) in dark mode and the pale Pink/Cream accents in light mode give low contrast on the few framework-tinted controls (dialog text cursor, seek bars) — a design-contrast nit on any phone, only with those accents picked; left for KiA to decide (would be item 101 if he wants it).

## Full-app audit (2026-11-17, KiA: «تو هیچ قسمتی هیچ ایرادی نیست؟ کامل بررسی کن»)
Muse audited all of v1.4.11 (7,738 lines of Kotlin + manifest + resources + compiled APK). VERIFIED CLEAN: TextCodec round-trips (BOM preserved for UTF-8/16/32, invalid code points → U+FFFD, truncated tails safe); TextFileIo fails loudly on read/write errors (no blank-overwrite, no fake "Saved"); RecentFiles store escapes separators and parses corrupt entries safely; every editor offset/selection is coerced into range; go-to-line/find bounded; highlighting capped at 200k chars with line-aligned chunks; large files (>200k chars) degrade to no-wrap/no-highlight; both executors shut down in onDestroy; all streams use use{}; no swallowed exceptions; user number input via toIntOrNull; 156 strings × 9 locales at parity (only app_name untranslated, by design); zero permissions; Settings not exported; manual build runs no R8/minify, so no stripping risk; draft files are deleted on close/save-as.
FINDING F1 (KiA's decision, NOT changed): android:allowBackup="true" — Android Auto Backup can copy the app's private data (drafts = unsaved note contents, recents, settings) to the user's Google Drive, which sits oddly with EditNote's fully-offline identity. Muse's recommendation: set it false; trade-off is losing Google-backup restore of drafts/settings after a phone reset. 
FINDING F2 (nit, already reported to KiA): extreme accents (dark Green in dark mode, pale Pink/Cream in light mode) give low contrast on the few framework-tinted controls (dialog text cursor, seek bars).

## Item 101 — Android Auto Backup off (audit finding F1, KiA approved 2026-11-17)
KiA: «بکاپ اندروید رو ببند». android:allowBackup="false" in the manifest — EditNote's private data (drafts, recents, settings) no longer rides along in the phone's Google Drive backup / device transfer, matching the app's fully-offline identity. With no dataExtractionRules/fullBackupContent attributes present, the flag governs both cloud backup and device-to-device transfer. Trade-off accepted by KiA: after a phone reset, drafts/settings no longer restore from Google backup. Ships as the v1.4.12 test build; NOT published until his test + «انتشار».
Item 101 built into the held v1.4.12 (versionCode 28; allowBackup=false verified in the compiled APK manifest; SHA-256 pending this line's build — see chat 2026-11-17). KiA instructed: do NOT send the file per-fix — he will report issues as they come, Muse accumulates them, and ONE bundled version goes out when he says. v1.4.12 is therefore a held accumulator build, not a release candidate yet; further fixes land on top of it.
Item 101 held-build SHA-256: 78751f00ab4beb323bbafac4721e410f094bcb32a7ad4fc74df38b8f0d576e32 (EditNote-1.4.12.apk, local only, not sent).
VERSIONING CORRECTION (KiA, 2026-11-17, angry): Muse broke KiA's ladder by shipping 1.4.11 and building "1.4.12" — the rule is patch 1→10 per minor, then minor+1 with patch back at 1 (after 1.4.10 comes 1.5.1; after 1.5.10 comes 1.6.1; NEVER an x.y.11). The published v1.4.11 stands (cannot unpublish), but the held accumulator build is renumbered 1.4.12 → 1.5.1 (versionCode stays 28). Rebuilt and verified (badging 1.5.1/28, allowBackup=false); the misnamed 1.4.12 APK was deleted.

## Item 102 — Text selection: no usable handles + menu pinned to the top (KiA, 2026-11-19)
KiA's screenshot/report: selecting a word (MerkooBoardDO) shows the highlight but no marks at its sides to grow/shrink the selection, and the Cut/Copy menu opens as a bar at the very top of the screen — he wants it above the selected text, like standard Android, NOT at the top. Audit of FastEditorView found: (1) handles were 9dp plain circles tucked against the line (start one ABOVE its line, end one below), drawn ONLY inside the focused cursor-line block — so the start handle never appeared on multi-line selections and both vanished when the view lost focus, while the highlight stayed; (2) handleAt's touch centre (mid-line) didn't match the drawn positions; (3) startTextActionMode used the plain startActionMode() = TYPE_PRIMARY top bar. Fix: native-style handles (stem + 10dp grip circle hanging below each edge's line), recorded per line during the draw pass and painted after the loop over all text, for every line holding an edge, focus-independent; handleAt uses the same grip centre with a 30dp radius; the selection menu becomes a FLOATING ActionMode (Callback2 + TYPE_FLOATING + onGetContentRect anchored to the selection's own rect, invalidateContentRect on selection changes and handle drags). Built into the held v1.5.1 bundle; NOT sent (KiA's batching rule).
Item 102 DONE in the held v1.5.1 bundle (rebuilt 2026-11-19; new held-build SHA-256 1a9eb72a…, superseding 79cf12b6…; badging 1.5.1/28, release signature, zero permissions, allowBackup=false all re-verified). Handles: recorded per line in the draw pass, painted after the loop over all text, native-style stem+grip below each edge's line, focus-independent; handleAt listens at the grip centre (30dp radius). Menu: floating ActionMode anchored to selectionContentRect(), following selection changes and handle drags via invalidateContentRect(). NOT sent — accumulates per KiA's batching rule.

## Item 103 — Find bar blends into the header (KiA, 2026-11-19)
KiA's screenshot: while searching, the find bar at the top is the same colour as the bar above it — he asked for an orange border around the bar or a colour change so it stands out. Cause: the findBar LinearLayout has no background anywhere (XML or code), so it sits on the window background like the header. Fix (KiA's way, both): the bar gets Palette.card as its background and a 2dp accent-coloured rule underneath it (a findBarDivider view whose visibility follows the bar) — orange with the default accent, harmonious with any other. Built into the held v1.5.1 bundle; NOT sent (batching rule).
Item 103 DONE in the held v1.5.1 bundle (rebuilt 2026-11-19; new held-build SHA-256 appended below by the build log — badging 1.5.1/28, zero permissions, allowBackup=false re-verified). NOT sent — accumulates per KiA's batching rule.

## Item 104 — Magnifier loupe while selecting (KiA, 2026-11-19)
KiA: while selecting, add a magnifier so the user can see exactly where the selection reaches — "like all the professional sites/apps". Design: while a selection handle is being dragged (the moment the finger covers the edge), a rounded loupe (132×68dp) floats above the dragged line (below it when the line is at the very top) showing the surrounding text at 2× — rendered by re-drawing the nearby lines through a scale transform, so syntax colours, the gutter/line numbers and the LIVE selection are exactly what's on screen, with an accent frame and a centre marker at the precise edge. Grabbing a handle also dismisses the floating menu for the drag's duration (it returns on release, standard behaviour). Built into the held v1.5.1 bundle; NOT sent (batching rule).
Item 104 DONE in the held v1.5.1 bundle (rebuilt 2026-11-19; new held-build SHA-256 a3e8b1fa…; badging 1.5.1/28, zero permissions re-verified). NOT sent — accumulates per KiA's batching rule.

## Item 105 — Line spacing setting does nothing (KiA, 2026-11-19)
KiA: the line-spacing option in Settings doesn't work. Audit: the whole chain is intact — SeekBar (0..8sp) saves AppSettings.lineSpacingSp, applyEditorSettings() runs on every resume and calls editor.setLineSpacing(), which resets all layout state, and the layout builder did call setLineSpacing(add, mult). The break is at the very end: StaticLayout applies the spacing extra BETWEEN the rows of one layout — this engine builds one layout per document line, and with word wrap off (the default, and how code files are edited) every layout has exactly one row, so there is no "between" and the extra never lands in layout.height, which is what the draw loop stacks and lineHeights[] stores. Fix: the engine owns the spacing itself — the builder no longer asks StaticLayout for spacing (0f, 1f), and every line's BLOCK height becomes layout.height + spacingAddPx, applied at the three places heights are consumed (layoutForLine's lineHeights/measuredSum bookkeeping, heightOf(), and the draw loop's y advance). Deterministic on every Android version; with wrap on, rows inside a line stay tight and the extra lands after the line, like paragraph spacing. Built into the held v1.5.1 bundle; NOT sent (batching rule).
Item 105 DONE in the held v1.5.1 bundle (rebuilt 2026-11-19; badging 1.5.1/28, zero permissions re-verified). Note: the shipped default stays 2sp, so lines will now render with the designed extra air — KiA can slide to 0 for the tight look he is used to. NOT sent — accumulates per KiA's batching rule.

## Items 106+107 — Auto-capitalize dead + word suggestions weak (KiA, 2026-11-19)
KiA: with auto-capitalize ON, sentence starts stay lowercase; with word suggestions ON, the keyboard "doesn't recognize most words". Both are one root area — the custom InputConnection never completed the standard IME contract: (1) getCursorCapsMode was BaseInputConnection's dummy (always 0), so the keyboard never capitalizes — the CAP_SENTENCES flag only declares support, this call is where the keyboard asks "capitalize HERE?"; (2) getExtractedText was the dummy (null), leaving the keyboard's text model empty, so suggestions degrade to context-free guessing; (3) selection/composing changes were never reported via InputMethodManager.updateSelection, so the keyboard's cursor model went stale; (4) EditorInfo.initialSelStart/End unset; (5) toggling the settings never restarted the live keyboard session, so new flags didn't reach an open keyboard; (6) TYPE_TEXT_FLAG_AUTO_CORRECT was never set with suggestions on. Fix: getCursorCapsMode answered from the real text before the cursor via TextUtils.getCapsMode; windowed getExtractedText (±60k chars around the cursor, whole text under 120k); notifyImeSelection() from setSelection + composing/commit paths; initialSelStart/End set; AUTO_CORRECT tied to the suggestions toggle; applyEditorSettings restarts the input when either flag changes. Built into the held v1.5.1 bundle; NOT sent (batching rule). Keyboard behaviour itself is only verifiable on KiA's phone when the bundle ships.
Items 106+107 DONE in the held v1.5.1 bundle (rebuilt 2026-11-19; badging 1.5.1/28, zero permissions re-verified). NOT sent — accumulates per KiA's batching rule.

## Item 106 round 2 + Item 108 — caps still dead on KiA's keyboard; loupe is see-through (KiA's test of v1.5.1, 2026-11-19)
(1) Auto-capitalize STILL does nothing on KiA's phone even with the full IME contract (getCursorCapsMode/getExtractedText/updateSelection) — keyboards vary too much to rely on. Round-2 fix: the EDITOR capitalizes sentence starts itself in its own insertion paths (typeText — which also covers IME commits and hardware keys — plus setComposingText and the composing-commit branch). Sentence start = top of text, after a newline, or after . ! ? ؟ … with spaces/quotes in between; only a lowercase first letter is touched, so a keyboard that does capitalize is never fought. (2) Item 108: the magnifier loupe looked like glass with the text behind showing through — root cause: with the "Default" visual style, editorBackground is TRANSPARENT by design (the window paints the background), so the loupe's fill painted nothing. Fix: a dedicated loupeBackground (Palette.surface for Default, the style's background otherwise), forced opaque, set in applyEditorStyle. Both built into v1.5.1 (same version — still unpublished); held for KiA's send word per the batching rule.
Items 106r2+108 DONE in v1.5.1 (rebuilt 2026-11-19; new SHA-256 efbdad35…; badging 1.5.1/28, zero permissions re-verified). Held for KiA's send word.

## Item 109 — Caret hides behind the keyboard (KiA, 2026-11-19)
KiA's screenshot/report: at the bottom of the phone he taps to type, the keyboard opens, and the typing spot stays UNDER the keyboard — he asked for the selected part to scroll itself into view. Audit: windowSoftInputMode is already adjustResize and replaceRange already calls ensureCursorVisible() after edits, but onSizeChanged only handled WIDTH changes (rotation) — a height shrink (keyboard opening) never scrolled the caret into the smaller viewport. Fix: onSizeChanged now calls ensureCursorVisible() when the height decreases; scrollToOffset lands the caret row at ~2/3 of the viewport, comfortably above the keyboard. Built into v1.5.1 (still unpublished — the release push is waiting on KiA's re-approval after the approval card expired).
Item 109 DONE in v1.5.1 (rebuilt 2026-11-19; badging 1.5.1/28, zero permissions re-verified). The source push for the release must now also include this change (FastEditorView.kt again — same path list).

## Item 110 — Note reminders + first-run notification ask (KiA, 2026-11-19)
KiA asked for notifications: "in a note they've written their shopping, put an option so that file notifies at such-and-such a time", then specified the notification-permission option belongs on the app's FIRST install/run ("برای نصب اولیه برنامه گزینه دسترسی ... نوتیف"). Muse flagged the cost first — EditNote's zero-permission identity ends; KiA approved knowingly («بسازش»). Design (framework only): one one-shot reminder per saved file (drafts must save first, same rule as bookmarks), keyed by file URI like RecentFiles/bookmarks. New data/Reminders.kt (one pref per reminder, snapshot of title + first line, AlarmManager exact-when-allowed else doze-safe inexact), ReminderReceiver (posts the notification; tap opens the note via EditorActivity.externalIntent; one-shot removal), BootReceiver (re-arms after reboot, drops elapsed). UI: File menu → "Reminder" card with DatePicker/TimePicker (existing reminder shown, changeable, removable); first launch shows a one-time card offering the notification permission (AppSettings.notifAskDone); recents cards get a small accent bell (ic_bell) when a reminder is active. Manifest gains exactly 4 permissions: POST_NOTIFICATIONS, RECEIVE_BOOT_COMPLETED, SCHEDULE_EXACT_ALARM (≤32), USE_EXACT_ALARM — still no INTERNET, still fully offline. 13 new strings × all 9 locales. Ships as v1.5.2 (code 29), held unpublished with everything else.

## Item 111 — Reminder dialog too tall (KiA's phone test, 2026-11-19)
KiA's screenshot: the reminder card overflowed the screen — DatePicker rendered as a full calendar and TimePicker as a clock dial, pushing the Set/Cancel buttons off-screen («سایزش مناسب نیس»). Cause: on modern Android the picker mode is XML-only; calendarViewShown=false set in code is ignored. Fix: pickers now live in res/layout/dialog_reminder.xml with datePickerMode/timePickerMode="spinner" (compact number spinners) and are inflated into the card. Still v1.5.2 (unpublished).
Item 111 addendum (KiA asked "suitable for all phones?"): the picker body is now wrapped in a ScrollView inside the card, so on short screens (small phones, landscape, split-screen) the card shrinks and scrolls and the buttons always stay reachable.

## Item 111 REWORK + Item 112 — digital time fields; notification gate (KiA, 2026-11-19)
KiA rejected both the spinner pickers and the scrollable card: "no need for scroll — put a DIGITAL clock, design it so it fits". The reminder card now uses compact typed-digit fields in the house input style (day/month/year row, big hour:minute row), Persian/Arabic digits normalised before parsing, strict (non-lenient) Calendar validation with an invalid-entry toast. dialog_reminder.xml deleted. Item 112 (KiA's scenario): first run asks for notifications, the user denies; later, setting a reminder with notifications still off must NOT silently store a reminder that can never fire — Set now stops, explains ("notifications are off, so a reminder can't be set yet"), and re-requests the permission on the spot; the reminder completes only on grant (system-dialog callback, or onResume after returning from the app's notification Settings — the permanently-denied route, detected via AppSettings.notifRequested + rationale). Denial leaves the reminder unset with a plain toast. 5 more strings × 9 locales (18 reminder strings total).

## Item 113 — Reminder set but never notifies; must ring (KiA's phone test, 2026-11-19)
KiA: the reminder stores fine (the dialog showed "Current reminder: Nov 19, 2026 21:03") but no notification arrives at the set time; he also requires the notification to have SOUND. Diagnosis: on his MIUI phone the exact-alarm path is unreliable — Xiaomi gates exact alarms behind its own special access, so canScheduleExactAlarms() can be false despite USE_EXACT_ALARM, and the inexact fallback is deferred by the battery saver. Fix: reminders now schedule through AlarmManager.setAlarmClock (the Clock app's own mechanism — no exact-alarm permission involved, exempt from Doze/battery savers, respected by MIUI; the AlarmClockInfo show intent opens the note). The notification channel now sets the default notification sound explicitly (an existing soundless channel is deleted and recreated), and ReminderReceiver posts a minimal fallback notification if the rich build throws. Still v1.5.2.

## Item 114 — The app's clock is the phone's clock (KiA, 2026-11-19)
KiA: the time shown in the app must be taken from the phone itself ("what time it is now"). Reminders already ran entirely on the device clock (Calendar.getInstance / System.currentTimeMillis / RTC_WAKEUP — no server time, no fixed timezone); the visible change: the reminder dialog no longer opens at now+1 hour — it opens on the current phone time (current minute +1, so an untouched dialog can still be Set without tripping the past-check).

## v1.5.2 PUBLISHED (2026-11-19)
KiA ordered «انتشار» 2026-11-19 21:15. Source pushed in one batch (25 files, 12 PNGs excluded per standing practice), new head 60e692fe. Release created on GitHub the same evening after KiA re-entered the correct kiaashkan login through the Secure Vault (the previously saved password had been rejected; the vault's only GitHub login had been the freeiran112 one) and supplied the 2FA code. Release: https://github.com/kiaashkan/EditNote/releases/tag/v1.5.2 — title "EditNote v1.5.2", Latest badge, tag v1.5.2 on main @ 60e692f, asset EditNote-v1.5.2.apk whose page-listed SHA-256 (93a2bc587569…) matches the exact build KiA phone-tested. This release also carries all of v1.5.1 (items 101–109), which was never released separately. Snapshot record updated to 60e692fe / 81 paths.

## Item 115 — Hang (ANR) with word wrap off on a long text (KiA, 2026-12-05)
KiA's report + screenshot: with the word-wrap tick OFF, the app totally hangs ("EditNote isn't responding") on a long text — file chatgpt1_122553.txt, a ChatGPT export whose one line is ~122K chars. Root cause (audit of FastEditorView): with wrap off, every document line gets ONE StaticLayout at width 1,000,000 (item 87's fix for Persian shaping) — for a ~100K-char single line, shaping + breaking + drawing that paragraph on the UI thread takes seconds, and EVERY keystroke rebuilds it (the edit invalidates the line's cache entry), every scroll-back/prefetch rebuilds it too. The large-file guard (items 46/64/68) already forces wrap off for such lines, so the giant line is exactly the case the engine must survive.
Fix — WINDOWED LAYOUTS (new file LineWindow.kt, pure Kotlin, JVM-tested): a line longer than 4,000 chars (same boundary as MAX_LINE_CHARS) is laid out as a sliding window of 2,048 chars around the anchor the caller needs (visible left edge + viewport width in the draw loop; cursor/tap/selection edge elsewhere), with a 512-char margin so ordinary scrolling/typing never rebuilds. All offset/x conversions go through the window's origin (layoutWinStart/layoutWinPixelX); short lines and wrapped text keep the exact old behaviour (one layout per document line). Known trade-offs: a mid-word window edge in cursive script can lose its joining form at the far window edge (off-screen in practice); the caret/handles only draw when their offset is inside the laid-out window (off-screen otherwise anyway); with wrap forced ON via the menu on a giant line, the full wrapped StaticLayout is still built — same as every stock editor, out of scope here.
Ships as v1.5.3 (code 30). Built + held per KiA's batching rule — NOT sent until he says.

## Item 115 round 2 — Scrolling feels slow/heavy, no glide (KiA's test of v1.5.3, 2026-12-05)
KiA: «اسکرولش کنده مثل اسکرول اینور نیست». Root cause: the file is ONE ~122K-char line, so maxScrollY == 0 — and onFling only flung when maxY > 0. Every swipe stopped dead the moment the finger lifted: no momentum at all, so scrolling felt heavy next to any normal app. (The grab-release fling never had the gate.) Fix: the gate is now "either axis can move" (maxY > 0 || maxScrollX() > 0); scroller.fling already took maxX = maxScrollX(), so an X-only fling just works. Rebuilt as v1.5.3 (same version, new SHA 484f0229…), re-sent for testing.

## Publish v1.5.3 — PAUSED (KiA, 2026-12-05 ~15:02)
KiA said «انتشار» 14:57. Source pushed to main in one batch (6 files, new head 852f64ad; snapshot record updated). Release creation started in the cloud browser but the saved GitHub login is the freeiran112/Tooomiiiiiiii40 one, not kiaashkan — the credential service keeps filling it and the secure-entry card was presented to KiA. KiA said «ولش نگه دار با لپتاپم اومدم میگم بهت انجام بدی» — browser task closed, release NOT yet created. Resume when KiA is on his laptop (his Windows Chrome is still signed in as kiaashkan from 2026-11-19): create tag v1.5.3 on main, title "EditNote v1.5.3", asset EditNote-v1.5.3.apk (local EditNote-1.5.3.apk, SHA-256 484f0229…), then verify live asset SHA == 484f0229… and report with the link.

## Item 116 — JSON-shaped data gets coloured (KiA, 2026-12-05 ~17:09)
KiA (screenshot of chatgpt1_122553.txt): «همه چیو رنگی میکنه. این اصلا سیشن کوکیه واس چی رنگی شده؟ کد نیست که». The file is a ChatGPT session dump — {"WARNING_BANNER":"...","accessToken":"eyJ..."} — and the highlighter coloured keys orange, strings green. Cause: content sniffing (detect(), item 54) scored JSON by hits of `":` whenever a sample starts with `{`/`[`, and the dump has dozens of them, so it "won" over plain text. Fix: JSON is no longer sniffed at all — JSON-shaped text is usually data (session dumps, configs, API responses), not code. JSON still highlights through the .json extension and through the manual syntax picker; only the content guess skips it. Item 54 is preserved: pasted JS/Python/SQL/CSS/HTML in a .txt still gets coloured by their own markers. Version bumped to 1.5.4 (code 31); build HELD per the batching rule — NOT sent until KiA says so. (v1.5.3 release creation is separately paused pending KiA on his laptop; its APK 484f0229… and pushed source 852f64ad are unaffected.)

## Publish v1.5.3 — DONE (2026-12-06 ~21:58 Tehran)
KiA said «گیتهابم بروز کن» → «ریلیز v1.5.3 رو بساز» (2026-12-06 21:53). Release created on KiA's laptop Chrome (still signed in as kiaashkan): https://github.com/kiaashkan/EditNote/releases/tag/v1.5.3 — tag v1.5.3 on main @ 852f64a, title "EditNote v1.5.3", Latest (not draft/prerelease), asset EditNote-v1.5.3.apk. Live asset digest verified via the GitHub API: sha256:484f0229… == the exact build KiA phone-tested (957,711 bytes). Browser window closed after completion (standing rule).

## Item 117 — Word wrap: the app setting decides (KiA, 2026-12-06 ~23:41)
KiA (screenshot of chatgpt1_122553.txt + the "Large file: word wrap off for smooth scrolling" toast): «پایین پیغام میده. هر سری دستی باید word warp خاموش روشن کنم. دیفالت هرچی رو برنامه هست همون استفاده بشه دیگه» — the large-file guard (items 46/64/68) forced wrap off past ~200K chars / one line > 4,000 chars at load and on every resume, undoing his ON setting + toast every open, so he re-toggled manually each time. Fix: the guard is gone — editor.wordWrap = settings.wordWrap at load and on resume; whatever the setting says on that device is what the file opens with (his example: saved wrapped here, opened on another phone with wrap off → that phone's setting). Cleanup: toast, largeWrapToastShown, doc.maxLine, longestLine(), LARGE_FILE_CHARS/MAX_LINE_CHARS, and the large_file_status string (all 9 locales) removed; readDocSync is a Pair now. Folded into the held v1.5.4 (with item 116); rebuilt, still HELD per the batching rule.
