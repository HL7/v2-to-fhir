---
schema_version: '1.0'
created:
  date: '2026-09-23T11:40:35.538Z'
  user: boonek
  agent:
    name: claude-code
    version: '1.0'
  llm:
    name: claude-sonnet-5
    version: '1.0'
  prompt_uri: 'prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T11:40:35.539Z'
  summary: >-
    Modified delta: the main build's toolchain declaration stays single-release,
    but per-artifact/per-group content-level multi-version targeting is now
    real, correcting the baseline's conflated claim.
updated: []
change_request: add-per-release-conceptmap-groups
document_type:
  - spec
---
## MODIFIED Requirements

### Requirement: Single FHIR release per build
The system SHALL declare and validate the published IG against exactly one FHIR release
at the build-toolchain level (the `sushi-config.yaml` declaration SUSHI and the IG
Publisher validate against), declared once for the whole build. This is now distinct from
what an individual generated resource's *content* may express: a `ConceptMap` resource MAY
carry release-partitioned groups (per `mapping-conversion/per-release-groups`) targeting
more than one FHIR release within that same single build, without requiring a second,
separately-declared build.

#### Scenario: Building the IG
- **WHEN** the IG is built
- **THEN** every generated resource in the output validates successfully against the
  single FHIR release declared for that build's toolchain configuration

#### Scenario: A single resource's content targets more than one release
- **WHEN** a `ConceptMap` resource is generated with more than one release-partitioned
  group, because the V2 concept it maps has rows tagged for more than one FHIR release
- **THEN** that resource is still produced and published as part of the same single build,
  without the build itself needing to declare or validate against more than one release
