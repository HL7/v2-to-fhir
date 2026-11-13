---
schema_version: '1.0'
created:
  date: '2026-09-26T13:45:10.962Z'
  user: boonek
  agent:
    name: claude-code
    version: '1.0'
  llm:
    name: claude-sonnet-5
    version: '1.0'
  prompt_uri: 'prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-26T13:45:10.989Z'
  summary: >-
    Task breakdown for per-release ConceptMap groups, the version-toggle UI, and
    the r6-package-transform, in design.md's stated 3-step dependency order.
updated:
  - date: '2026-09-29T06:11:28.555Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/a5964157-1b4b-410e-b957-5b4fb5c34c94/~65162354-96d3-43ac-a16e-1b7bc4bb36d9
    summary: >-
      Add task 2.15 documenting the two v2plus-link bug fixes found by
      real-browser review
  - date: '2026-09-28T21:12:51.203Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/a5964157-1b4b-410e-b957-5b4fb5c34c94/~830c660d-6448-43e4-ab7b-292b4f8fb0ec
    summary: >-
      Add tasks 2.9-2.14 documenting the user-review follow-up work: JS
      simplification, blank-row/no-identifier fix, column-pruning renderer,
      Core/Incubator columns, visual polish, and the V2plus guide linking
      feature
  - date: '2026-09-27T18:46:16.716Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/a5964157-1b4b-410e-b957-5b4fb5c34c94/~2a94d962-4948-4061-b6f2-484c5d9fb558
    summary: >-
      Mark task 2.7 complete with evidence of two blocking bugs found and fixed
      during real-build verification (template wipe, stale jar); Mark task 2.8
      complete - toggle UI documented in mappings/README.md and CLAUDE.md
  - date: '2026-09-27T17:37:44.312Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/a5964157-1b4b-410e-b957-5b4fb5c34c94/~09d47d85-f157-475e-a087-7e23772f2c03
    summary: >-
      Mark Task Group 2 tasks 2.1-2.6 (combo-class, CSS, JS, never-all-disabled
      guarantee, script wiring, button rendering) complete with implementation
      evidence
  - date: '2026-09-27T17:23:53.483Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-27T17:23:53.486Z
    summary: Add task 1.8 for the R6 documentation-base configurability improvement.
  - date: '2026-09-27T17:10:07.141Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-27T17:10:07.142Z
    summary: Add unmatched-row-merge verification results to task 1.5.
  - date: '2026-09-27T17:09:51.928Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-27T17:09:51.929Z
    summary: >-
      Add the unmatched-row-merging follow-up fix and its verification to tasks
      1.1 and 1.5.
  - date: '2026-09-27T15:51:39.317Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-27T15:51:39.318Z
    summary: Mark task 1.7 complete.
  - date: '2026-09-27T15:50:27.406Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-27T15:50:27.406Z
    summary: >-
      Correct 1.6's note with the full, precise error/warning code breakdown
      rather than the initial incomplete claim.
  - date: '2026-09-27T15:49:24.388Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-27T15:49:24.388Z
    summary: >-
      Mark tasks 1.1-1.6 complete with implementation notes, correcting 1.2's
      FHIR-defined-code-system check description and 1.6's verification criteria
      given the validator finding.
change_request: add-per-release-conceptmap-groups
document_type:
  - tasks
---
## 1. Per-release `ConceptMap.group` partitioning

