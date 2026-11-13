---
schema_version: '1.0'
updated:
  - date: '2026-09-28T21:12:04.300Z'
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
      Point CLAUDE.md's Java source map at the new column-pruning renderer,
      Convert -v2plus tool, and v2plus link builders; Add
      mappings/v2plus-crosswalk.csv to CLAUDE.md's Key files list
  - date: '2026-09-27T18:46:09.120Z'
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
      Document comboClass/renderToggleButtons and the template-overlay
      persistence fix in CLAUDE.md (Task 2.8); Add toggle-UI summary paragraph
      to CLAUDE.md's R4/R6 dual-support status section (Task 2.8)
change_request: add-per-release-conceptmap-groups
created:
  date: '2026-09-22T05:05:26.000Z'
  user: Keith W. Boone
---
# v2-to-fhir — Project Notes

This is the source repository for the HL7 **V2 to FHIR** Implementation Guide.
Published guide: https://hl7.org/fhir/uv/v2mappings/
Continuous build:  https://build.fhir.org/ig/HL7/v2-to-fhir/ (TOC: https://build.fhir.org/ig/HL7/v2-to-fhir/toc.html)
GitHub origin: https://github.com/HL7/v2-to-fhir/

## What this repo produces

A FHIR IG (built via SUSHI + the HL7 IG Publisher, `publisher.jar`) that maps HL7 V2
messages, segments, data types, and code systems to FHIR resources — expressed as
`ConceptMap` (and related) resources in FHIR Shorthand (`.fsh`).

The `.fsh` source under `input/fsh/` is **generated**, not hand-authored. It is produced
by a small Java tool (`org.hl7.v2tofhir.Convert`) from CSV files exported from a set of
Google Sheets, which are the actual source of truth for the mapping content.

## The Google Sheets pipeline

