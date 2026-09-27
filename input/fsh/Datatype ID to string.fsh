// HL7 Data Type - FHIR E2_ ID[string] - Sheet1.csv
Instance: DatatypeIDToString
InstanceOf: ConceptMap
Title: "Datatype ID to string Map"
Usage: #definition
* title = "Datatype ID to string Map"
* description = "This ConceptMap represents a mapping from the HL7 V2 Datatype ID to the FHIR string Data Type."
* id = "datatype-id-to-string"
* url = "http://hl7.org/fhir/uv/v2mappings/ConceptMap/datatype-id-to-string"
* name = "DatatypeIDToString"
* insert PublicationData
* extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/RelatedArtifact"
* extension[0].extension[0].url = "type"
* extension[0].extension[0].valueCode = #derived-from
* extension[0].extension[1].url = "label"
* extension[0].extension[1].valueString = "Datatype ID to string.fsh"
* extension[0].extension[2].url = "url"
* extension[0].extension[2].valueUri = "https://docs.google.com/spreadsheets/d/1f5sHobO_ZZndx5tKGLjAzTMu0fCiRZ-BP-i31aryjpw/edit?gid=0#gid=0"
* group[0].target = "http://hl7.org/fhir/StructureDefinition/string"
* group[0].targetVersion = "4.0.1"
* group[0].element[0].code = #ID.1
* group[0].element[0].extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[0].element[0].extension[0].extension[0].url = "cardinalityMin"
* group[0].element[0].extension[0].extension[0].valueInteger = 1
* group[0].element[0].extension[0].extension[1].url = "cardinalityMax"
* group[0].element[0].extension[0].extension[1].valueInteger = 1
* group[0].element[0].target.equivalence = #equivalent
* group[0].element[0].target.code = #$value
* group[0].element[0].target.extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[0].element[0].target.extension[0].extension[0].url = "type"
* group[0].element[0].target.extension[0].extension[0].valueCode = #"string"
* group[0].element[0].target.extension[0].extension[1].url = "cardinalityMin"
* group[0].element[0].target.extension[0].extension[1].valueInteger = 1
* group[0].element[0].target.extension[0].extension[2].url = "cardinalityMax"
* group[0].element[0].target.extension[0].extension[2].valueInteger = 1
* group[0].element[0].target.display = "$value"
* group[1].target = "http://hl7.org/fhir/StructureDefinition/string"
* group[1].targetVersion = "6.0.0"
* group[1].element[0].code = #ID.1
* group[1].element[0].extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[1].element[0].extension[0].extension[0].url = "cardinalityMin"
* group[1].element[0].extension[0].extension[0].valueInteger = 1
* group[1].element[0].extension[0].extension[1].url = "cardinalityMax"
* group[1].element[0].extension[0].extension[1].valueInteger = 1
* group[1].element[0].target.equivalence = #equivalent
* group[1].element[0].target.code = #$value
* group[1].element[0].target.extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[1].element[0].target.extension[0].extension[0].url = "type"
* group[1].element[0].target.extension[0].extension[0].valueCode = #"string"
* group[1].element[0].target.extension[0].extension[1].url = "cardinalityMin"
* group[1].element[0].target.extension[0].extension[1].valueInteger = 1
* group[1].element[0].target.extension[0].extension[2].url = "cardinalityMax"
* group[1].element[0].target.extension[0].extension[2].valueInteger = 1
* group[1].element[0].target.display = "$value"
