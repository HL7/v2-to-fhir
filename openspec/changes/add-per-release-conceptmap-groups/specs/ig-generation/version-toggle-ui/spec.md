---
schema_version: '1.0'
created:
  date: '2026-09-23T04:00:50.836Z'
  user: boonek
  agent:
    name: claude-code
    version: '1.0'
  llm:
    name: claude-sonnet-5
    version: '1.0'
  prompt_uri: 'prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T04:00:50.836Z'
  summary: >-
    New capability spec: Bootstrap toggle controls letting readers filter
    generated intro tables by FHIR release or incubator tag.
updated:
  - date: '2026-09-23T04:13:47.171Z'
    user: boonek
    agent:
      name: claude-code
      version: '1.0'
    llm:
      name: claude-sonnet-5
      version: '1.0'
    prompt_uri: >-
      prompt:/claude-code/v2-to-fhir-r6-build-2026-09-22/2026-09-23T04:13:47.171Z
    summary: >-
      Add requirement preventing all toggle controls on a page from being
      simultaneously disabled, per user's 2-button swap interaction description.
change_request: add-per-release-conceptmap-groups
document_type:
  - spec
---
## Purpose

Lets a reader of a generated intro table control which FHIR release's (or Incubator
Version's) rows are visible, so a page covering more than one release doesn't force every
reader to see every release's rows at once.

## ADDED Requirements

### Requirement: Every generated row carries its full tag combination
The system SHALL mark every row of a generated intro table with a single identifier naming
the exact combination of FHIR releases and/or Incubator Version tags that row is valid
under.

#### Scenario: Row valid under one release
- **WHEN** a mapping row is tagged for exactly one FHIR release
- **THEN** the generated row is marked with that release alone

#### Scenario: Row valid under more than one tag
- **WHEN** a mapping row is tagged for more than one FHIR release, or for a FHIR release
  and an Incubator Version
- **THEN** the generated row is marked with a single identifier representing exactly that
  combination of tags, not multiple separate identifiers

### Requirement: Toggle controls are scoped to the tags a page actually uses
The system SHALL render one toggle control per distinct FHIR release or Incubator Version
tag present among a generated table page's rows, and SHALL NOT render a control for a tag
that page has no rows for.

#### Scenario: Page has rows for two releases
- **WHEN** a generated table page has at least one row tagged for FHIR R4 and at least one
  row tagged for FHIR R6
- **THEN** the page renders one toggle control for R4 and one for R6

#### Scenario: Page has rows for only one release
- **WHEN** every row on a generated table page is tagged for the same single FHIR release
- **THEN** the page renders a toggle control only for that release, with no control for any
  release absent from the page

#### Scenario: Page has an Incubator Version tag present
- **WHEN** a generated table page has at least one row tagged with a specific Incubator
  Version name (for example an OO- or PH-incubator tag)
- **THEN** the page renders a toggle control for that Incubator Version name, in addition
  to whichever FHIR release controls that page's other rows require

### Requirement: Row visibility follows OR semantics across a row's tags
A row valid under more than one tag SHALL remain visible whenever at least one of its tags
is currently enabled, regardless of the enabled/disabled state of its other tags.

#### Scenario: Multi-tagged row with one tag enabled
- **WHEN** a row is tagged for both FHIR R4 and FHIR R6, and only the R4 toggle is
  currently enabled
- **THEN** the row is visible

#### Scenario: Multi-tagged row with no tags enabled
- **WHEN** a row is tagged for both FHIR R4 and FHIR R6, and both the R4 and R6 toggles are
  currently disabled
- **THEN** the row is hidden

#### Scenario: Single-tagged row whose only tag is disabled
- **WHEN** a row is tagged only for FHIR R6, and the R6 toggle is currently disabled, even
  if the R4 toggle is enabled
- **THEN** the row is hidden

### Requirement: A page's toggle controls can never all be disabled at once
The system SHALL prevent a reader from disabling every toggle control on a page
simultaneously, since that would leave the table with no visible rows at all. On a
two-control page, disabling the one control still enabled SHALL instead swap which control
is enabled — the control being disabled turns off, and the other (already-disabled)
control turns on — so exactly one control remains enabled.

#### Scenario: Disabling the last enabled control on a two-control page
- **WHEN** a page has exactly two toggle controls, one currently enabled and one currently
  disabled, and the reader disables the currently-enabled one
- **THEN** the control the reader disabled becomes disabled, and the other control (the one
  that was already disabled) becomes enabled instead, leaving exactly one control enabled

#### Scenario: Disabling a control while another stays enabled
- **WHEN** a page has more than one toggle control, at least two of which are currently
  enabled, and the reader disables one of them
- **THEN** that control becomes disabled and every other control's state is unaffected,
  since disabling it does not reduce the enabled count to zero

#### Scenario: Default state has nothing disabled
- **WHEN** a reader first visits a generated table page with no previously-saved toggle
  state for any of that page's tags
- **THEN** every toggle control on the page starts enabled, rather than starting from a
  state that could already have every row hidden

### Requirement: Toggle state persists across page navigation
The reader's chosen enabled/disabled state for each tag SHALL be remembered and
automatically reapplied when the reader navigates to a different generated table page in
the same browser, without requiring the reader to re-select it.

#### Scenario: Returning to a state set on a previous page
- **WHEN** a reader disables a tag's toggle on one generated table page, then navigates to
  a different generated table page that also has rows carrying that tag
- **THEN** that tag's rows are hidden on the newly-loaded page without the reader
  re-clicking its toggle control