- **Master inventory sheet**: https://docs.google.com/spreadsheets/d/1yb1AJXyDsyCvLFb67UFtz6g4UeeKUoaUWp04tDxvg2E
  Tabs: **Message**, **Segment**, **Data Type**, **Code System**. Each row in a tab has:
  artifact name (col 0), Status, Owner, Comment, Link (URL to that artifact's own sheet).
- Each linked artifact sheet (one Google Sheet per Message/Segment/Data Type/Concept Map)
  is downloaded as CSV into `mappings/{messages,segments,datatypes,codesystems}/`.
- `Convert` then reads those CSVs and emits one `.fsh` file per artifact into `input/fsh/`,
  plus intro/notes markdown fragments into `input/includes/`.

**As of 2026-09, the source Google Sheets have gained two new header columns** under the
existing "FHIR Version" column header, for every artifact tab: a **Core Version** column
whose value is `F-R4`, `F-R6`, or both, indicating which FHIR release(s) that row's mapping
applies to. The local CSV snapshots in `mappings/` do **not** yet reflect this — they were
downloaded before the sheets changed. This is the trigger for the R4/R6 work described below.

## Convert.java — command reference

`Convert` (`src/main/java/org/hl7/v2tofhir/Convert.java`) is the entry point for every
build/download operation. Build it first: `mvn compile package` (or use the prebuilt
`target/v2-to-fhir.jar` / `target/v2-to-fhir-jar-with-dependencies.jar`).

```
java -cp target/classes org.hl7.v2tofhir.Convert [options] [file-or-dir ...]
```

Options (parsed left-to-right in `main()`):

| Flag | Meaning |
|---|---|
| `-o<dir>` | Output directory for generated `.fsh`/`.md` (default `.`). Creates the dir if missing. |
| `-d<inventory.csv>` | **Download all** linked artifact sheets referenced by the given inventory CSV (Message/Segment/Data Type/Code System list), regardless of Status. Writes each to `-o<dir>`, plus a `filetourl.properties` map of filename→source URL. |
| `-r<inventory.csv>` | Same as `-d`, but **only rows whose Status column contains "ready"** (case-insensitive) are downloaded. |
| `-e...` | Stop processing arguments (early exit marker). |
| bare `<file>` or `<dir>` | Queue for **conversion** (CSV → `.fsh`). A directory adds every `*.csv` inside it. Conversion always runs after all `-d`/`-r`/plain args are parsed, via `convertAll()`. |

Conversion dispatches by filename substring (see `Convert.getType()`):
`*Inventory*` → skipped, `*Data Type*` → `DatatypeConverter`, `*Segment*` → `SegmentConverter`,
`*Message*` → `MessageConverter`, `*ConceptMap*`/`*HL7 Concept*` → `ConceptMapConverter`.

### The three real-world invocations

1. **Refresh the CSV snapshots from Google Sheets** (`downloadsheets.cmd` / `get.cmd`):
   ```
   java -cp target\v2-to-fhir-jar-with-dependencies.jar org.hl7.v2tofhir.Convert ^
     -omappings/codesystems "-dmappings/v2-to-FHIR Map Inventory - Code System.lst" ^
     -omappings/datatypes   "-dmappings/v2-to-FHIR Map Inventory - Data Type.lst" ^
     -omappings/messages    "-dmappings/v2-to-FHIR Map Inventory - Message.lst" ^
     -omappings/segments    "-dmappings/v2-to-FHIR Map Inventory - Segment.lst"
   ```
   Run this whenever the Google Sheets have changed and you want a fresh local snapshot.
   Use `-r` instead of `-d` to pull only rows marked "ready" in the inventory tab.

2. **Regenerate `.fsh` from the local CSV snapshot** (part of `build.bat`):
   ```
   java -cp target\v2-to-fhir.jar;target\lib\* org.hl7.v2tofhir.Convert ^
     -oinput/fsh mappings/messages mappings/segments mappings/datatypes mappings/codesystems
   ```
   Pure CSV→FSH conversion, no network access. This is what "Stage 1: build with the
   current data" exercises.

3. **Full guide build** (`build.bat`): clean `output/`, `fsh-generated/`, and previously
   generated `input/fsh/*.fsh`; `mvn compile package`; run invocation 2; then `_genonce.bat`
   (SUSHI + IG Publisher) to produce the actual IG site under `output/`.

### Supporting scripts

- `build.bat` — full local build (clean → compile → convert → publish). Entry point for
  "does the guide still build."
- `get.cmd` — like invocation 1, but against `target/classes` and `.lst` inventory files
  rather than the jar-with-dependencies; used during dev iteration.
- `downloadsheets.cmd` — invocation 1 exactly, against the built jar.
- `_genonce.bat` / `_gencontinuous.bat` — wrap the SUSHI + HL7 IG Publisher run (`publisher.jar`,
  fetched/updated via `_updatePublisher.bat`). `_gencontinuous.bat` watches for changes.
- `compare.bat` — diff-oriented helper (check before relying on it; not yet reviewed in depth).

## Java source map (`src/main/java/org/hl7/v2tofhir/`)

| File | Role |
|---|---|
| `Convert.java` | CLI entry point: arg parsing, download orchestration, conversion dispatch, chapter/index generation (`message_maps.md` etc.), FHIR-artifact link resolution (`getFhirLocation`). `-v2plus<packageDir>` is a one-time tool (`buildV2PlusCrosswalk()`) that derives `mappings/v2plus-crosswalk.csv` from a locally extracted hl7.eu/HL7v2plus/ `package.tgz` — see `mappings/README.md`'s "V2plus guide linking" section. |
| `Converter` / `Convertible` | Interfaces: `Converter` = one source file's conversion session (load/store/getters); `Convertible` = one CSV row's `convert()` into a `ConverterImpl.Row`. |
| `ConverterImpl.java` | Abstract base for all converters. **This is where FHIR-version-specific behavior lives**: `FHIR_BASE`/`FHIR_BASE_R6` link-building bases (`makeFhirLink`, `makeSegmentLink`, `makeDataTypeLink`, `makeTableLink`, all version-aware per row since `add-fhir-r6-support`), and **FSH emission for `ConceptMap` instances** (`store()`, `writeHeader()`, `addConstraints()` — the latter emits the `dependsOn` extensions for ANTLR/FHIRPath/Narrative conditions). Since `add-per-release-conceptmap-groups`, `store()` partitions each artifact's rows into one `group` per FHIR release its rows are tagged for (see "R4/R6 dual-support effort" below), not one group per artifact. `comboClass()`/`renderToggleButtons()` (shared by all four `*Converter.writeIntro()`s) compute the version-toggle UI's per-row CSS class and per-page button bar; `renderIntroTable()`/`Col`/`ColGroup` are the shared, generic table renderer with automatic empty-column pruning; `makeV2PlusIdentifierLink()`/`makeV2PlusDatatypeLink()` (gated by `LINK_TO_V2PLUS_GUIDE`) link Segment/Datatype "Identifier"/"Data Type" columns to hl7.eu/HL7v2plus/ — see `mappings/README.md`'s "Version/Incubator toggle UI", "Automatic column pruning", and "V2plus guide linking" sections. |
| `MessageConverter`, `SegmentConverter`, `DatatypeConverter`, `ConceptMapConverter` | Thin `ConverterImpl<T>` subclasses per artifact type; mostly just wire up the right `Convertible` bean type and `writeIntro()`. |
| `MessageInput`, `SegmentInput`, `DatatypeInput`, `ConceptMapInput` | **Positional CSV row beans** (`@CsvBindByPosition`), all still bound to the original (pre-E2) column positions — see "Dual-layout CSV parsing" below for how newer (E2) sheets are handled without changing these. Each implements `convert()` → `ConverterImpl.Row`, including `r.versionTags = parseVersionTags()` (from `Convertible`'s default method) to carry forward the row's Core/Incubator Version tags, if any. |
| `ConverterMap.java` | Loads `mappings/chapterdata.csv` into lookup tables (FHIR Resource/Data Type names, V2 chapter/section numbers, etc.) used to build TOC entries and resolve link targets. Currently a single flat table with no FHIR-version dimension. |

### Dual-layout CSV parsing (Core Version / Incubator Version columns)

Sheets migrated to the new (E2) format carry two extra columns — **Core Version** and
**Incubator Version** — inserted right after `Cardinality - Max` (Message/Segment/Data
Type, column index 6) or `Code System` (Concept Map, column index 3), shifting every later
column by +2. Rather than maintaining two sets of `@CsvBindByPosition` indices per bean
class, `ConverterImpl.loadBeans()` detects the layout per file (does row 2's column at that
index literally read `"Core Version"`?) and, for a migrated file, **splices those two
columns out of every row** (capturing their combined value) before handing the row to the
unchanged, original-position bean binding. So a not-yet-migrated file and a migrated file
both parse through the exact same `@CsvBindByPosition` indices — the four `*Input.java`
classes never needed to change. The captured value is set on each bean via
`Convertible.setVersionTagsRaw()` after parsing, then split/trimmed into
`ConverterImpl.Row.versionTags` by each bean's `convert()` (via the shared
`Convertible.parseVersionTags()` default method). A file with no Core Version column at
all (not yet migrated) gets an empty tag set for every row — same behavior as before this
existed.

## Key files outside `src/`

- `mappings/v2-to-FHIR Map Inventory - {Message,Segment,Data Type,Code System}.csv` / `.lst` —
  local snapshots of the master inventory tabs.
- `mappings/{messages,segments,datatypes,codesystems}/*.csv` — one CSV per artifact sheet
  (current 2-header-row, positional-column format — see column layout in each `*Input.java`).
- `mappings/chapterdata.csv` — static structural/TOC data (not sheet-derived).
- `mappings/v2plus-crosswalk.csv` — one-time-derived crosswalk from V2 field/component
  identifiers to hl7.eu/HL7v2plus/'s own field names, built by `Convert -v2plus<dir>`; see
  `mappings/README.md`'s "V2plus guide linking" section.
- `mappings/*/filetourl.properties` — generated map of downloaded filename → source Google
  Sheet URL, used to stamp a `RelatedArtifact` "derived-from" extension into each `.fsh`.
- `sushi-config.yaml` — IG metadata; **`fhirVersion: 4.0.1`, single value** — the whole IG
  currently targets exactly one FHIR release.
- `ig.ini` — IG Publisher config; **`template =` points at `template-overlay` (git-tracked), not `hl7.fhir.template#1.0.0` directly** — see "Why these assets live under `template-overlay/`, not `template/`" in `mappings/README.md`. `fsh.ini` — SUSHI plumbing. `template/` — the IG Publisher's ephemeral, `.gitignore`'d, unconditionally-regenerated-every-run working copy of the resolved template chain; never edit it directly, edits do not survive a build. `template-overlay/` — this project's actual, persistent template customizations (toggle-UI CSS/JS, one amended `fragment-pageend.html`), layered on top of `hl7.fhir.template` via the publisher's own `base`/`dependencies` template-chain mechanism.
- `input/fsh/` — generated FSH (do not hand-edit; regenerated by `Convert`).
- `input/includes/ConceptMap-*-intro.md` / `-notes.md` — generated intro/notes fragments,
  one pair per ConceptMap, included by the corresponding narrative page.
- `input/pagecontent/*.md` — hand-authored + partially-generated chapter/index pages
  (`message_maps.md`, `segment_maps.md`, `datatype_maps.md`, `coding_system_maps.md` have a
  `[//End]:` marker below which `Convert.generateMapTables()` rewrites content on every run).

## Current branch: `r6_build`

All R4/R6 dual-support work so far lives on this branch, unmerged to `master`. Two
change requests have landed here so far (see below); a third
(`add-per-release-conceptmap-groups`) is in progress.

## R4/R6 dual-support effort — status

**Goal:** support generating both FHIR R4 and FHIR R6 mapping content from the same V2
source data, driven by the **Core Version** (`F-R4` / `F-R6` / both) column on every
Google Sheet tab.

- **`add-fhir-r6-support` (archived as `openspec/changes/archive/2026-09-22-add-fhir-r6-support/`,
  folded into `openspec/specs/`)** — Stages 1–4: automated master-inventory refresh
  (`Convert -m`), dependency/plugin currency, per-row Core/Incubator Version tag parsing
  (`Row.versionTags`, "Dual-layout CSV parsing" above), and version-aware link resolution
  (`makeFhirLink`/`ConverterMap` resolve independently per tagged release, falling back
  and warning when a name is valid under one release but not another). The
  one-build-vs-two-builds spike resolved to **one build**: the IG Publisher places no
  terminology binding on `ConceptMap.group.element.target.code` at all, so it never
  validates a value it can't resolve against the loaded core package - R6-targeted
  content coexists with R4-targeted content in the same R4-declared build with no
  conflict.
- **`add-per-release-conceptmap-groups` (in progress:
  `openspec/changes/add-per-release-conceptmap-groups/`)** — customer review of
  `add-fhir-r6-support`'s output asked for more: both releases' answers visible at once
  (not one fallback-resolved answer), plus a reader-facing toggle UI, plus a downstream
  mechanical transform producing genuinely R6-shaped `ConceptMap`s as a separate package.
  `ConverterImpl.store()` now partitions each artifact's rows into one `ConceptMap.group`
  per FHIR release its rows are tagged for, each carrying its own `group.target`
  (a `StructureDefinition` canonical for structural targets, the real code-system URI
  unchanged for Table-type targets) and `group.targetVersion` (`"4.0.1"`/`"6.0.0"`).
  **Known, tracked, non-blocking issue found during this work**: the current IG
  Publisher validator treats a real `group.target` URI as a strict terminology binding,
  producing ~2000 `CONCEPTMAP_GROUP_TARGET_CODE_INVALID` errors/warnings against
  structural `target.code` values (FHIRPath-style paths, not codes) - per direct
  discussion, this is a validator bug to be fixed upstream (likely by Gino Canessa), not
  a defect in this design; see `add-per-release-conceptmap-groups/design.md`'s Risks.

**`add-per-release-conceptmap-groups` also adds a reader-facing version-toggle UI** on
every generated intro table: one Bootstrap button per FHIR release/Incubator Version tag
actually present on that page, letting a reader hide rows for a release they don't care
about, with choices persisted across pages via `localStorage`. See `mappings/README.md`'s
"Version/Incubator toggle UI" section for the full mechanism, including why the CSS/JS
live under a new `template-overlay/` folder rather than directly in `template/` (a real,
empirically-confirmed persistence bug: `template/` is unconditionally wiped and
re-extracted from `ig.ini`'s `template` package on every build).

**The genuinely-R6-shaped `ConceptMap` question is no longer "deferred, out of scope"** —
`add-per-release-conceptmap-groups`'s `r6-package-transform` capability does exactly that,
as a separate, automated, post-build mechanical transform (not inside `Convert`/SUSHI):
it reads the already-built R4-shaped output, drops any group whose `targetVersion` is
`"4.0.1"`, and rewrites what's left (`equivalence`→`relationship`,
`dependsOn.property`→`dependsOn.attribute`+`additionalAttribute`,
`sourceUri`/`targetUri`→`sourceScopeUri`/`targetScopeUri` - `group.source`/`group.target`
are confirmed **not** renamed in R6) into a genuinely R6-shaped resource, packaged and
linked separately from the main IG. See that change's `design.md`/`tasks.md` for the
full mechanics and current implementation status.
