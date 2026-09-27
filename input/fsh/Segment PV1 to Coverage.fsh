// HL7 Segment - FHIR E2_ PV1[Coverage] - PV1.csv
Instance: SegmentPV1ToCoverage
InstanceOf: ConceptMap
Title: "Segment PV1 to Coverage Map"
Usage: #definition
* title = "Segment PV1 to Coverage Map"
* description = "This ConceptMap represents a mapping from the HL7 V2 Segment PV1 to the FHIR Coverage Resource."
* id = "segment-pv1-to-coverage"
* url = "http://hl7.org/fhir/uv/v2mappings/ConceptMap/segment-pv1-to-coverage"
* name = "SegmentPV1ToCoverage"
* insert PublicationData
* extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/RelatedArtifact"
* extension[0].extension[0].url = "type"
* extension[0].extension[0].valueCode = #derived-from
* extension[0].extension[1].url = "label"
* extension[0].extension[1].valueString = "Segment PV1 to Coverage.fsh"
* extension[0].extension[2].url = "url"
* extension[0].extension[2].valueUri = "https://docs.google.com/spreadsheets/d/1fmKt7SvaqDCCQgc5iPSAOHh02x1eDkMHXEtS7wik3ls/edit?gid=0#gid=0"
* group[0].target = "http://hl7.org/fhir/StructureDefinition/Coverage"
* group[0].targetVersion = "4.0.1"
* group[0].element[0].code = #PV1-20
* group[0].element[0].extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[0].element[0].extension[0].extension[0].url = "type"
* group[0].element[0].extension[0].extension[0].valueCode = #"FC"
* group[0].element[0].extension[0].extension[1].url = "cardinalityMin"
* group[0].element[0].extension[0].extension[1].valueInteger = -1
* group[0].element[0].extension[0].extension[2].url = "cardinalityMax"
* group[0].element[0].extension[0].extension[2].valueInteger = -1
* group[0].element[0].display = "Financial Class"
* group[0].element[0].target.equivalence = #equivalent
* group[0].element[0].target.code = #type
* group[0].element[0].target.extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[0].element[0].target.extension[0].extension[0].url = "type"
* group[0].element[0].target.extension[0].extension[0].valueCode = #"CodeableConcept"
* group[0].element[0].target.extension[0].extension[1].url = "cardinalityMin"
* group[0].element[0].target.extension[0].extension[1].valueInteger = 0
* group[0].element[0].target.extension[0].extension[2].url = "cardinalityMax"
* group[0].element[0].target.extension[0].extension[2].valueInteger = -1
* group[0].element[0].target.extension[0].extension[3].url = "mappedVia"
* group[0].element[0].target.extension[0].extension[3].valueUrl = "unspecified_mapping"
* group[0].element[0].target.display = "type"
* group[1].target = "http://hl7.org/fhir/StructureDefinition/Coverage"
* group[1].targetVersion = "6.0.0"
* group[1].element[0].code = #PV1-20
* group[1].element[0].extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[1].element[0].extension[0].extension[0].url = "type"
* group[1].element[0].extension[0].extension[0].valueCode = #"FC"
* group[1].element[0].extension[0].extension[1].url = "cardinalityMin"
* group[1].element[0].extension[0].extension[1].valueInteger = -1
* group[1].element[0].extension[0].extension[2].url = "cardinalityMax"
* group[1].element[0].extension[0].extension[2].valueInteger = -1
* group[1].element[0].display = "Financial Class"
* group[1].element[0].target.equivalence = #equivalent
* group[1].element[0].target.code = #type
* group[1].element[0].target.extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[1].element[0].target.extension[0].extension[0].url = "type"
* group[1].element[0].target.extension[0].extension[0].valueCode = #"CodeableConcept"
* group[1].element[0].target.extension[0].extension[1].url = "cardinalityMin"
* group[1].element[0].target.extension[0].extension[1].valueInteger = 0
* group[1].element[0].target.extension[0].extension[2].url = "cardinalityMax"
* group[1].element[0].target.extension[0].extension[2].valueInteger = -1
* group[1].element[0].target.extension[0].extension[3].url = "mappedVia"
* group[1].element[0].target.extension[0].extension[3].valueUrl = "unspecified_mapping"
* group[1].element[0].target.display = "type"
