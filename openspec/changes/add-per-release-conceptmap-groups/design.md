---
schema_version: '1.0'
created:
  date: '2026-09-23T04:20:21.873Z'
  user: boonek
  agent:
    name: claude-code
    version: '1.0'
  llm:
    name: claude-sonnet-5
    version: '1.0'
  prompt_uri: 'prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T04:20:21.873Z'
  summary: >-
    Design doc for per-release ConceptMap groups and the version-toggle UI:
    grouping-key extension in ConverterImpl.store(), target/targetVersion
    construction per artifact type, and the toggle mechanism.
updated:
  - date: '2026-09-27T17:24:15.406Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-27T17:24:15.406Z
    summary: Add the R6 documentation-base configurability decision.
  - date: '2026-09-27T17:09:31.537Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-27T17:09:31.538Z
    summary: >-
      Add the unmatched-row-merging decision, found and fixed during review of
      the actual generated output.
  - date: '2026-09-27T17:09:14.870Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-27T17:09:14.875Z
    summary: >-
      Fix the stale FHIR-defined-code-system check description (missed during
      the earlier tasks.md-only correction) and add the unmatched-row-merging
      decision.
  - date: '2026-09-27T15:48:39.713Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-27T15:48:39.724Z
    summary: >-
      Document the CONCEPTMAP_GROUP_TARGET_CODE_INVALID validator finding as a
      known, tracked upstream limitation - not something to work around in this
      project's code.
  - date: '2026-09-23T11:40:25.496Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T11:40:25.497Z
    summary: >-
      Add a Decision explaining the toolchain-declaration-vs-content-level
      distinction for single-version-build.
  - date: '2026-09-23T11:40:10.807Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T11:40:10.807Z
    summary: >-
      Move the single-version-build claim from Non-Goals to Goals - it IS being
      modified.
  - date: '2026-09-23T11:28:05.555Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T11:28:05.555Z
    summary: Remove the now-resolved open question about the asset mechanism.
  - date: '2026-09-23T11:27:43.101Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T11:27:43.102Z
    summary: >-
      Remove the obsolete per-page-duplication risk, now that the design uses
      real shared assets.
  - date: '2026-09-23T11:27:26.138Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T11:27:26.138Z
    summary: >-
      Remove the now-wrong Non-Goal - a real shared build asset IS what's being
      built, using the template's existing mechanism.
  - date: '2026-09-23T11:27:07.430Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T11:27:07.435Z
    summary: >-
      Correct the toggle UI asset decision: use the IG template's existing
      shared-asset mechanism (project.css, fragment-pageend.html) instead of
      per-page inline duplication, per user correction - JS/CSS must be build
      assets, not repeated per page.
  - date: '2026-09-23T05:05:12.562Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T05:05:12.562Z
    summary: >-
      Add transform-specific risks and update the migration plan to sequence all
      three pieces of work.
  - date: '2026-09-23T05:04:40.966Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T05:04:40.966Z
    summary: >-
      Add Decisions covering the transform's operating model, verified
      group.source/target non-rename, library choice, and packaging.
  - date: '2026-09-23T05:04:20.829Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T05:04:20.833Z
    summary: >-
      Move genuinely-R6-shaped ConceptMap emission from Non-Goals to Goals, now
      that it's scoped back in as the r6-package-transform capability.
change_request: add-per-release-conceptmap-groups
document_type:
  - design
---
## Context

`ConverterImpl.store()` already groups a converted artifact's rows before writing FSH,
keyed by `row.fhirCodeSystem` in a `HashMap<String, Integer>` (`groups`) feeding parallel
`ArrayList<ArrayList<Row>>` (`rowGroups`) — this is how a Table-type map that covers more
than one target code system already ends up with more than one `group[N]` today. For
Datatype/Segment/Message maps, every row's `fhirCodeSystem` is blank, so this mechanism
always produces exactly one group for those types today.

