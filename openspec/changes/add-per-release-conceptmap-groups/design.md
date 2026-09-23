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
updated: []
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

**Non-Goals:**
- Emitting a genuinely R6-shaped `ConceptMap` (`relationship`, `dependsOn.attribute`,
  `sourceScope[x]`/`targetScope[x]`) — still out of scope, per `add-fhir-r6-support`'s
  original deferral, unaffected by this change.
- Detecting whether two releases' resolved content actually differs before deciding to
  split into two groups — per the proposal's resolved Open Question 1, the system always
  splits when release-partitioning applies; it never tries to deduplicate.
- A general, IG-wide shared static-asset pipeline for the toggle UI's JS/CSS — see
  Decisions below for the chosen, simpler approach.

## Decisions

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
  (starts with `FHIR_BASE`/`FHIR_BASE_R6`'s prefix, i.e. `http://hl7.org/fhir/`, or
  `FHIR_TERM + "CodeSystem/v2-"`/`"v3-"`, i.e. HL7-owned V2/V3 terminology mirrors).
  External terminologies (SNOMED CT via `KNOWN_CODESYSTEM_URLS`, LOINC, UCUM, and any other
  code system that isn't FHIR/HL7-owned) are never split — single group, no
  `targetVersion`, exactly as today. This is a simple prefix check, not a full registry
  lookup; it reuses constants (`FHIR_BASE`, `FHIR_BASE_R6`, `FHIR_TERM`) already defined in
  `ConverterImpl`.

**Alternative considered:** detect whether a FHIR-defined code system's *value* actually
differs between R4 and R6 before deciding to split, to avoid emitting two identical Table
groups. Rejected for the same reason Open Question 1 rejected content-based deduplication
generally: it adds a real detection step for a purely cosmetic savings, and "always split
when it's meaningful to split" is simpler to reason about and implement than "split only
when it would matter this time."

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

### Toggle UI: combo-class computed once at conversion time
Each `*Converter.writeIntro()` computes one combo-class string per row from
`bean.parseVersionTags()` — strip each tag's `"F-"` prefix (or use an Incubator Version
tag's name directly), then concatenate in a fixed priority order (`R4`, then `R6`, then any
other name alphabetically) so `"R4R6"` is always produced, never `"R6R4"`. This class is
emitted directly on the generated `<tr>`.

### Toggle UI: shared script embedded per-page, not a single external asset
The toggle buttons' JS (button click handlers, `localStorage` read/write, `display`
recompute for combo-classes) and minimal CSS are embedded directly in each generated
intro-table fragment (`introWriter`'s output), the same way today's intro tables already
emit raw HTML directly. **Alternative considered:** a single external `.js`/`.css` file
referenced from every page. Rejected for this change: this project's `input/` tree has no
existing static-asset pipeline to extend (confirmed — no `.js`/`.css` files anywhere under
`input/` today), and researching/introducing one is a bigger, separate concern from the
toggle behavior itself. Per-page embedding is mildly repetitive (~270 files) but requires
no new build-pipeline plumbing and is easy to migrate to a shared asset later without any
behavior change, if the duplication becomes a real maintenance problem.

### `localStorage` key schema
One key per tag actually rendered anywhere, `v2fhir-show-<TAG>` (e.g. `v2fhir-show-R4`,
`v2fhir-show-R6`), value `"true"`/`"false"`. Global (not per-page) by design — the whole
point of persistence across navigation is that the same tag means the same thing on every
page it appears on.

## Risks / Trade-offs

- **Renumbering `group[N]` indices** for existing Table-type maps that already have
  multiple code-system groups → downstream tooling that references a specific numeric
  `group[N]` index (rather than checking `group.target`) could break. Mitigation: this is
  the same class of risk `add-fhir-r6-support`'s proposal already flagged for consumers that
  only read `group[0]`; document it the same way for whoever reviews/merges this.
- **Per-page inline JS/CSS duplication** (~270 files) → larger generated-file diffs and
  minor page-weight overhead. Mitigation: accepted for this change; migrating to a shared
  asset later is a pure refactor with no behavior change if it becomes a real problem.
- **Untagged rows retroactively gaining `group.targetVersion = "4.0.1"`** → every existing
  structural `ConceptMap`'s FSH output changes, even where nothing about the mapping itself
  changed. Mitigation: this is intentional (see Decisions); flagged here so it isn't mistaken
  for an unintended regression when reviewing the diff.

## Migration Plan

No runtime/deployed system to migrate — this is build tooling, same as
`add-fhir-r6-support`. Land the emission change (`ConverterImpl.store()` grouping) and the
toggle UI change independently verifiable: confirm the full corpus still converts and
publishes cleanly after the grouping change alone, before adding the toggle UI on top.
Rollback is a normal `git revert` if either step's build verification fails.

## Open Questions

1. **Incubator Version tag string format** is still unconfirmed — no real sample sheet has
   a populated value yet (same gap `add-fhir-r6-support` already flagged). The combo-class
   and grouping mechanisms are built to accept whatever tag string arrives without special-
   casing, so this doesn't block implementing the R4/R6 case; it only blocks fully
   exercising the Incubator Version path until a real sample exists.
2. **Per-page inline vs. shared external JS/CSS asset** — the per-page-embedding decision
   above is deliberately the simpler starting point; whether this project's IG template
   supports a cleaner shared-asset inclusion mechanism is worth a short follow-up look if
   the duplication proves annoying in practice, but doesn't change any observable behavior
   either way.
