---
schema_version: '1.0'
created:
  date: '2026-09-23T01:11:35.574Z'
  user: boonek
  agent:
    name: claude-code
    version: '1.0'
  llm:
    name: claude-sonnet-5
    version: '1.0'
  prompt_uri: 'prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T01:11:35.577Z'
  summary: >-
    Proposal for per-release ConceptMap groups and a Bootstrap version-toggle
    UI, following customer review of add-fhir-r6-support's deferred single-group
    approach.
updated:
  - date: '2026-09-23T11:39:54.143Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T11:39:54.148Z
    summary: >-
      Correct: the main build itself is genuinely multi-version now via
      per-release groups, not just an untouched single-version build alongside a
      separate transform.
  - date: '2026-09-23T11:28:22.042Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T11:28:22.043Z
    summary: >-
      Fix the now-resolved asset-location TBD and the now-stale not-yet-archived
      reference.
  - date: '2026-09-23T05:05:24.491Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T05:05:24.492Z
    summary: >-
      Resolve Open Question 6 now that design.md's Decisions settle the
      transform's implementation specifics.
  - date: '2026-09-23T04:43:14.342Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T04:43:14.343Z
    summary: >-
      Add a new open question for the r6-package-transform's implementation
      specifics.
  - date: '2026-09-23T04:43:05.685Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T04:43:05.687Z
    summary: >-
      Add impact bullets for the new post-build transform tool, its packaging,
      and the main-page download link.
  - date: '2026-09-23T04:42:54.725Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T04:42:54.725Z
    summary: Add the r6-package-transform capability.
  - date: '2026-09-23T04:42:46.817Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T04:42:46.818Z
    summary: Add the post-build transform bullet to What Changes.
  - date: '2026-09-23T04:42:36.539Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T04:42:36.541Z
    summary: >-
      Scope the automated post-build R4->R6 mechanical transform and
      separate-package download back into this change, per user discussion.
  - date: '2026-09-23T03:56:17.400Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T03:56:17.401Z
    summary: >-
      Fix stale note claiming the attribute mechanism is still an open design.md
      decision.
  - date: '2026-09-23T03:56:11.501Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T03:56:11.501Z
    summary: Fix stale flat group.target value still present in What Changes bullet.
  - date: '2026-09-23T03:55:49.313Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T03:55:49.313Z
    summary: >-
      Correct the Table-type bullet now that Open Question 2 resolved to 'yes,
      when the target is a FHIR-defined code system'.
  - date: '2026-09-23T03:55:38.422Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T03:55:38.422Z
    summary: >-
      Resolve all five open questions per user discussion, matching the archived
      change's strikethrough convention for resolved items.
  - date: '2026-09-23T03:55:12.709Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T03:55:12.709Z
    summary: Add localStorage persistence as a stated requirement for the toggle UI.
  - date: '2026-09-23T03:55:03.367Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T03:55:03.370Z
    summary: >-
      Correct group.target to a per-type StructureDefinition canonical per
      Gino's terminology-of-models point, and resolve the five open questions
      per user discussion.
change_request: add-per-release-conceptmap-groups
document_type:
  - proposal
---
## Why