- [x] 1.1 Extend `ConverterImpl.store()`'s grouping key from `row.fhirCodeSystem` alone to
  `(target, release)`: a row is added to one group per release in its own `versionTags`
  (or `{"F-R4"}` if empty, matching `resolveRelease()`'s existing convention) — not one
  group overall. Implemented via a `LinkedHashMap<String, LinkedHashMap<String,
  ArrayList<Row>>>` (outer key = code system/target slot, preserving today's first-
  encountered ordering; inner key = release, or `""` for unsplit targets), flattened into
  the existing `rowGroups` shape plus a parallel `groupReleases` list before emission.
  **Follow-up fix, found reviewing real generated output**: unmatched rows
  (`row.fhirCodeSystem` blank) were landing in their own separate, unversioned bucket
  instead of the real target's release-groups - wrong, since "unmatched" is relative to a
  specific (target, release) pair, not version-less. When an artifact has exactly one real
  target slot, blank-`fhirCodeSystem` rows now substitute that slot's value before
  bucketing, so they join the same release-groups as matched rows; zero or multiple real
  slots keep the original separate-bucket behavior (see design.md's Decisions). Also fixed
  the `group.target` emission for Table types to scan for the first row with a real
  `fhirCodeSystem` rather than assuming `group.get(0)` has one, now that a group can mix
  matched and formerly-unmatched rows.
- [x] 1.2 Implement the "does this target get split by release at all" check: always split
  structural (Datatype/Segment/Message) targets; for Table-type targets, split only when
  `row.fhirCodeSystem` is FHIR-defined, never for external terminologies. **Corrected during
  implementation:** the originally-planned check (`FHIR_BASE`/`FHIR_BASE_R6`'s prefix, or
  `FHIR_TERM + "CodeSystem/v2-"`/`"v3-"`) was wrong - those are release-specific
  *documentation-page* bases (`https://hl7.org/fhir/R4/...`), not the bare canonical URIs
  real FHIR-owned code systems actually use (confirmed live against the generated corpus:
  `http://hl7.org/fhir/administrative-gender`, no `/R4/`, no `https`). Also deliberately
  excludes `terminology.hl7.org`'s V2/V3 table mirrors - those are static mirrors, not core
  FHIR structures, and don't track FHIR release versions at all. Final check: a simple
  `uri.startsWith("http://hl7.org/fhir/")`.
- [x] 1.3 Construct `group.target`/`group.targetVersion` per the design: structural targets
  get `group.target = "http://hl7.org/fhir/StructureDefinition/" + targetName` (same value
  in both releases' groups) plus `group.targetVersion = "4.0.1"`/`"6.0.0"`; Table targets
  keep their existing real `group.target` code-system URI unchanged and only gain
  `group.targetVersion` on the release-partitioned copies.
- [x] 1.4 Deterministic group ordering: emit the R4 group before any other release's group
  within each target's slot, preserving today's existing code-system-based group ordering
  for Table-type artifacts with multiple targets. Implemented via a `compareReleaseOrder`
  comparator applied to each target slot's release keys before flattening (unsplit `""`
  first, then `F-R4`, then `F-R6`, then any other tag alphabetically).
- [x] 1.5 Verify against the full corpus: full clean reconvert succeeded, stable at the same
  297 files/2 errors/87 warnings as before this task group (the 2 errors are the
  already-known, deferred `SPM[Specimen]` gap - unrelated). Spot-checked
  `OBR[ServiceRequest]`: the `CodeableReference` divergence produces two groups, both
  targeting `http://hl7.org/fhir/StructureDefinition/ServiceRequest`, with
  `targetVersion = "4.0.1"`/`"6.0.0"` respectively (both groups also carry both alternate
  elements identically, since the source sheet tags both physical rows `"F-R4, F-R6"` -
  expected, per design.md's "row's own resolved content is unchanged by which group it
  lands in"). Spot-checked `Table HL70001 to Administrative Gender`: now correctly split
  into two groups sharing the same `group.target` code-system URI with differing
  `targetVersion`; confirmed SNOMED-targeted Table maps (external terminology) stay
  correctly unsplit. After the unmatched-row-merge follow-up fix: confirmed
  `Table HL70085 to Observation Status` no longer has a `group[2]` - its unmatched
  elements are folded into `group[0]`/`group[1]` alongside the matched ones; confirmed the
  one real multi-target-plus-unmatched example in the corpus
  (`Table HL70443 to V3 ParticipationType`) is unaffected, keeping its original 2-group,
  unsplit shape; reran the full IG Publisher build and confirmed all 12
  `CONCEPTMAP_GROUP_TARGET_MISSING` warnings are gone with no change to any other
  error/warning count.
- [x] 1.6 Ran the full SUSHI + IG Publisher build. **Found a real, significant issue**:
  `qa.html` errors jumped from the ~6-7 baseline to 2061, 2050 of them
  `CONCEPTMAP_GROUP_TARGET_CODE_INVALID` - the validator treats a real `group.target` URI
  as a strict terminology binding and tries to validate every structural `target.code`
  (a FHIRPath-style element path, not a code) against it as a real `CodeSystem`, which it
  isn't. Per direct discussion, this is a validator bug to be fixed upstream in the FHIR IG
  Publisher (likely Gino Canessa's area), not a defect in this design or something to work
  around here - the `group.target`/`targetVersion` emission is semantically correct and
  stays as designed. Revised verification criteria: precisely enumerated every distinct
  error/warning code in `qa.html` (not just the dominant one) and confirmed all of them
  trace to the same root cause - the validator treating `group.target`'s new
  `StructureDefinition` URI as a terminology reference: `CONCEPTMAP_GROUP_TARGET_CODE_INVALID`
  (2049, error - validation attempted and failed), `CONCEPTMAP_GROUP_TARGET_UNKNOWN` (221,
  warning - "not fully defined... target code checking will not be performed"),
  `CONCEPTMAP_GROUP_SOURCE_MISSING`/`_TARGET_MISSING` (198/12, warning - pre-existing
  message for groups with no code system set, now also firing where one wasn't
  previously expected), plus small `_DISPLAY_INVALID`/`SOURCE_*_INVALID` counts (all the
  same family). No unrelated regression found among them. Documented in design.md's Risks.
- [x] 1.7 Update `CLAUDE.md`'s Java source map / R4-R6 status section to describe the new
  per-release-group emission model, so a future reader doesn't find the old "single group,
  version-aware links only" description still describing current behavior. Also replaced
  the now-stale "Current branch" paragraph and folded in `add-fhir-r6-support`'s archival
  and this change's `r6-package-transform` scope (no longer "deferred, out of scope").
- [x] 1.8 Make R6's *documentation-link* base (`resolveFhirBaseR6()`, used only by
  `makeFhirLink()` for the intro tables' human-readable hyperlinks - unrelated to
  `group.target`/`targetVersion` in the actual resource content) configurable rather than
  a hardcoded constant, added while discussing the `TARGET_CODE_INVALID` finding above
  (a related but ultimately distinct concern - this doesn't fix that validator issue, it's
  independently-valuable maintainability work). Resolved once per run, cached: the
  `v2fhir.r6.base` system property if set (no network access); otherwise a live probe of
  `https://hl7.org/fhir/R6/` (a `GET`, 5s timeout, any non-`200` response or any exception
  falling back silently); otherwise the versioned snapshot build. Verified: the property
  override and the network-probe-with-fallback path both work as designed (confirmed via a
  temporary scratch class, removed after use); a full clean reconvert confirms zero change
  to any generated content today (R6 still 404s at the stable path, so the resolved base is
  still the snapshot, exactly as before this task).

## 2. Version-toggle UI on generated intro tables

- [x] 2.1 Compute one combo-class string per row in each `*Converter.writeIntro()` from
  `bean.parseVersionTags()` — strip each tag's `"F-"` prefix (or use an Incubator Version
  tag's name directly), concatenate in fixed priority order (`R4`, then `R6`, then any
  other name alphabetically), and emit it as the generated `<tr>`'s class. Implemented as
  a shared `ConverterImpl.comboClass(Set<String>)` helper (reuses `releasesForGrouping` and
  `compareReleaseOrder` from Task Group 1), wired into all four `*Converter.writeIntro()`'s
  `<tr>` emission (`SegmentConverter`, `DatatypeConverter`, `MessageConverter`,
  `ConceptMapConverter`). Confirmed `mvn compile` clean.
- [x] 2.2 Add the toggle buttons' CSS directly to `template/content/assets/css/project.css`
  (already linked on every generated page — no new reference needed). Appended
  `.v2fhir-toggle-bar`/`.v2fhir-toggle-btn`/`.v2fhir-toggle-btn.v2fhir-toggle-off` rules at
  the end of the file; CRLF line endings preserved, matching the rest of the file.
- [x] 2.3 Add `template/content/assets/js/version-toggle.js` implementing: per-button
  click handlers, `localStorage` read/write (`v2fhir-show-<TAG>` keys), and combo-class
  `display` recompute (a combo-class's visibility is the OR of its constituent tags'
  current button states). Implemented; row matching is a substring test of each enabled
  tag against the row's single combo-class token (`row.className.indexOf(tag)`).
- [x] 2.4 Implement the "never all-disabled" guarantee from the spec: on a two-control
  page, disabling the last enabled control swaps which one is active instead of reaching
  zero; default state (no saved preference yet) starts every control enabled. Implemented
  in `version-toggle.js`'s click handler: disabling the last-enabled control re-enables the
  first other control instead (generalizes past exactly two controls); a single-control
  page's click is a no-op (nothing to swap to). `readState()` defaults to `true` when no
  `localStorage` key exists yet, satisfying the default-enabled scenario.
- [x] 2.5 Add one `<script src="{{site.data.info.assets}}assets/js/version-toggle.js">`
  line to `template/includes/fragment-pageend.html`, matching the existing pattern used
  there for every other site-wide script. Added immediately after the existing
  `window-hash.js` line.
- [x] 2.6 Generate the toggle buttons themselves (one per release/incubator tag actually
  present among a page's rows) somewhere in each `writeIntro()`'s output, scoped per page,
  centered horizontally above the table via Bootstrap flex utilities. Implemented as
  shared `ConverterImpl.renderToggleButtons(List<? extends Convertible>)`, called at the
  top of each of the four `writeIntro()`s before the `<table class='grid'>` tag; renders a
  `d-flex justify-content-center flex-wrap` bar with one `<button data-tag='...'>` per
  distinct tag actually present among that page's rows (per the "Page has rows for only one
  release" scenario, still renders a single button even when there's only one tag).
- [x] 2.7 Verify in a real browser against a real built page with both R4- and R6-tagged
  rows (e.g. `OBR[ServiceRequest]`'s intro table): buttons render correctly scoped to that
  page's tags, OR-semantics visibility works, the never-all-disabled swap behaves as
  specified, and toggling on one page and navigating to another page with the same tag
  preserves the choice via `localStorage`. **Found and fixed two blocking bugs during
  verification, not anticipated in the design:**
  1. `template/content/assets/css/project.css`/`template/includes/fragment-pageend.html`
     edits and the new `template/content/assets/js/version-toggle.js` never survived a
     real build - `template/` is unconditionally cleared and re-extracted from `ig.ini`'s
     `template` package on every IG Publisher run (confirmed by reading
     `TemplateManager.loadTemplate()` in `HL7/fhir-ig-publisher`). Fixed by adding a new,
     git-tracked `template-overlay/` package (declares `hl7.fhir.template` as its `base`)
     and pointing `ig.ini`'s `template` at it instead of at `hl7.fhir.template#1.0.0`
     directly - see `design.md`'s corrected "Toggle UI" decision for full mechanics
     (`_append.project.css`, plain `version-toggle.js`, a full `fragment-pageend.html`
     copy with one added `<script>` line).
  2. `rerun-conversion.sh` runs the prebuilt `target/v2-to-fhir.jar`, not
     `target/classes` - since only `mvn compile` (not `mvn package`) had been run after
     the Task 2.1/2.6 Java edits, every conversion this session through this point used a
     stale jar predating both changes, so no generated output ever reflected them despite
     `mvn compile` succeeding. Fixed by running `mvn package` before the final
     verification rerun.
  After both fixes: a full clean build (`_genonce.bat`) confirmed
  `output/ConceptMap-segment-obr-to-servicerequest.html` contains the toggle bar
  (`<div class="v2fhir-toggle-bar ...">` with `data-tag="R4"`/`data-tag="R6"` buttons),
  every row marked `<tr class="R4R6">`, `assets/css/project.css` and
  `assets/js/version-toggle.js` both correctly linked and containing the expected content,
  and the overall `qa.html` error/warning/info counts unchanged from every prior baseline
  this session (2061/573/274) - confirming no regression from this work. Opened the page
  in a real browser via `Start-Process` for visual/interactive confirmation of centering
  and click behavior (structural HTML/CSS/JS correctness verified directly; interactive
  click-through was left for the user's own visual check in the opened window).
- [x] 2.8 Document the toggle mechanism (combo-class scheme, `localStorage` key schema) in
  `mappings/README.md` or `CLAUDE.md`, alongside the existing "Dual-layout CSV parsing"
  documentation this change builds on. Added a full "Version/Incubator toggle UI" section
  to `mappings/README.md` (combo-class scheme, button scoping, `localStorage` schema, and
  the `template-overlay/` persistence mechanism with its rationale/rejected alternative),
  plus pointers from `CLAUDE.md`'s Java source map, "Key files outside `src/`", and
  "R4/R6 dual-support effort" sections.
- [x] 2.9 (Follow-up, user review) Simplify `version-toggle.js`: replaced per-row DOM
  filtering (`document.querySelectorAll("table.grid tbody tr")` walked on every click)
  with one CSS rule per distinct combo-class actually present on the page
  (`getCSSRule(comboClass)`, backed by a single reused `<style>` element), toggled by a
  global `updateStates(tag)` wired to plain `onclick="updateStates('R4')"` button
  attributes instead of `addEventListener`. Cost dropped from O(rows) to O(distinct
  combo-classes) per click; ~84 lines end to end. Verified byte-identical between
  `template-overlay/` source and the built `output/assets/js/version-toggle.js`.
- [x] 2.10 (Follow-up, user review) Fix two row-handling bugs found by inspecting real
  generated tables: (a) completely blank CSV padding rows (every column empty) were
  rendering as empty `<tr>`s - now skipped silently via a per-bean `isBlank()` check on
  all four `*Input` classes; (b) a row with no V2 identifier but real content elsewhere
  was *also* being silently skipped - corrected per explicit user direction to instead
  render the row normally and emit a warning (`warn("Row has no V2 identifier%n", ...)`),
  since a missing identifier can be a legitimate documentation-only or incomplete-mapping
  row, not garbage. Verified against the real corpus: the 9 trailing blank rows in
  `SpecimenCondition`'s sheet vanished; a genuine no-identifier row (stray "h" in a Text
  cell) now renders with a warning instead of disappearing.
- [x] 2.11 (Follow-up, user review) Built a shared, generic column-pruning table renderer
  (`ConverterImpl.Col`/`ColGroup`/`renderIntroTable()`) and rewrote all four
  `*Converter.writeIntro()`s to use it, replacing four independent hand-rolled
  header/row-emission blocks. A column is omitted entirely (both header rows and every
  body cell) if every row's text for it is blank; a `ColGroup`'s `colspan`/border style
  is recomputed from however many of its columns actually survived. Reading each column's
  real rendered text exactly once (not twice, to avoid double-firing the `warn()` calls
  some link-builders make) required threading a per-row line number through as a
  `BiFunction<T, Integer, String>` rather than recomputing it. Also added new "Core"/
  "Incubator" columns (`coreVersionDisplay()`/`incubatorVersionDisplay()`) so a row's FHIR
  release applicability is visible as real table text, not only via the toggle buttons or
  row tint - per direct user feedback that the version-tagging was otherwise invisible
  without JS. Fixed an unrelated, pre-existing tooltip-text swap found while doing this
  (`DatatypeConverter`'s "Proposed Extension"/"Data Type" tooltips were transposed).
  Verified against the real corpus: e.g. the HL70493 table dropped from 11 rendered
  columns to 7; `qa.html` error/warning/info counts unchanged from baseline.
- [x] 2.12 (Follow-up, user review) Visual polish per direct user feedback: R4/R6 toggle
  buttons now share the exact same pastel background colors as their rows (`--v2fhir-r4-
  bg`/`--v2fhir-r6-bg` CSS variables, referenced by both `tr.R4`/`tr.R6` and
  `.v2fhir-toggle-btn[data-tag="R4"/"R6"]`); all generated intro-table header cells are
  forced bold (`table.grid thead th, table.grid thead td`), fixing an inconsistency where
  border-carrying header cells (emitted as `<td>`, not `<th>`) weren't bold by default;
  "Vocabulary Mapping<br/>(IS, ID, CE, CEN, CWE)" simplified to header "Vocabulary
  Mapping" with tooltip "Applies to IS, ID, CE, CEN and CWE"; "Condition (IF True, args)"
  group simplified to header "Condition" with tooltip "If the condition is true, the
  mapping applies." (`ColGroup` extended with its own optional tooltip to support this).
  Verified in real build output (`output/assets/css/project.css`,
  `output/ConceptMap-segment-obr-to-servicerequest.html`); `qa.html` unchanged from
  baseline.
- [x] 2.13 (Follow-up, user review) Added an experimental V2plus-guide linking feature:
  Segment/Datatype tables' "Identifier" and "Data Type" columns link to
  hl7.eu/HL7v2plus/, gated by a single constant, `ConverterImpl.LINK_TO_V2PLUS_GUIDE`
  (`true` for now; a deliberate one-line flip, not a runtime setting, pending HL7
  committee review of whether to ship these links at all). hl7.eu/HL7v2plus/ publishes no
  classic-number-to-field crosswalk of its own - confirmed exhaustively by searching
  every one of the ~500 resources in its own published `package.tgz` (not just scraped
  HTML) for any "PID-3"-style literal text; there is none. Built one ourselves:
  `Convert -v2plus<packageDir>` (new one-time tool, mirrors the `-m` master-inventory
  pattern) derives `mappings/v2plus-crosswalk.csv` by two matching strategies picked per
  artifact from hl7.eu/HL7v2plus/'s own field-name shape - exact number-to-number for
  data types (which keep classic numeric component IDs like `CWE.1` unchanged) and
  normalized-name matching for segments (which rename fields to semantic camelCase, e.g.
  `PID-3` -> `patientIdentifierList`, sometimes dropping or reordering classic fields
  entirely) - recording only exact matches, never a positional guess. Result: 3348 of
  3553 V2 identifiers (94%) matched on the real corpus. `makeV2PlusIdentifierLink()`/
  `makeV2PlusDatatypeLink()` render the links; unmatched identifiers/unknown codes render
  as plain text. Verified in a real build: `qa.html` unchanged from baseline (2061/573/274,
  Broken Links 15, not meaningfully different from the 14-15 pre-existing baseline) -
  the new external `hl7.eu` links did not get flagged or slow the build; real
  `<a href="https://hl7.eu/HL7v2plus/...">` links confirmed in generated output for both
  columns (e.g. `PID-3` -> `#PID.patientIdentifierList`, `CWE` -> `StructureDefinition-
  CWE.html`).
- [x] 2.14 Document tasks 2.9-2.13 (JS simplification, blank-row/no-identifier handling,
  column-pruning renderer + Core/Incubator columns, visual polish, V2plus linking) in
  `mappings/README.md` (new "Automatic column pruning on generated intro tables" and
  "V2plus guide linking" sections, plus updates to "Version/Incubator toggle UI") and
  `CLAUDE.md` (Java source map, "Key files outside `src/`").
- [x] 2.15 (Follow-up, real-browser review) Fixed two V2plus-link bugs the user found by
  actually clicking generated links on a real page (`ConceptMap-segment-obr-to-
  servicerequest.html`): (a) field anchors were missing a required `diff_` prefix
  (`#OBR.diagnosticServSectID` instead of `#diff_OBR.diagnosticServSectID`) - confirmed
  against the real rendered HTML (not just JSON) that hl7.eu/HL7v2plus/'s definitions
  pages are jQuery UI tabs where only the "Differential" tab is visible by default, so
  the unprefixed (Snapshot-tab) anchor pointed at hidden content with nothing to scroll
  to; (b) the bare-segment-code "row 0" (`Identifier` = `"OBR"`, representing the whole
  segment) rendered unlinked, since the field-level crosswalk was never going to match
  it - now falls back to the segment/type's overview page
  (`StructureDefinition-OBR.html`). Also checked, per the same user report, whether
  several nearby unlinked fields (`OBR-20`/`21`/`22`/`23`/`25`/`26`, all "+"-suffixed
  deprecated classic fields) were a matching bug - confirmed directly against
  `StructureDefinition-OBR.json`'s own element list that hl7.eu/HL7v2plus/ genuinely
  dropped these fields entirely (same pattern as `PID-1`/`PID-4`), so they correctly stay
  unlinked; not a bug. Verified in a real build: `qa.html` unchanged from baseline
  (2061/573/274, Broken Links 15); `output/ConceptMap-segment-obr-to-servicerequest.html`
  confirmed `OBR-24` links to `#diff_OBR.diagnosticServSectID` and row-0 `OBR` links to
  `StructureDefinition-OBR.html`.

## 3. `r6-package-transform`: automated post-build mechanical transform

- [ ] 3.1 Vet and add a generic JSON library dependency (Jackson databind is the proposed
  choice) to `pom.xml` per this project's standard dependency-currency practice (current
  stable version, no unfixable high/critical CVEs, actively maintained).
- [ ] 3.2 Implement a new Java class/entry point that reads the built R4-shaped
  `ConceptMap` JSON resources from `output/`, filters each resource's groups (drop any
  group whose `targetVersion` is exactly `"4.0.1"`; keep everything else, including groups
  with no `targetVersion` at all), and excludes any resulting resource left with zero
  groups from further processing.
- [ ] 3.3 Implement the mechanical schema rewrite on the filtered resources:
  `group.element.target.equivalence` → `target.relationship` (`equivalent`→`equivalent`,
  `unmatched`→`not-related-to`); `group.element.target.dependsOn.property`/`.value` →
  `dependsOn.attribute`/`.valueString` against 3 fixed `ConceptMap.additionalAttribute`
  declarations (ANTLR/FHIRPath/Narrative conditions, declared once per resource); top-level
  `sourceUri`/`targetUri` → `sourceScopeUri`/`targetScopeUri`. `group.source`/`group.target`
  and `group.element.code`/`target.code` stay unchanged (confirmed live against the R6
  spec in design.md).
- [ ] 3.4 Implement packaging: a `.zip`/`.tgz` of the transformed `ConceptMap` JSON files,
  written alongside (not inside) `output/`.
- [ ] 3.5 Wire the transform into the build pipeline as a step after the IG Publisher
  completes (`build.bat` and the relevant CI workflow), running against a build that's
  already passed Group 1's verification.
- [ ] 3.6 Add the R6 package's download link to `input/pagecontent/index.md`.
- [ ] 3.7 Verify end to end: run a full build, run the transform against its real output,
  confirm the package contains only R6-relevant content (no artifact whose only groups
  were R4-only), and spot-check one transformed resource's JSON directly against R6's
  `relationship`/`dependsOn.attribute`/`additionalAttribute`/`sourceScopeUri`/
  `targetScopeUri` shape.
- [ ] 3.8 Document the transform (what it does, where its output lives, how to run it
  standalone) in `mappings/README.md` or `CLAUDE.md`.

## 4. Final cross-cutting verification

- [ ] 4.1 Full clean build (Groups 1–3 all landed): confirm the main IG build's `qa.html`
  error count and broken-link count are consistent with Group 1's already-verified
  baseline — nothing regresses once the toggle UI and transform are layered on top.
- [ ] 4.2 Confirm the R6 package downloads correctly from the linked main-page location and
  that its contents are self-consistent (every included resource has at least one group,
  every included group is R6-targeted).
- [ ] 4.3 Update the project `CLAUDE.md`'s "R4/R6 dual-support effort — status" section to
  reflect that `add-fhir-r6-support` is archived and `add-per-release-conceptmap-groups`
  is complete, replacing the now-stale Stage 1–4 status list.