`Row.versionTags` (a `Set<String>`, e.g. `{"F-R4", "F-R6"}`, empty for untagged/legacy
rows) already exists from Stage 3 of `add-fhir-r6-support`. `ConverterImpl.resolveRelease()`
already treats an empty tag set as implicitly `"F-R4"` — this design keeps that convention
rather than introducing a second one.

`*Converter.writeIntro()` (one per artifact type) already has each row's parsed
`versionTags` in hand when generating the HTML intro table; no new data needs to reach that
method, only new output from it.

See `proposal.md` for motivation and the confirmed `group.target`/`group.targetVersion`
values; see `specs/mapping-conversion/per-release-groups/spec.md` and
`specs/ig-generation/version-toggle-ui/spec.md` for the behavioral contract this design
implements.

## Goals / Non-Goals

**Goals:**
- Extend `store()`'s existing group-partitioning mechanism to also partition by FHIR
  release, without disturbing its existing code-system-based partitioning for Table-type
  maps that don't need release splitting.
- Reuse Stage 4a's existing per-row link resolution (`makeFhirLink`/`isFhirDataType`/
  `isResource`) unchanged — this design only changes *which group* a row's already-resolved
  content lands in, not how that content gets resolved.
- Make the toggle UI's underlying data (the combo-class) a pure function of a row's already-
  parsed tags, computed once at conversion time, not recomputed or stored elsewhere.

Also a goal, scoped back in during review (see proposal.md): a mechanical, content-blind,
post-build transform producing genuinely R6-shaped `ConceptMap` resources from the
already-built R4-shaped output, packaged and downloadable separately from the main IG.

Also a goal: the main build's own content is genuinely multi-version now (per-release
groups within a single build), which is a real modification to
`ig-publication/single-version-build`'s baseline requirement — not something this design
avoids touching. Only the toolchain-level declaration (`sushi-config.yaml`'s
`fhirVersion`) stays singular; see Decisions below.

**Non-Goals:**
- Detecting whether two releases' resolved content actually differs before deciding to
  split into two groups — per the proposal's resolved Open Question 1, the system always
  splits when release-partitioning applies; it never tries to deduplicate.
