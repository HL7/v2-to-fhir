---
schema_version: '1.0'
updated:
  - date: '2026-09-28T21:11:29.718Z'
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
      Document the simplified CSS-rule-based toggle JS and the row/button color
      + bold-header polish; Document the column-pruning table renderer,
      Core/Incubator columns, blank-row/warn behavior, and the v2plus guide
      linking feature with its crosswalk tool
  - date: '2026-09-27T18:45:24.415Z'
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
      Document the version/incubator toggle UI mechanism and the
      template-overlay persistence fix (Task 2.8)
change_request: add-per-release-conceptmap-groups
created:
  date: '2020-03-01T00:22:24.000Z'
  user: kboone
---
This folder contains CSV source files for all mapping tables.

## Refreshing the master inventory

The four master inventory files (`v2-to-FHIR Map Inventory - Code System.csv`,
`- Data Type.csv`, `- Message.csv`, `- Segment.csv`) are pulled directly from the
[master workbook](https://docs.google.com/spreadsheets/d/1yb1AJXyDsyCvLFb67UFtz6g4UeeKUoaUWp04tDxvg2E)
using Convert, rather than a manual File > Download > CSV export per tab:

    java -jar target\v2-to-fhir.jar -omappings -m

This overwrites the four inventory files in this folder with the current content of the
workbook's Message, Segment, Data Type, and Code System tabs.

## Downloading the linked artifact sheets

Download the CSV files linked from those four inventory files using Convert as follows:

    java -jar target\v2-to-fhir.jar -omappings "-dmappings/v2-to-FHIR Map Inventory - Code System.csv"
    java -jar target\v2-to-fhir.jar -omappings "-dmappings/v2-to-FHIR Map Inventory - Data Type.csv"
    java -jar target\v2-to-fhir.jar -omappings "-dmappings/v2-to-FHIR Map Inventory - Message.csv"
    java -jar target\v2-to-fhir.jar -omappings "-dmappings/v2-to-FHIR Map Inventory - Segment.csv"

Note: To download only those that are ready, change `-d` to `-r` in the above command.

`downloadsheets.cmd` and `get.cmd` run these same download steps for you.

Next, generate the mappings using Convert as follows:

    java -jar target\v2-to-fhir.jar mappings

`target/v2-to-fhir.jar` is built by `mvn package` and carries a manifest `Class-Path`
into `target/lib/` (populated by the same build), so no `-cp` flag or explicit main class
is needed - this is the one supported way to run `Convert` from a built jar.

## `chapterdata.csv`'s Version column

`chapterdata.csv`'s `FHIR Resource`/`FHIR Data Type` rows carry a fifth column (`Version`)
tagging which FHIR release(s) that resource/data-type name is valid under - the same
`F-R4`/`F-R6` tag vocabulary used by the per-row Core Version column in the artifact
sheets (see `CLAUDE.md`'s "Dual-layout CSV parsing" section). A row with no Version value
is treated as valid under every release - this is what every pre-existing row not yet
reviewed against the R4/R6 diff defaults to, and matches this file's behavior before the
column existed.

The `F-R4`/`F-R6` population itself is a one-time snapshot of FHIR's own R4->R6 type-system
diff (`openspec/changes/add-fhir-r6-support/design.md`'s "Source of the FHIR R6
resource/data-type name list" decision, sourced from
`https://hl7.org/fhir/6.0.0-snapshot1/metadatatypes.html`'s "Changes from R4 to R6" table)
- not re-derived automatically, so it will go stale if FHIR's R6 type list changes again
before this IG's R6 support ships. Re-run that same source lookup and regenerate the
Version column if that happens.

`ConverterMap.getMap(release)` filters lookups to entries valid for `release` (entries with
no Version tag always pass through); `ConverterMap.getMap()` with no argument returns the
full, unfiltered map, used by chapter/TOC index generation in `Convert.java`, which has no
per-row release to filter by. `ConverterImpl.makeFhirLink()` resolves a row's *primary*
release (its `F-R4` tag if present, else whichever other tag it has) first, and - only if
the FHIR name isn't recognized under that release - independently retries any other release
the row is also tagged with, emitting a warning when a name resolves under one tagged
release but not another (e.g. `CodeableReference`, valid under R6 but not R4, on a
dual-tagged `F-R4, F-R6` row: resolves against the R6 base URL and warns that R4 doesn't
recognize it).

## Version/Incubator toggle UI on generated intro tables

Every generated intro table (`*Converter.writeIntro()`) renders a row of Bootstrap toggle
buttons above the table, one per FHIR release/Incubator Version tag actually present among
that page's rows, letting a reader hide rows tagged for a release they don't care about.

- **Combo-class**: each `<tr>` carries one literal CSS class naming every tag that row is
  valid under, e.g. `class="R4R6"` for a row tagged `F-R4, F-R6` - never two separate class
  tokens (`"R4 R6"`), since OR-visibility across independently-toggled tags is driven by JS
  substring matching, not CSS's cascade (which can't reliably express OR across
  independently-toggled classes). Computed once, at conversion time, by the shared
  `ConverterImpl.comboClass(Set<String> versionTags)`: strip each tag's `F-` prefix (or use
  an Incubator Version tag's name directly), then concatenate in a fixed priority order
  (`R4`, then `R6`, then any other tag name alphabetically) via the same
  `compareReleaseOrder` used for `ConceptMap.group` ordering (see the "Dual-layout CSV
  parsing" section in `CLAUDE.md`). An untagged row defaults to `"R4"`, matching
  `resolveRelease()`'s legacy-defaults-to-R4 convention used everywhere else.
- **Buttons**: `ConverterImpl.renderToggleButtons(beans)` scans a page's rows (skipping the
  two header rows, same convention as `writeIntro()` itself), unions every tag actually
  present, and renders one `<button data-tag="...">` per distinct tag, in the same priority
  order as the combo-class. A page where every row shares one single tag still gets one
  button for it (not zero) - there's no such thing as an untoggleable page.
- **Runtime behavior** (`template-overlay/content/assets/js/version-toggle.js`, see below):
  each button's `onclick="updateStates('R4')"` calls a global `updateStates(tag)`, which
  flips that tag's `localStorage` state (key `v2fhir-show-<TAG>`, `"true"`/`"false"`;
  absent means enabled by default) and calls `updateStyles()`. `updateStyles()` does
  **not** walk every row - it computes, once per distinct combo-class actually present on
  the page, whether that combo-class should be visible (OR of its constituent tags'
  current states), and sets that one `display` value via a single CSS rule
  (`getCSSRule(comboClass)`, backed by one `<style id="v2fhir-toggle-rules">` element the
  script creates and reuses). Cost is O(distinct combo-classes on the page), not O(rows).
  The system never lets every button on a page end up disabled at once: disabling the
  last enabled button re-enables another button on the page instead (a straight swap on
  the common two-button R4/R6 case); a page with only one button ever can't be disabled
  at all, since there's nothing to swap to.
- **Row/button coloring**: `.R4`/`.R6`/`.R4R6` each get a subtle pastel background
  (`tr.R4`, `tr.R6`, a left-to-right gradient for `tr.R4R6`), and the R4/R6 toggle buttons
  reuse the exact same two colors via shared `--v2fhir-r4-bg`/`--v2fhir-r6-bg` CSS
  variables, so a button visually matches the rows it controls. All generated intro-table
  header cells are forced bold (`table.grid thead th, table.grid thead td`) - some header
  cells are emitted as `<td>` rather than `<th>` (to carry a group-boundary border style),
  which don't get a browser's default header-bold styling otherwise, so without this rule
  headers looked inconsistently bold vs. not depending on which cell happened to carry
  that border.

### Why these assets live under `template-overlay/`, not `template/`

`template/` is **not** this project's content - it's the IG Publisher's own build-time
working directory, unconditionally cleared and re-extracted from `ig.ini`'s `template`
package on *every* run (confirmed by reading `TemplateManager.loadTemplate()` in
`HL7/fhir-ig-publisher`'s source; this is also why `/template/` is `.gitignore`'d with no
exception for `content/`). Editing `template/content/assets/css/project.css` or
`template/includes/fragment-pageend.html` directly, or adding a new file under
`template/content/assets/js/`, does not persist - it is silently wiped on the very next
build regardless of git, and this was empirically confirmed (not assumed) while building
this feature.

The fix: `template-overlay/` (a new, genuinely git-tracked top-level folder) is a small
custom IG-template package that declares `hl7.fhir.template` as its `base`
(`template-overlay/package/package.json`). `ig.ini`'s `template` value points at
`template-overlay` instead of at `hl7.fhir.template#1.0.0` directly, so the publisher
resolves the whole chain fresh on every run (`fhir.base.template` -> `hl7.base.template`
-> `hl7.fhir.template` -> `template-overlay`, each layer unpacked on top of the last) -
our customizations are re-applied every build from this small, persistent source, while
everything else in the chain keeps auto-updating from upstream exactly as before:

- `template-overlay/content/assets/css/_append.project.css` - just our toggle-button CSS
  rules. The `_append.` filename prefix is a real convention the publisher's
  `NpmPackage.unPack()` recognizes: it appends this file's content onto whatever the base
  template's own `project.css` already contains (rather than overwriting it), so the base
  template's `project.css` is never frozen to a stale snapshot.
- `template-overlay/content/assets/js/version-toggle.js` - a plain new file (the base
  template has nothing at this path to merge with).
- `template-overlay/includes/fragment-pageend.html` - a full copy of the base template's
  `fragment-pageend.html` with one added `<script>` line for `version-toggle.js`. This one
  file has no append convention available (appending would land content after `</html>`),
  so it *is* frozen to today's upstream content and won't pick up future upstream changes
  to it automatically - the one deliberate, narrow, documented exception to "everything
  else keeps auto-updating."

See `openspec/changes/add-per-release-conceptmap-groups/design.md`'s "Toggle UI" decisions
for the full investigation, the rejected alternative (`ig.ini`'s `#template` in-place mode,
which would have required vendoring the entire ~270-file template tree into git), and the
publisher source references this was verified against.

## Automatic column pruning on generated intro tables

Every generated intro table is rendered through a shared, generic helper,
`ConverterImpl.renderIntroTable()` (with `ConverterImpl.Col`/`ColGroup` describing each
column/column-group once), used identically by all four `*Converter.writeIntro()`s. It
makes one pass over a page's already-filtered rows, and any column whose text is blank
for every one of them is omitted entirely - not just from the body rows, but from both
header rows too, with `colspan`/`rowspan` numbers on group headers recomputed to match
however many of that group's columns actually survived. A group header also picks up the
same right-hand border style its last surviving column would have carried, so pruning
never leaves a stray border marker floating over the wrong boundary. This is why, for
example, a Table-type ConceptMap with no Condition data at all shows no "Condition"
column group whatsoever, while a Segment map with real ANTLR/FHIRPath conditions keeps
exactly those sub-columns and drops only the ones that are empty.

Two related row-level rules apply before a row ever reaches the pruning pass:
- A row where every column is blank (pure CSV padding at the end of a sheet) is skipped
  silently - no output, no warning, since there's nothing there at all.
- A row with content elsewhere but no V2 identifier (the "Identifier"/`v2Code` column) is
  **not** skipped - it's rendered as usual, plus a warning, since a missing identifier
  can be a legitimate "documentation-only" or "incomplete mapping" row, not necessarily
  garbage; hiding it would lose real information a sheet maintainer needs to see flagged.

Every generated intro table also carries two new columns, "Core" and "Incubator"
(`ConverterImpl.coreVersionDisplay()`/`incubatorVersionDisplay()`), showing which FHIR
release(s)/Incubator Version a row's mapping applies to as literal text - not just via
the toggle buttons' filtering or the row's background tint, so a reader printing the page
or skimming without JS still sees which release(s) a row belongs to. Like every other
column, "Incubator" disappears via the pruning rule above on any table with no
Incubator-tagged rows (true of the whole corpus today).

## V2plus guide linking (experimental, `ConverterImpl.LINK_TO_V2PLUS_GUIDE`)

Segment/Datatype tables' "Identifier" and "Data Type" (V2-side) columns can link out to
[hl7.eu/HL7v2plus/](https://hl7.eu/HL7v2plus/) - a proposed FHIR-alike remodeling of V2 -
gated by a single constant, `ConverterImpl.LINK_TO_V2PLUS_GUIDE` (currently `true`; not
yet an HL7-committee-endorsed decision, so it's deliberately a one-line flip rather than
a runtime setting, in case committee review says not to ship these links).

- **"Data Type" column** (`makeV2PlusDatatypeLink()`): a V2 data type code (e.g. `CWE`)
  links directly to `StructureDefinition-{code}.html` - no lookup table needed, since
  v2plus data type pages are named identically to the V2 codes themselves.
- **"Identifier" column** (`makeV2PlusIdentifierLink()`): a field/component identifier
  (e.g. `PID-3`, `CWE.1`) links to the matching field's anchor,
  `StructureDefinition-{code}-definitions.html#{code}.{field}`. hl7.eu/HL7v2plus/
  publishes **no** classic-number-to-field crosswalk of its own (confirmed by searching
  every resource in its own published `package.tgz` - not just scraped HTML - for any
  "PID-3"-style text; there is none), so this project derives one itself into
  `mappings/v2plus-crosswalk.csv` (`Code,V2 Identifier,V2 Name,V2Plus Field`), built by a
  new one-time tool, `Convert -v2plus<extracted-package-dir>` (mirrors the `-m` master
  inventory refresh's one-off-command pattern). Two different matching strategies, picked
  per artifact by inspecting hl7.eu/HL7v2plus/'s own field-name shape:
  - **Data types**: v2plus keeps classic numeric component identifiers as-is (e.g.
    `CWE.1`, `CWE.2`, ... - confirmed in `StructureDefinition-CWE.json`'s own element
    path list), so matching is exact number-to-number, no ambiguity.
  - **Segments**: v2plus renames fields to semantic camelCase (e.g. `PID-3` "Patient
    Identifier List" -> `patientIdentifierList`), and classic field numbers don't survive
    unchanged (some fields are dropped entirely - e.g. `PID-1` "Set ID" has no v2plus
    counterpart at all; others get reordered/consolidated). The tool normalizes both
    sides' names (lowercase, alphanumeric-only) and only records an **exact** normalized
    match - never a positional guess or a fuzzy/partial one - so a reader is never sent
    to the wrong field. Result on the real corpus: 3348 of 3553 V2 identifiers (94%)
    matched; the rest render as plain, unlinked text.

Re-run `Convert -v2plus<dir>` (against a fresh local extraction of
`https://hl7.eu/HL7v2plus/package.tgz`) and commit the regenerated
`mappings/v2plus-crosswalk.csv` if hl7.eu/HL7v2plus/'s own field structure ever changes -
this crosswalk is a point-in-time derivation, not re-verified automatically on every
build (the same convention as `chapterdata.csv`'s Version column, above).
