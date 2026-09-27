// HL7 Data Type - FHIR E2_ ST[CodeableConcept] - Sheet1.csv
Instance: DatatypeSTToCodeableConcept
InstanceOf: ConceptMap
Title: "Datatype ST to CodeableConcept Map"
Usage: #definition
* title = "Datatype ST to CodeableConcept Map"
* description = "This ConceptMap represents a mapping from the HL7 V2 Datatype ST to the FHIR CodeableConcept Data Type."
* id = "datatype-st-to-codeableconcept"
* url = "http://hl7.org/fhir/uv/v2mappings/ConceptMap/datatype-st-to-codeableconcept"
* name = "DatatypeSTToCodeableConcept"
* insert PublicationData
* extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/RelatedArtifact"
* extension[0].extension[0].url = "type"
* extension[0].extension[0].valueCode = #derived-from
* extension[0].extension[1].url = "label"
* extension[0].extension[1].valueString = "Datatype ST to CodeableConcept.fsh"
* extension[0].extension[2].url = "url"
* extension[0].extension[2].valueUri = "https://docs.google.com/spreadsheets/d/1x6siDujT3sjlceI-KE0jjQXB1hSjvfZeH7cpyv7bwW8/edit?gid=0#gid=0"
* group[0].target = "http://hl7.org/fhir/StructureDefinition/CodeableConcept"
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
* group[0].element[0].target.code = #text
* group[0].element[0].target.extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[0].element[0].target.extension[0].extension[0].url = "type"
* group[0].element[0].target.extension[0].extension[0].valueCode = #"string"
* group[0].element[0].target.extension[0].extension[1].url = "cardinalityMin"
* group[0].element[0].target.extension[0].extension[1].valueInteger = 1
* group[0].element[0].target.extension[0].extension[2].url = "cardinalityMax"
* group[0].element[0].target.extension[0].extension[2].valueInteger = 1
* group[0].element[0].target.display = "text"
* group[1].target = "http://hl7.org/fhir/StructureDefinition/CodeableConcept"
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
* group[1].element[0].target.code = #text
* group[1].element[0].target.extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[1].element[0].target.extension[0].extension[0].url = "type"
* group[1].element[0].target.extension[0].extension[0].valueCode = #"string"
* group[1].element[0].target.extension[0].extension[1].url = "cardinalityMin"
* group[1].element[0].target.extension[0].extension[1].valueInteger = 1
* group[1].element[0].target.extension[0].extension[2].url = "cardinalityMax"
* group[1].element[0].target.extension[0].extension[2].valueInteger = 1
* group[1].element[0].target.display = "text"