- Producing a fully NPM-package-conformant R6 package (matching everything the IG
  Publisher's own `output/package.tgz` does) — see the transform's packaging Decision
  below for the simpler starting point.
- Changing the toolchain-level FHIR release declaration itself (`sushi-config.yaml`'s
  `fhirVersion: 4.0.1`) — that stays as-is; what changes is what a single build's
  *content* is allowed to express, not what release the build/publish toolchain targets.

## Decisions

### `single-version-build`'s "single version" now means toolchain declaration, not content
Two different things were previously conflated under "the IG targets one FHIR release":
(1) what `sushi-config.yaml` declares and what core FHIR package SUSHI/the IG Publisher
validate against, and (2) what FHIR release(s) an individual generated resource's content
actually expresses. This design keeps (1) singular (still `fhirVersion: 4.0.1`, still one
IG Publisher run, still one core package loaded) but deliberately makes (2) plural for any
artifact whose rows are tagged for more than one release — that's the entire point of
per-release groups. `openspec/specs/ig-publication/single-version-build/spec.md`'s
baseline requirement conflated these two into one claim ("declared once for the whole IG
rather than per artifact or per page"); this change's delta splits them apart rather than
declaring the whole requirement void.

### Grouping key becomes `(target-system, release)`, not `target-system` alone
Extend `store()`'s grouping key from `row.fhirCodeSystem` alone to a composite of
`row.fhirCodeSystem` and a release tag. A row belongs to one group per release it's tagged
for (its `versionTags`, or `{"F-R4"}` if empty) — so a dual-tagged row is added to *two*
groups' row lists, not one. This is a direct extension of the existing `HashMap`-keyed
grouping, not a rewrite of it.

**Whether a target actually gets split by release at all** depends on its kind:
- Datatype/Segment/Message (structural) targets: **always** split by every release the
  artifact's rows are tagged for. The target is a `StructureDefinition`, and per the
  proposal's resolved decision, a `StructureDefinition`'s `targetVersion` is meaningful
  and differs by release regardless of whether any given row's content happens to differ.
- Table-type targets: split by release **only when the target code system is FHIR-defined**
  — a bare `http://hl7.org/fhir/{id}` canonical (e.g. `.../administrative-gender`).
  **Corrected during implementation** (this note originally, wrongly, described the check
  as matching `FHIR_BASE`/`FHIR_BASE_R6` - those are release-specific *documentation-page*
  bases, `https://hl7.org/fhir/R4/...`, a completely different URI shape from the bare
  canonicals real FHIR-owned code systems use; confirmed live against the generated
  corpus). `terminology.hl7.org`'s V2/V3 table mirrors are deliberately excluded too - they
  don't track FHIR release versions at all. External terminologies (SNOMED CT, LOINC,
  UCUM, etc.) are never split — single group, no `targetVersion`, exactly as today.

**Alternative considered:** detect whether a FHIR-defined code system's *value* actually
differs between R4 and R6 before deciding to split, to avoid emitting two identical Table
groups. Rejected for the same reason Open Question 1 rejected content-based deduplication
generally: it adds a real detection step for a purely cosmetic savings, and "always split
when it's meaningful to split" is simpler to reason about and implement than "split only
when it would matter this time."

### Unmatched rows join the sole real target's release-groups, not a separate bucket
Found by inspecting real generated output, not anticipated in the original design:
"unmatched" (a V2 code with no target at all - `row.fhirCodeSystem` blank) is a statement
relative to a specific (target system, release) pair, not a version-less fact - whether a
code is unmatched can itself differ between R4 and R6, if the target value set's
membership differs between releases. The original implementation routed blank-
`fhirCodeSystem` rows into their own separate, unsplit bucket (an artifact's `group[N]`
with no `target`/`targetVersion` at all), independent of the real target's release-split
groups - which meant "unmatched" was recorded against no identifiable release at all.

**Fixed**: when an artifact has *exactly one* real (non-blank) target slot across all its
rows, unmatched rows are folded into that slot's release-groups directly, using each row's
own release tag(s) exactly like matched rows - so "unmatched under R4" lands in the R4
group, "unmatched under R6" in the R6 group. When an artifact has *zero* real target slots
(everything unmatched) or *more than one* (rare - confirmed exactly one example in the real
corpus, `HL70443`/`ProviderRole`, which doesn't currently collide with release-splitting
either way), this substitution is deliberately skipped and unmatched rows keep the
original, separate unsplit bucket - the zero-slot case has nothing real to identify, and
the multi-slot case is ambiguous (which of several real targets does an unmatched row
"belong" to) without a concrete example to design against.

Verified via a real IG Publisher build: this eliminated all 12
`CONCEPTMAP_GROUP_TARGET_MISSING` warnings (a phantom, unversioned group's target being
absent) with no change to any other error/warning count - confirming the fix is precisely
scoped, not a side effect on the separately-tracked `CONCEPTMAP_GROUP_TARGET_CODE_INVALID`
validator limitation above.

### `group.target`/`group.targetVersion` construction differs by target kind
- **Structural targets:** `group.target = "http://hl7.org/fhir/StructureDefinition/" +
  targetName` (`targetName` is the field `ConverterImpl` already tracks — e.g.
  `MessageHeader`, `Quantity`). Same value in both the artifact's R4 and R6 groups — per
  the proposal's resolved Open Question 3, a release-driven change in structural *path*
  never changes what the artifact's declared target type *is*.
- **Table targets already carry a real code-system URI** in `group.target` today (e.g.
  `http://hl7.org/fhir/administrative-gender`) — that value is unchanged by this design.
  Only `group.targetVersion` is newly added, and only on the release-partitioned copies.
- `group.targetVersion` is always exactly `"4.0.1"` (R4 group) or `"6.0.0"` (R6 group),
  regardless of target kind.
- **Untagged/legacy rows** (no `Core Version` column populated) are treated as `"F-R4"` per
  `resolveRelease()`'s existing convention, which means every currently-existing structural
  `ConceptMap` gains a `group.targetVersion = "4.0.1"` it doesn't have today. This is a
  deliberate, broad, low-risk side effect: it makes today's implicit R4 assumption explicit
  in the output rather than leaving it unstated, consistent with treating "untagged" and
  "tagged F-R4" identically everywhere else in this codebase.

### Deterministic group ordering
Within one target's slot, emit the R4 group before any other release's group (R6 or an
Incubator Version name), matching `resolveRelease()`'s existing "R4 first" convention. For
Table-type artifacts whose existing code-system-based grouping produces more than one
target slot, release sub-groups are emitted within each target's existing position in
sequence (target A's R4 group, then target A's R6 group, then target B if unsplit, etc.) —
group index numbers shift accordingly, but this is purely a `group[N]` renumbering; nothing
about the existing code-system grouping order changes.

### A row's own resolved content is unchanged by which release-group it lands in
A row's `target.code`/`target.display`/etc. are literal values already fixed by
`Convertible.convert()` (Stage 3) and Stage 4a's link resolution — this design does not
recompute them per release. When a V2 concept's mapping genuinely differs by release, that
difference already exists today as **two separate physical CSV rows** (e.g. `OBR-13`'s
extension-based route vs. its native `CodeableReference` route, both currently tagged
`"F-R4, F-R6"`). Each such row is added to every group its own tags name, so a release's
group can end up with more than one element for the same source code when the source sheet
provides more than one answer — this mirrors the existing, already-tolerated shape of that
same scenario today (multiple numbered `element[N]` entries sharing one `.code` value), not
a new kind of structure.

### R6's documentation-link base is configurable and self-detecting, not a fixed constant
Added alongside the `CONCEPTMAP_GROUP_TARGET_CODE_INVALID` investigation above - related
in spirit (both concern R6 not being fully published yet) but a genuinely separate
mechanism: this is about `makeFhirLink()`'s human-readable documentation *links* in the
intro tables, not `group.target`/`group.targetVersion` in the actual `ConceptMap` resource
content (that value is a version-independent canonical and never contains an R6 base URL
at all). Resolved once per run and cached, in priority order: the `v2fhir.r6.base` system
property, if set (no network access - always wins outright); otherwise a live `GET` probe
of `https://hl7.org/fhir/R6/` (5s timeout; any non-`200` response *or* any exception -
offline, DNS failure, anything - falls back silently, never blocking or failing a build);
otherwise the versioned snapshot build (`https://hl7.org/fhir/6.0.0-snapshot1/`), which is
always available regardless of network reachability. This means the day R6 actually
publishes at a stable path, every documentation link updates automatically with no code
change - the probe just starts succeeding.

### Toggle UI: combo-class computed once at conversion time
Each `*Converter.writeIntro()` computes one combo-class string per row from
`bean.parseVersionTags()` — strip each tag's `"F-"` prefix (or use an Incubator Version
tag's name directly), then concatenate in a fixed priority order (`R4`, then `R6`, then any
other name alphabetically) so `"R4R6"` is always produced, never `"R6R4"`. This class is
emitted directly on the generated `<tr>`.

