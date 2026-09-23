---
schema_version: '1.0'
created:
  date: '2026-09-23T04:01:01.584Z'
  user: boonek
  agent:
    name: claude-code
    version: '1.0'
  llm:
    name: claude-sonnet-5
    version: '1.0'
  prompt_uri: 'prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T04:01:01.584Z'
  summary: >-
    Modified delta: each tagged release now gets its own independently-resolved
    link/answer instead of one fallback-resolved answer shared across releases.
updated: []
change_request: add-per-release-conceptmap-groups
document_type:
  - spec
---
## MODIFIED Requirements

### Requirement: FHIR artifact link resolution
The system SHALL resolve a referenced FHIR resource, data type, or resource/data-type field
name to the correct published FHIR documentation link for the FHIR release(s) that mapping
row's version tag identifies it with — not a single, IG-wide target release. When a row is
tagged for more than one release, resolution SHALL be performed independently per release,
and each release's resolved answer SHALL be surfaced in that release's own `ConceptMap`
group, rather than a single answer resolved once and shared across every tagged release.

#### Scenario: Recognized FHIR resource or field reference
- **WHEN** a mapping row references a FHIR resource, data type, or field that the system
  recognizes under the release(s) that row is tagged for
- **THEN** the generated content links to that artifact's page in the FHIR specification
  for each release the row is tagged for, independently resolved and placed in that
  release's own group

#### Scenario: Reference valid under one tagged release but not another
- **WHEN** a mapping row is tagged for more than one FHIR release, and its referenced
  name is recognized under one of those releases but not another
- **THEN** the reference resolves successfully, with its own link, in the group for the
  release(s) under which it is recognized, and is treated as unrecognized only in the
  group for the release(s) under which it isn't

#### Scenario: Unrecognized FHIR reference
- **WHEN** a mapping row references something the system cannot resolve to any known FHIR
  resource, data type, field, or code system under any release it is tagged for
- **THEN** the system reports an error identifying the row and target, and renders the
  reference as a visibly broken link rather than a normal one
