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
updated: []
change_request: add-per-release-conceptmap-groups
document_type:
  - tasks
---
## 1. Per-release `ConceptMap.group` partitioning

- [ ] 1.1 Extend `ConverterImpl.store()`'s grouping key from `row.fhirCodeSystem` alone to
  `(target, release)`: a row is added to one group per release in its own `versionTags`
  (or `{"F-R4"}` if empty, matching `resolveRelease()`'s existing convention) — not one
  group overall.
- [ ] 1.2 Implement the "does this target get split by release at all" check: always split
  structural (Datatype/Segment/Message) targets; for Table-type targets, split only when
  `row.fhirCodeSystem` is FHIR-defined (matches `FHIR_BASE`/`FHIR_BASE_R6`'s prefix, or
  `FHIR_TERM + "CodeSystem/v2-"`/`"v3-"`), never for external terminologies.
- [ ] 1.3 Construct `group.target`/`group.targetVersion` per the design: structural targets
  get `group.target = "http://hl7.org/fhir/StructureDefinition/" + targetName` (same value
  in both releases' groups) plus `group.targetVersion = "4.0.1"`/`"6.0.0"`; Table targets
  keep their existing real `group.target` code-system URI unchanged and only gain
  `group.targetVersion` on the release-partitioned copies.
- [ ] 1.4 Deterministic group ordering: emit the R4 group before any other release's group
  within each target's slot, preserving today's existing code-system-based group ordering
  for Table-type artifacts with multiple targets.
- [ ] 1.5 Verify against the full corpus: full clean reconvert (`rm -rf input/fsh output
  fsh-generated` preserving `Extensions.fsh`/`codesystems/ProvenanceActivityTypeV2ToFHIRCS.fsh`,
  then reconvert) succeeds with no new errors; spot-check the `OBR[ServiceRequest]`
  `CodeableReference` row produces two groups (R4 → the extension-based path,
  R6 → `CodeableReference`) with the correct `group.target`/`targetVersion` on each; spot-
  check an untagged/legacy artifact now carries `group.targetVersion = "4.0.1"` as expected.
- [ ] 1.6 Run the full SUSHI + IG Publisher build; confirm the `qa.html` error count matches
  or improves on the last known-good baseline, with every diff traceable to an intended
  per-release-group change (per design.md's Risks).
- [ ] 1.7 Update `CLAUDE.md`'s Java source map / R4-R6 status section to describe the new
  per-release-group emission model, so a future reader doesn't find the old "single group,
  version-aware links only" description still describing current behavior.

## 2. Version-toggle UI on generated intro tables

- [ ] 2.1 Compute one combo-class string per row in each `*Converter.writeIntro()` from
  `bean.parseVersionTags()` — strip each tag's `"F-"` prefix (or use an Incubator Version
  tag's name directly), concatenate in fixed priority order (`R4`, then `R6`, then any
  other name alphabetically), and emit it as the generated `<tr>`'s class.
- [ ] 2.2 Add the toggle buttons' CSS directly to `template/content/assets/css/project.css`
  (already linked on every generated page — no new reference needed).
- [ ] 2.3 Add `template/content/assets/js/version-toggle.js` implementing: per-button
  click handlers, `localStorage` read/write (`v2fhir-show-<TAG>` keys), and combo-class
  `display` recompute (a combo-class's visibility is the OR of its constituent tags'
  current button states).
- [ ] 2.4 Implement the "never all-disabled" guarantee from the spec: on a two-control
  page, disabling the last enabled control swaps which one is active instead of reaching
  zero; default state (no saved preference yet) starts every control enabled.
- [ ] 2.5 Add one `<script src="{{site.data.info.assets}}assets/js/version-toggle.js">`
  line to `template/includes/fragment-pageend.html`, matching the existing pattern used
  there for every other site-wide script.
- [ ] 2.6 Generate the toggle buttons themselves (one per release/incubator tag actually
  present among a page's rows) somewhere in each `writeIntro()`'s output, scoped per page,
  centered horizontally above the table via Bootstrap flex utilities.
- [ ] 2.7 Verify in a real browser against a real built page with both R4- and R6-tagged
  rows (e.g. `OBR[ServiceRequest]`'s intro table): buttons render correctly scoped to that
  page's tags, OR-semantics visibility works, the never-all-disabled swap behaves as
  specified, and toggling on one page and navigating to another page with the same tag
  preserves the choice via `localStorage`.
- [ ] 2.8 Document the toggle mechanism (combo-class scheme, `localStorage` key schema) in
  `mappings/README.md` or `CLAUDE.md`, alongside the existing "Dual-layout CSV parsing"
  documentation this change builds on.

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
