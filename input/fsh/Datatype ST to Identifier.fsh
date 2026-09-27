// HL7 Data Type - FHIR E2_ ST[Identifier] - Sheet1.csv
Instance: DatatypeSTToIdentifier
InstanceOf: ConceptMap
Title: "Datatype ST to Identifier Map"
Usage: #definition
* title = "Datatype ST to Identifier Map"
* description = "This ConceptMap represents a mapping from the HL7 V2 Datatype ST to the FHIR Identifier Data Type."
* id = "datatype-st-to-identifier"
* url = "http://hl7.org/fhir/uv/v2mappings/ConceptMap/datatype-st-to-identifier"
* name = "DatatypeSTToIdentifier"
* insert PublicationData
* extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/RelatedArtifact"
* extension[0].extension[0].url = "type"
* extension[0].extension[0].valueCode = #derived-from
* extension[0].extension[1].url = "label"
* extension[0].extension[1].valueString = "Datatype ST to Identifier.fsh"
* extension[0].extension[2].url = "url"
* extension[0].extension[2].valueUri = "https://docs.google.com/spreadsheets/d/1BIhIq-5_JZm0fRr9K7SpD4jJNdVyXp9hJlWOTTID32o/edit?gid=0#gid=0"
* group[0].target = "http://hl7.org/fhir/StructureDefinition/Identifier"
* group[0].targetVersion = "4.0.1"
* group[0].element[0].code = #ST.1
* group[0].element[0].extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[0].element[0].extension[0].extension[0].url = "type"
* group[0].element[0].extension[0].extension[0].valueCode = #"String"
* group[0].element[0].extension[0].extension[1].url = "cardinalityMin"
* group[0].element[0].extension[0].extension[1].valueInteger = 0
* group[0].element[0].extension[0].extension[2].url = "cardinalityMax"
* group[0].element[0].extension[0].extension[2].valueInteger = 1
* group[0].element[0].display = "String"
* group[0].element[0].target.equivalence = #equivalent
* group[0].element[0].target.code = #$value
* group[0].element[0].target.display = "$value"
* group[1].target = "http://hl7.org/fhir/StructureDefinition/Identifier"
* group[1].targetVersion = "6.0.0"
* group[1].element[0].code = #ST.1
* group[1].element[0].extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[1].element[0].extension[0].extension[0].url = "type"
* group[1].element[0].extension[0].extension[0].valueCode = #"String"
* group[1].element[0].extension[0].extension[1].url = "cardinalityMin"
* group[1].element[0].extension[0].extension[1].valueInteger = 0
* group[1].element[0].extension[0].extension[2].url = "cardinalityMax"
* group[1].element[0].extension[0].extension[2].valueInteger = 1
* group[1].element[0].display = "String"
* group[1].element[0].target.equivalence = #equivalent
* group[1].element[0].target.code = #$value
* group[1].element[0].target.display = "$value"
