---
schema_version: '1.0'
created:
  date: '2026-09-23T04:00:35.112Z'
  user: boonek
  agent:
    name: claude-code
    version: '1.0'
  llm:
    name: claude-sonnet-5
    version: '1.0'
  prompt_uri: 'prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T04:00:35.112Z'
  summary: >-
    New capability spec: partitioning converted artifacts into one
    ConceptMap.group per FHIR release.
updated: []
change_request: add-per-release-conceptmap-groups
document_type:
  - spec
---
## Purpose

Lets a single generated `ConceptMap` carry a distinct, independently-resolved mapping for
each FHIR release a V2 concept's rows are tagged for, instead of collapsing multiple
releases' answers into one fallback-resolved answer.

## ADDED Requirements

### Requirement: Per-release group partitioning
The system SHALL emit one `ConceptMap.group` per FHIR release that a converted artifact's
rows are tagged for, rather than one group covering every tagged release.

#### Scenario: Row tagged for a single release
- **WHEN** a mapping row is tagged for exactly one FHIR release
- **THEN** the row's resolved mapping is emitted only into that release's group

#### Scenario: Row tagged for multiple releases with identical resolved content
- **WHEN** a mapping row is tagged for more than one FHIR release, and its resolved
  mapping is identical under every tagged release
- **THEN** the row's resolved mapping is still emitted into each tagged release's own
  group — the groups are not merged or deduplicated on the basis of matching content

### Requirement: Group target identifies the artifact's FHIR type per release
Each release's group SHALL declare a `group.target` naming the FHIR type the artifact maps
to, and a `group.targetVersion` naming that release, so a reader (or downstream tooling)
can tell which release's shape of that type the group's elements describe.

#### Scenario: Structural (Datatype/Segment/Message) artifact
- **WHEN** a structural artifact's rows are tagged for FHIR R4 and/or FHIR R6
- **THEN** each tagged release's group targets the artifact's own declared FHIR type,
  with `targetVersion` identifying that release (e.g. `4.0.1` for R4, `6.0.0` for R6)

#### Scenario: Release-driven path change without a target-type change
- **WHEN** an artifact's mapping reaches its declared target FHIR type through a
  different structural path under one release than under another (for example, an
  extension-based route under one release versus a natively-typed route under another),
  but the artifact's declared target type itself is unchanged
- **THEN** the group target naming that declared type is the same across both releases'
  groups — only the element-level mapping path differs between the groups

### Requirement: Table-type (code-system) partitioning is conditional on the target actually differing
The system SHALL apply per-release group partitioning to a Table-type (code-system-to-
code-system) mapping only when its target code system is FHIR-defined and that code
system's version differs between the artifact's tagged releases. The system SHALL leave a
Table-type mapping in a single, unpartitioned group when its target is an external
terminology, or when a FHIR-defined target's version does not differ between the tagged
releases.

#### Scenario: Table mapping targets an external terminology
- **WHEN** a Table-type mapping's target code system is an external terminology (for
  example SNOMED CT, LOINC, or UCUM)
- **THEN** the mapping is emitted in a single group, unaffected by which FHIR releases its
  rows are tagged for

#### Scenario: Table mapping targets a FHIR-defined code system whose version differs by release
- **WHEN** a Table-type mapping's target code system is defined by FHIR itself, and that
  code system's version differs between two releases the mapping's rows are tagged for
- **THEN** the mapping is partitioned into one group per tagged release, each with the
  target code system's version for that release