### Toggle UI: real shared build assets, using the IG template's existing mechanism
The toggle buttons' JS and CSS are genuine, single-copy build assets, not duplicated per
page. The HL7 IG Publisher template this project already uses has an existing, standard
mechanism for exactly this, confirmed by inspecting the built output and the `template/`
directory (not guessed):

- **CSS** goes directly into `template/content/assets/css/project.css` — this file
  already exists specifically as this template's project-customization point, and is
  already `<link>`-referenced on every generated page today (confirmed live in
  `output/ConceptMap-datatype-cwe-to-quantity.html`'s `<head>`, alongside the template's
  other stylesheets). No new reference needs adding — appending our rules to the existing
  file is enough.
- **JS** is a new file, `template/content/assets/js/version-toggle.js`, referenced by
  adding one `<script src="{{site.data.info.assets}}assets/js/version-toggle.js"></script>`
  line to `template/includes/fragment-pageend.html` — the exact same mechanism already
  used there for every other site-wide script (`jquery.js`, `window-hash.js`, etc.), which
  is confirmed included on every generated page, including the auto-generated `ConceptMap`
  instance pages the intro tables render on (not just hand-authored `pagecontent` pages).

This means no new build-pipeline plumbing is needed at all — both files are inside the
`template/` tree this project already ships and the IG Publisher already copies into
`output/assets/` on every build. The earlier per-page-inline-embedding idea in an earlier
draft of this design was wrong: it would have duplicated the same script/style block into
~270 generated files for no reason, when the template already provides exactly the
single-copy mechanism needed.

