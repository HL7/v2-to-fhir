// HL7 Data Type - FHIR E2_ XPN[string] - Sheet1.csv
Instance: DatatypeXPNToString
InstanceOf: ConceptMap
Title: "Datatype XPN to string Map"
Usage: #definition
* title = "Datatype XPN to string Map"
* description = "This ConceptMap represents a mapping from the HL7 V2 Datatype XPN to the FHIR string Data Type."
* id = "datatype-xpn-to-string"
* url = "http://hl7.org/fhir/uv/v2mappings/ConceptMap/datatype-xpn-to-string"
* name = "DatatypeXPNToString"
* insert PublicationData
* extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/RelatedArtifact"
* extension[0].extension[0].url = "type"
* extension[0].extension[0].valueCode = #derived-from
* extension[0].extension[1].url = "label"
* extension[0].extension[1].valueString = "Datatype XPN to string.fsh"
* extension[0].extension[2].url = "url"
* extension[0].extension[2].valueUri = "https://docs.google.com/spreadsheets/d/1ixW-KF_M_WXxDPosMEKIhWVt38ImaUNeY2bHiIMAt50/edit?gid=0#gid=0"
* group[0].target = "http://hl7.org/fhir/StructureDefinition/string"
* group[0].targetVersion = "4.0.1"
* group[0].element[0].code = #XPN.1
* group[0].element[0].extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[0].element[0].extension[0].extension[0].url = "type"
* group[0].element[0].extension[0].extension[0].valueCode = #"FN"
* group[0].element[0].extension[0].extension[1].url = "cardinalityMin"
* group[0].element[0].extension[0].extension[1].valueInteger = 0
* group[0].element[0].extension[0].extension[2].url = "cardinalityMax"
* group[0].element[0].extension[0].extension[2].valueInteger = 1
* group[0].element[0].display = "Family Name"
* group[0].element[0].target.equivalence = #equivalent
* group[0].element[0].target.code = #$this
* group[0].element[0].target.extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[0].element[0].target.extension[0].extension[0].url = "type"
* group[0].element[0].target.extension[0].extension[0].valueCode = #"string"
* group[0].element[0].target.extension[0].extension[1].url = "cardinalityMin"
* group[0].element[0].target.extension[0].extension[1].valueInteger = 1
* group[0].element[0].target.extension[0].extension[2].url = "cardinalityMax"
* group[0].element[0].target.extension[0].extension[2].valueInteger = 1
* group[0].element[0].target.extension[0].extension[3].url = "assignment"
* group[0].element[0].target.extension[0].extension[3].valueString = "/concatenate according to XPN.11/"
* group[0].element[0].target.display = "$this"
* group[1].target = "http://hl7.org/fhir/StructureDefinition/string"
* group[1].targetVersion = "6.0.0"
* group[1].element[0].code = #XPN.1
* group[1].element[0].extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[1].element[0].extension[0].extension[0].url = "type"
* group[1].element[0].extension[0].extension[0].valueCode = #"FN"
* group[1].element[0].extension[0].extension[1].url = "cardinalityMin"
* group[1].element[0].extension[0].extension[1].valueInteger = 0
* group[1].element[0].extension[0].extension[2].url = "cardinalityMax"
* group[1].element[0].extension[0].extension[2].valueInteger = 1
* group[1].element[0].display = "Family Name"
* group[1].element[0].target.equivalence = #equivalent
* group[1].element[0].target.code = #$this
* group[1].element[0].target.extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[1].element[0].target.extension[0].extension[0].url = "type"
* group[1].element[0].target.extension[0].extension[0].valueCode = #"string"
* group[1].element[0].target.extension[0].extension[1].url = "cardinalityMin"
* group[1].element[0].target.extension[0].extension[1].valueInteger = 1
* group[1].element[0].target.extension[0].extension[2].url = "cardinalityMax"
* group[1].element[0].target.extension[0].extension[2].valueInteger = 1
* group[1].element[0].target.extension[0].extension[3].url = "assignment"
* group[1].element[0].target.extension[0].extension[3].valueString = "/concatenate according to XPN.11/"
* group[1].element[0].target.display = "$this"