`add-fhir-r6-support` (complete, on this same branch, not yet merged) deliberately deferred
a genuinely R6-shaped `ConceptMap` emitter, and shipped a narrower interim step instead: the
existing single-group, R4-shaped `ConceptMap` output stays exactly as it was, but link
resolution became version-aware per row, so an R6-tagged row's *link* correctly points at R6
documentation instead of a hardcoded R4 page. When a row's answer differs between releases
(the `CodeableReference` case found during that change's own verification), that mechanism
picks **one** release's answer — the row's primary tag, falling back to the other only if
the primary doesn't resolve — and emits a single link. That was a deliberate, small, "let's
see the shape of what we produce" step, not a final design.

Having seen that output, the customer wants something different: **both** releases' answers
present at once, distinguishable, not a fallback-resolved single answer. This is normal
agile revision, not a correction of a mistake — the prior change explicitly scoped a
genuinely multi-release emitter as future work, and now that "future" has arrived.

**Key design decision, confirmed in discussion:** `ConceptMap.group.source`/`group.target`
are typed as `uri`, and FHIR's own `ConceptMap` spec doesn't require them to reference a
registered terminology `CodeSystem` — UCUM (an open-ended, generative code system) is a real
precedent for treating a fixed-grammar, unbounded set of "codes" as a valid code system.
Under that view, "FHIRPath-shaped structural paths against a specific FHIR release's model"
is itself a valid target code system per release — R4 and R6 are different grammars (not
just different code sets in the same grammar; see `ServiceRequest.supportingInfo` vs.
`valueCodeableReference` restructuring found during the prior change's own verification).
**Revised during review** (see Open Question 3's resolution below): `group.target` is not
one flat system shared by every artifact. Per a TSC/FMG expert's (Gino Canessa's) point —
citation pending, direction confirmed — each target FHIR Resource/Data Type's own
`StructureDefinition` is itself the terminology: `group.target =
"http://hl7.org/fhir/StructureDefinition/{TypeName}"`, where `{TypeName}` is whichever FHIR
type the artifact is nominally about (already encoded in today's filenames, e.g.
`ServiceRequest` for `Segment OBR to ServiceRequest.fsh`) — the same for both the R4 and R6
groups within one file, since a release-driven change in structural *path* (e.g. an
extension route under R4 vs. a native `CodeableReference`-typed route under R6) doesn't
change what the artifact's target model *is*, only how you reach it. `group.targetVersion =
"4.0.1"` for the R4 group, `"6.0.0"` for the R6 group, disambiguating which release's shape
of that `StructureDefinition` applies.

Because `group.target`/`group.targetVersion` apply to an entire `group`, not per-element,
this **forces** one group per FHIR release whenever a V2 concept's mapping differs between
releases — a single group cannot carry both a `4.0.1`-shaped answer and a `6.0.0`-shaped
answer for the same element. This is *not* a reopening of the genuinely-R6-shaped-`ConceptMap`
question that `add-fhir-r6-support` deferred: the `ConceptMap` resource itself stays fully
R4-shaped (`equivalence`, not `relationship`; `dependsOn.property`, not `dependsOn.attribute`;
no `sourceScope[x]`/`targetScope[x]`). Only the *number of groups* changes — one R4-declared
`ConceptMap` resource can perfectly legally carry multiple `group`s, each describing a
mapping to a different target system/version. That distinction is what keeps this change
inside `sushi-config.yaml`'s existing single `fhirVersion: 4.0.1` declaration, consistent
with the Stage 4b spike's finding (the IG Publisher doesn't validate `group.target`/
`group.element.target.code` against the loaded core package at all).

**Scoped back in during review:** `add-fhir-r6-support`'s proposal deferred emitting a
genuinely R6-shaped `ConceptMap` (`relationship` instead of `equivalence`,
`dependsOn.attribute`+`additionalAttribute` instead of `dependsOn.property`,
`sourceScope[x]`/`targetScope[x]` instead of `source`/`target`) as separate future work,
reasoning that it would force every existing consumer of today's R4-shaped output to
change their parsing before they're ready to. That reasoning holds — but it turns out the
per-release-group mechanism above is the key piece that makes emitting a genuinely
R6-shaped resource *safe* to do *without* touching existing consumers at all: once a V2
concept's R4-vs-R6 divergence is already resolved into separate groups inside the R4-shaped
resource (as above), a **mechanical, content-blind, post-build transform** — running after
the IG Publisher, operating on the already-produced R4-shaped `ConceptMap` resources, not
on FSH source — can rewrite each resource into a genuinely R6-shaped one using the
`add-fhir-r6-support` archived design's already-researched rewrite rules (a 2-value
`equivalence`→`relationship` lookup; `dependsOn.property`→`dependsOn.attribute` against 3
fixed `additionalAttribute` declarations; `source`/`target`→`sourceScope[x]`/
`targetScope[x]`) without ever needing to know *why* any group's content is what it is.
The divergence-handling work already happened at generation time; the transform only needs
to translate schema, never content. The transformed R6 resources are packaged separately
and linked from the main IG page as a distinct download — existing consumers who read the
published R4-shaped IG see no change at all; a consumer who wants genuinely R6-native
resources downloads the separate package instead.

Alongside the emission change, the customer wants the generated intro tables (the
human-readable HTML reproduction of each artifact's source spreadsheet, currently emitted
by each `*Converter.writeIntro()`) to let a reader control which release(s)' rows are
visible — Bootstrap-styled toggle buttons for R4, R6, and any Incubator Version name present
on that specific page (e.g. an OO- or PH-incubator-tagged row), shown only when that page
actually has rows tagged with them.

## What Changes

- **Per-artifact conversion (`ConverterImpl`/`*Converter` `store()`/`writeHeader()`/
  `addConstraints()`):** partition each artifact's rows into one `group` per resolved FHIR
  release instead of one `group` with a single fallback-resolved answer per element. Each
  group gets `group.target = "http://hl7.org/fhir/StructureDefinition/{TypeName}"` (the
  artifact's own consistent target type, the same across both groups) and
  `group.targetVersion = "4.0.1"` or `"6.0.0"`. A row tagged for only one release
  contributes to only that release's group; a
  row tagged for both contributes to both groups (see Open Questions below for what happens
  when its resolved content is identical in both).
- **Table-type `ConceptMap`s already use `group.source`/`group.target`** for their existing,
  real meaning (a V2/FHIR *terminology* `CodeSystem` URI pair, e.g.
  `http://terminology.hl7.org/CodeSystem/v2-0001` → `http://hl7.org/fhir/administrative-gender`).
  That meaning is unrelated to and unaffected by the new per-release-group mechanism.
  However, Table maps whose target is a FHIR-*defined* code system (a shrinking category —
  most target external terminologies like SNOMED/LOINC/UCUM, which carry no FHIR-release
  versioning at all) do need release-partitioned groups when that FHIR-defined code system's
  `targetVersion` differs between R4 and R6, following the same "one group per applicable
  release" shape as the structural (Datatype/Segment/Message) maps.
- **Intro-table HTML (`writeIntro()` in each `*Converter`):** add the combo-class attribute
  (resolved below — `class="R4"`/`"R6"`/`"R4R6"`, one literal token) to every `<tr>`,
  derived from that row's already-parsed `versionTags` (Core Version) and any Incubator
  Version tag.
- **New shared toggle-button UI**, rendered on any intro-table page, Bootstrap-styled,
  centered horizontally above the table, showing one button per release/incubator-name
  actually present among that page's rows. Each row's `<tr>` gets exactly one *combined*
  class computed at conversion time from its full tag set (`R4`, `R6`, or `R4R6` — never
  two separate class tokens), so a shared JS helper can drive OR semantics correctly:
  toggling a single-tag button sets that tag's class's `display` directly, while a
  combined class's `display` is recomputed as the OR of its constituent tags' current
  button states.
- **Toggle state persists across page navigation via `localStorage`** — no frames, no
  server round-trip. Each button click writes its on/off state under a stable key (e.g.
  `v2fhir-show-R6`); a small shared script, included on every intro-table page, reads it
  back and applies the saved state on load.
- **New: an automated, post-build mechanical transform** producing a genuinely R6-shaped
  `ConceptMap` package from the already-built R4-shaped output, reusing
  `add-fhir-r6-support`'s archived rewrite-rule research. Runs after the IG Publisher, not
  as part of `Convert`/SUSHI. Packaged separately from the main IG build and linked from
  the main IG page as a distinct download, rather than being merged into the same
  published pages as the R4-shaped output.

## Capabilities

### New Capabilities
- `mapping-conversion/per-release-groups`: partitioning a converted artifact's elements
  into one `ConceptMap.group` per FHIR release the artifact's rows are tagged for, each
  carrying its own `group.target`/`group.targetVersion`, instead of one group with a single
  fallback-resolved element per row.
- `ig-generation/version-toggle-ui`: Bootstrap-styled, JS-driven show/hide controls on
  generated intro-table pages, letting a reader filter visible rows by FHIR release or
  Incubator Version tag, scoped per page to only the tags actually present on it.
- `ig-publication/r6-package-transform`: an automated, post-build, content-blind schema
  transform producing genuinely R6-shaped `ConceptMap` resources from the already-built
  R4-shaped output, packaged separately and linked from the main IG page.

### Modified Capabilities
- `ig-publication/single-version-build`: **the main build itself is genuinely
  multi-version now, not single-version with a separate transform bolted on.** The
  toolchain-level declaration (`sushi-config.yaml`'s `fhirVersion`) stays singular — the IG
  Publisher/SUSHI still validate against one core package — but the baseline requirement's
  claim that a FHIR release is "declared once for the whole IG rather than per artifact or
  per page" is no longer accurate: per-release groups make per-artifact (indeed per-group)
  release targeting exactly what a single build now does, by design. The `r6-package-
  transform` capability above is a separate, additional output layered on top of this
  already-multi-version build, not a workaround for keeping the build itself single-
  version.
- `mapping-conversion/link-resolution`: `add-fhir-r6-support` made this resolve one
  release's answer per element (primary tag, falling back to the other if unresolvable).
  This change replaces that single-answer-per-element behavior with per-release-group
  partitioning — every tagged release gets its own group and its own resolved answer,
  not a fallback chain that picks one.

## Impact

- `src/main/java/org/hl7/v2tofhir/ConverterImpl.java` — `store()`, `writeHeader()`, and
  `addConstraints()` currently emit exactly one `group[0]` per artifact; restructuring to
  emit one group per resolved release is a real change to this code's control flow, not a
  parameter tweak like Stage 4's link-resolution change was.
- `src/main/java/org/hl7/v2tofhir/{Message,Segment,Datatype,ConceptMap}Converter.java` —
  each `writeIntro()` needs to emit the new per-row version-tag attribute on generated
  `<tr>` elements.
- The toggle buttons' JS/CSS are real, single-copy shared build assets, not per-page
  content — see design.md for the confirmed location within this IG's existing template
  asset mechanism (`template/content/assets/`).
- `openspec/specs/mapping-conversion/link-resolution/spec.md` — this change's delta
  builds on `add-fhir-r6-support`'s behavior, now folded into that baseline file (that
  change was archived during this change's review).
- Consumers of the published IG's `ConceptMap` resources gain additional `group`s on
  artifacts with release-differentiated content; a consumer that only ever read `group[0]`
  today would need to start iterating all groups to see R6 content — worth calling out
  explicitly to whoever reviews/merges this, even though it's not this project's problem to
  fix in downstream tooling.
- **New: a post-build transform tool** (language/runtime TBD in design.md) that reads the
  built R4-shaped `ConceptMap` JSON/XML from `output/`, applies the mechanical R4→R6
  rewrite rules, and writes the result to a new, separately-packaged location — not part of
  `output/`'s published IG pages.
- **Release/build process** (`build.bat`, `.github/workflows/*`, `_genonce.bat`'s
  invocation) needs a new step to run this transform after the IG Publisher completes, and
  a packaging step (zip or similar) for the transformed R6 resources.
- **The main IG page** (this IG's landing/index content, likely `input/pagecontent/index.md`
  or equivalent) needs a new download link to the separately-packaged R6 resources.

## Open Questions Carried Into design.md

1. ~~**Duplicate-content groups:** when a row is tagged for both releases and its resolved
   target is identical either way, does it still get emitted into two groups, or
   deduplicated somehow?~~ **Resolved:** always two groups, no dedup — even when the
   resolved content happens to be identical, each group is valid for exactly one target
   model, and that's true regardless of whether the content coincides.
2. ~~**Table-type target code systems by release:** do any V2-table-to-FHIR-ValueSet/CodeSystem
   mappings actually have a different target system between R4 and R6?~~ **Resolved:** yes,
   for the (shrinking) set of Table maps whose target is a FHIR-*defined* code system —
   those get the same per-release-group treatment, differing in `group.targetVersion`.
   External terminologies (SNOMED, LOINC, UCUM, etc.) carry no FHIR-release versioning at
   all and are unaffected; most Table maps fall in this unaffected category, and that
   fraction is expected to keep shrinking.
3. ~~**`group.target` per-file consistency across releases:** does a release-driven change
   in structural *path* (e.g. `CodeableReference` as R6's native type for something R4
   reaches via an extension) mean the R4 and R6 groups within one file can have different
   `group.target` values?~~ **Resolved: no.** The artifact's target model is what the file
   is about (`ServiceRequest`, in the running example) regardless of which release's path
   reaches it. A V2-datatype-to-`CodeableReference` mapping is its *own*, separate
   datatype-level `ConceptMap` (the same way `Datatype CWE to CodeableConcept.fsh` and
   `Datatype CWE to Quantity.fsh` are already separate files today) — most mappings that
   target `CodeableConcept` under R4 will likely just take `CodeableReference`'s
   `CodeableConcept`-shaped simplification under R6, rather than needing a distinct
   datatype path at all. `group.target` stays the file's own consistent target across both
   its R4 and R6 groups.
4. ~~**Toggle-button placement and page scope**~~ **Resolved:** horizontally centered above
   the table (Bootstrap flex utilities handle this directly); which buttons a page shows is
   generated per-page from that page's own rows' parsed tags — never a fixed, IG-wide set.
   State persists across page navigation via `localStorage` (see "What Changes") — no
   frames needed.
5. ~~**Version-tag attribute mechanism on `<tr>`**~~ **Resolved:** CSS combo-class list,
   computed once per row at conversion time as the exact combination of tags that row is
   valid under (`R4`, `R6`, or `R4R6` as one literal class name — never two separate class
   tokens on the same element). For N simultaneously-tagged versions this yields 2ᴺ−1
   possible combo-classes in general, but in practice every real page needs at most 3: a
   `ConceptMap` targets R4 plus *at most one* of {R6, a single Incubator Version name} —
   never R6 and an incubator simultaneously for the same artifact — so the combinatorial
   mechanism is designed for general N but never exercised past N=2 in this edition.

6. ~~**`r6-package-transform` implementation specifics**~~ **Resolved in design.md:** a new
   Java class in this same Maven project (not a standalone script), using a generic JSON
   library rather than full HAPI FHIR structures, operating on built `output/` JSON rather
   than `Convert`'s in-memory data (the transform runs after, and separately from, FSH
   generation); a plain `.zip`/`.tgz` archive rather than a full FHIR NPM package; linked
   from `input/pagecontent/index.md`, this IG's confirmed landing page. Also resolved
   during design: `group.source`/`group.target` are confirmed NOT renamed in R6 (verified
   live against the 6.0.0-snapshot1 spec text), settling what `add-fhir-r6-support`'s
   archived research had flagged as unverified.

**Still open, not carried further into design.md — pending external input:** the exact
`http://hl7.org/fhir/StructureDefinition/{TypeName}` citation from Gino Canessa/TSC-FMG
establishing that a target FHIR type's own `StructureDefinition` is properly treated as a
terminology for `ConceptMap.group.target` purposes. The *direction* is confirmed and design
work proceeds on that basis; the citation itself is a documentation/rationale addition, not
a blocker to implementation.