### `localStorage` key schema
One key per tag actually rendered anywhere, `v2fhir-show-<TAG>` (e.g. `v2fhir-show-R4`,
`v2fhir-show-R6`), value `"true"`/`"false"`. Global (not per-page) by design — the whole
point of persistence across navigation is that the same tag means the same thing on every
page it appears on.

### `r6-package-transform` operates on built JSON, not FSH source
Per the confirmed operating model: the transform runs *after* the IG Publisher, reading
the already-produced R4-shaped `ConceptMap` JSON resources from `output/`, not `Convert`'s
in-memory `Row` data (which no longer exists by that point in the build). This is a
genuinely separate process step, not a second code path inside `store()`.

### Verified: `group.source`/`group.target` are NOT renamed in R6
`add-fhir-r6-support`'s archived research flagged this as unverified. Checked live against
`https://hl7.org/fhir/6.0.0-snapshot1/conceptmap.html` for this design: R6's own
specification text states an element exists "for each concept or field in the
`sourceScope` value set or **`group.source`** code system" — confirming only the
*top-level* `ConceptMap.source[x]`/`target[x]` (today's `sourceUri`/`targetUri`) are renamed
to `sourceScope[x]`/`targetScope[x]`. `group.source`, `group.target`,
`group.element.code`, and `group.element.target.code` keep their R4 names unchanged. Only
`group.element.target.equivalence` (→ `relationship`) and
`group.element.target.dependsOn.property`/`.value` (→ `dependsOn.attribute`/`.valueString`,
against 3 fixed `ConceptMap.additionalAttribute` declarations) actually change shape,
exactly as `add-fhir-r6-support`'s research already concluded for those two.

### Transform implementation: a new class in this same Maven project, using a generic JSON library
Reuses this project's existing Java toolchain and build (`mvn package`) rather than
introducing a second language/runtime. A generic JSON tree library (Jackson databind is
the natural choice — needs the project's standard dependency-vetting pass, per
`CLAUDE.md`, before actually being added) is sufficient: the rewrite rules are few, fixed,
and mechanical, so full HAPI FHIR structure classes (with their own validation and much
larger dependency footprint) aren't needed for this narrow a transform.

**Alternative considered:** a standalone script (Python, jq) operating directly on the
JSON. Rejected for consistency — this project has exactly one build/toolchain today, and
a second language would mean a second thing to keep working, for no real benefit here.

### Which groups make it into the R6 package
A `ConceptMap`'s groups are filtered before the schema rewrite: a group whose
`group.targetVersion` is explicitly `"4.0.1"` is dropped (it's R4-only content, out of
place in a genuinely R6 resource); every other group — `targetVersion = "6.0.0"`, or no
`targetVersion` at all (Table-type groups targeting an external terminology, unaffected by
release per `mapping-conversion/per-release-groups`) — is kept and rewritten. A
`ConceptMap` left with zero groups after filtering (every group was R4-only) is excluded
from the R6 package entirely rather than emitted empty.

### Packaging: a plain archive of the transformed resources, not a full FHIR NPM package
The R6 package is a `.zip`/`.tgz` of the transformed `ConceptMap` JSON files, linked from
`input/pagecontent/index.md` (this IG's landing page — confirmed the actual file). This is
deliberately simpler than replicating everything the IG Publisher's own
`output/package.tgz` does (a full FHIR NPM package with its own manifest, dependency
declarations, etc.) — sufficient for "download the R6-shaped resources," not intended to
be `npm install`-able as a proper FHIR package. Upgrading to a full NPM package later is a
pure packaging-format change with no effect on the transform logic itself.

## Risks / Trade-offs

- **Renumbering `group[N]` indices** for existing Table-type maps that already have
  multiple code-system groups → downstream tooling that references a specific numeric
  `group[N]` index (rather than checking `group.target`) could break. Mitigation: this is
  the same class of risk `add-fhir-r6-support`'s proposal already flagged for consumers that
  only read `group[0]`; document it the same way for whoever reviews/merges this.
- **Untagged rows retroactively gaining `group.targetVersion = "4.0.1"`** → every existing
  structural `ConceptMap`'s FSH output changes, even where nothing about the mapping itself
  changed. Mitigation: this is intentional (see Decisions); flagged here so it isn't mistaken
  for an unintended regression when reviewing the diff.
- **The IG Publisher's current validator treats a real `group.target` URI as a strict
  terminology binding, breaking every structural mapping element.** Confirmed via a real
  build after implementing Task Group 1: setting `group.target` to a `StructureDefinition`
  canonical (rather than leaving it unset, as before this change) makes the validator try
  to check every `target.code` value against it as if it were a genuine `CodeSystem` -
  which fails for every structural element, since `target.code` values are FHIRPath-style
  element paths (`coding[1].code`, `extension[1].url`), not codes in any code system.
  Observed: 2050 of 2061 total `qa.html` errors, all `CONCEPTMAP_GROUP_TARGET_CODE_INVALID`
  (plus smaller counts of the `_DISPLAY_INVALID`/`SOURCE_*` variants), e.g. *"The target
  code 'coding[1].code' is not valid in the code system
  http://hl7.org/fhir/StructureDefinition/CodeableConcept|4.0.1"*. **This is a validator
  bug, not a defect in this design or its implementation** - per direct discussion, the
  fix belongs in the FHIR IG Publisher/validator itself (likely Gino Canessa's area), not
  as a workaround in this project's code. The `group.target`/`targetVersion` emission
  stays exactly as designed; the elevated local error count is expected until the upstream
  validator is fixed, and should not be mistaken for a regression when reviewing future
  build results. Task 1.6's verification criteria account for this (see tasks.md).
- **A `ConceptMap` whose only groups are R4-only gets silently excluded from the R6
  package** (see "Which groups make it into the R6 package") → someone browsing the R6
  package alone could miss that an artifact exists at all, since it's simply absent rather
  than present-but-empty. Mitigation: this is the correct behavior (an R6 package
  shouldn't contain empty resources), but worth documenting explicitly wherever the R6
  package's own contents are described, so "missing" reads as "not yet R6-relevant," not
  "broken."
- **This local environment's IG Publisher run already fails to produce `output/package.tgz`**
  (`Error generating combined package ... The system cannot find the file specified`,
  observed during this change's own verification builds) — a pre-existing, unrelated local
  toolchain issue (unconfirmed cause; not introduced by this change). Mitigation: verify
  the R6 transform against a environment where the main package step actually succeeds
  (e.g. CI) before concluding the transform itself works end-to-end locally.

## Migration Plan

No runtime/deployed system to migrate — this is build tooling, same as
`add-fhir-r6-support`. Land in three independently-verifiable steps: (1) the emission
change (`ConverterImpl.store()` grouping) — confirm the full corpus still converts and
publishes cleanly; (2) the toggle UI on top of that; (3) the `r6-package-transform` tool,
verified against (1)'s already-confirmed-good build output before wiring the main IG
page's download link to it. Rollback is a normal `git revert` per step if that step's own
verification fails.

## Open Questions

1. **Incubator Version tag string format** is still unconfirmed — no real sample sheet has
   a populated value yet (same gap `add-fhir-r6-support` already flagged). The combo-class
   and grouping mechanisms are built to accept whatever tag string arrives without special-
   casing, so this doesn't block implementing the R4/R6 case; it only blocks fully
   exercising the Incubator Version path until a real sample exists.
