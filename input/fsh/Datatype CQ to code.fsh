// HL7 Data Type - FHIR E2_ CQ[code] - Sheet1.csv
Instance: DatatypeCQToCode
InstanceOf: ConceptMap
Title: "Datatype CQ to code Map"
Usage: #definition
* title = "Datatype CQ to code Map"
* description = "This ConceptMap represents a mapping from the HL7 V2 Datatype CQ to the FHIR code Data Type."
* id = "datatype-cq-to-code"
* url = "http://hl7.org/fhir/uv/v2mappings/ConceptMap/datatype-cq-to-code"
* name = "DatatypeCQToCode"
* insert PublicationData
* extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/RelatedArtifact"
* extension[0].extension[0].url = "type"
* extension[0].extension[0].valueCode = #derived-from
* extension[0].extension[1].url = "label"
* extension[0].extension[1].valueString = "Datatype CQ to code.fsh"
* extension[0].extension[2].url = "url"
* extension[0].extension[2].valueUri = "https://docs.google.com/spreadsheets/d/1rNslpUwP7d2kR8UiLooFDVtXxLY46zKXOXgFzvwfptI/edit?gid=0#gid=0"
* group[0].target = "http://hl7.org/fhir/StructureDefinition/code"
* group[0].targetVersion = "4.0.1"
* group[0].element[0].code = #CQ.2
* group[0].element[0].extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[0].element[0].extension[0].extension[0].url = "type"
* group[0].element[0].extension[0].extension[0].valueCode = #"CWE"
* group[0].element[0].extension[0].extension[1].url = "cardinalityMin"
* group[0].element[0].extension[0].extension[1].valueInteger = 0
* group[0].element[0].extension[0].extension[2].url = "cardinalityMax"
* group[0].element[0].extension[0].extension[2].valueInteger = 1
* group[0].element[0].display = "Units"
* group[0].element[0].target.equivalence = #equivalent
* group[0].element[0].target.code = #$value
* group[0].element[0].target.extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[0].element[0].target.extension[0].extension[0].url = "type"
* group[0].element[0].target.extension[0].extension[0].valueCode = #"code"
* group[0].element[0].target.extension[0].extension[1].url = "cardinalityMin"
* group[0].element[0].target.extension[0].extension[1].valueInteger = 1
* group[0].element[0].target.extension[0].extension[2].url = "cardinalityMax"
* group[0].element[0].target.extension[0].extension[2].valueInteger = 1
* group[0].element[0].target.display = "$value"
* group[1].target = "http://hl7.org/fhir/StructureDefinition/code"
* group[1].targetVersion = "6.0.0"
* group[1].element[0].code = #CQ.2
* group[1].element[0].extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[1].element[0].extension[0].extension[0].url = "type"
* group[1].element[0].extension[0].extension[0].valueCode = #"CWE"
* group[1].element[0].extension[0].extension[1].url = "cardinalityMin"
* group[1].element[0].extension[0].extension[1].valueInteger = 0
* group[1].element[0].extension[0].extension[2].url = "cardinalityMax"
* group[1].element[0].extension[0].extension[2].valueInteger = 1
* group[1].element[0].display = "Units"
* group[1].element[0].target.equivalence = #equivalent
* group[1].element[0].target.code = #$value
* group[1].element[0].target.extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[1].element[0].target.extension[0].extension[0].url = "type"
* group[1].element[0].target.extension[0].extension[0].valueCode = #"code"
* group[1].element[0].target.extension[0].extension[1].url = "cardinalityMin"
* group[1].element[0].target.extension[0].extension[1].valueInteger = 1
* group[1].element[0].target.extension[0].extension[2].url = "cardinalityMax"
* group[1].element[0].target.extension[0].extension[2].valueInteger = 1
* group[1].element[0].target.display = "$value"
