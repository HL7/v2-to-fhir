---
schema_version: '1.0'
created:
  date: '2026-09-23T04:43:37.277Z'
  user: boonek
  agent:
    name: claude-code
    version: '1.0'
  llm:
    name: claude-sonnet-5
    version: '1.0'
  prompt_uri: 'prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T04:43:37.278Z'
  summary: >-
    New capability spec: automated post-build mechanical transform of R4-shaped
    ConceptMaps into genuinely R6-shaped ones, packaged and linked separately.
updated: []
change_request: add-per-release-conceptmap-groups
document_type:
  - spec
---
## Purpose

Produces genuinely R6-shaped `ConceptMap` resources from the already-published R4-shaped
output, without requiring any existing consumer of the R4-shaped IG to change how they read
it, and without duplicating mapping content across two differently-shaped, simultaneously-
published resource sets.

## ADDED Requirements

### Requirement: Transform runs after publication, against built output
The system SHALL derive R6-shaped `ConceptMap` resources from the already-built R4-shaped
`ConceptMap` resources produced by the IG Publisher, rather than from FSH source, and
SHALL run this derivation after the IG Publisher completes rather than as part of
generating or compiling FSH.

#### Scenario: Transform follows a completed build
- **WHEN** the IG Publisher finishes producing the R4-shaped `ConceptMap` resources for a
  build
- **THEN** the transform reads those already-produced resources as its input, and does not
  re-run or depend on re-running `Convert` or SUSHI

### Requirement: Transform is schema-only and content-blind
The system SHALL rewrite each R4-shaped `ConceptMap` into R6's structural shape (its
`equivalence`, `dependsOn.property`, and `source`/`target` value-set references become
R6's `relationship`, `dependsOn.attribute`, and `sourceScope[x]`/`targetScope[x]`) using
fixed, deterministic rewrite rules, and SHALL NOT require any per-artifact or per-row
content decision beyond what the R4-shaped resource already expresses through its groups.

#### Scenario: Divergent per-release content already resolved by groups
- **WHEN** an R4-shaped `ConceptMap` contains more than one group because a V2 concept's
  mapping genuinely differs between FHIR releases (per
  `mapping-conversion/per-release-groups`)
- **THEN** the transform produces the correct R6-shaped result using only the group already
  tagged for the R6 release's `targetVersion`, without needing any additional, separately-
  maintained content-override data

#### Scenario: Fixed equivalence-to-relationship mapping
- **WHEN** a group element's `target.equivalence` is `equivalent`
- **THEN** the transformed R6 element's `target.relationship` is `equivalent`

#### Scenario: Fixed unmatched-to-not-related-to mapping
- **WHEN** a group element's `target.equivalence` is `unmatched`
- **THEN** the transformed R6 element's `target.relationship` is `not-related-to`

### Requirement: Transformed output is packaged and distributed separately from the main IG
The system SHALL package the R6-shaped `ConceptMap` resources as a distinct, separately
downloadable artifact, and SHALL NOT merge them into the same published pages as the
R4-shaped output.

#### Scenario: Main IG page offers the R6 package as its own download
- **WHEN** a reader visits the main IG page after a build that included the transform
- **THEN** the page includes a distinct link to download the R6-shaped package, separate
  from the IG's own standard package download

#### Scenario: Existing R4 consumer is unaffected
- **WHEN** a consumer that already parses the published R4-shaped `ConceptMap` resources
  continues to read the main IG's published pages after this capability is added
- **THEN** nothing about the R4-shaped resources it already reads changes as a result of
  this capability existing
