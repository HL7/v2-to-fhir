// HL7 Data Type - FHIR E2_ EI[Identifier-DefaultAssigner] - Sheet1.csv
Instance: DatatypeEIDefaultAssignerToIdentifier
InstanceOf: ConceptMap
Title: "Datatype EI [DefaultAssigner] to Identifier Map"
Usage: #definition
* title = "Datatype EI [DefaultAssigner] to Identifier Map"
* description = "This ConceptMap represents a mapping from the HL7 V2 Datatype EI to the FHIR Identifier Data Type."
* id = "datatype-ei-defaultassigner-to-identifier"
* url = "http://hl7.org/fhir/uv/v2mappings/ConceptMap/datatype-ei-defaultassigner-to-identifier"
* name = "DatatypeEIDefaultAssignerToIdentifier"
* insert PublicationData
* extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/RelatedArtifact"
* extension[0].extension[0].url = "type"
* extension[0].extension[0].valueCode = #derived-from
* extension[0].extension[1].url = "label"
* extension[0].extension[1].valueString = "Datatype EI[DefaultAssigner] to Identifier.fsh"
* extension[0].extension[2].url = "url"
* extension[0].extension[2].valueUri = "https://docs.google.com/spreadsheets/d/1eguc6vrshIPdpZvD5BXPBCrilZ3ujAI4RFQVRIepwrw/edit?gid=0#gid=0"
* group[0].target = "http://hl7.org/fhir/StructureDefinition/Identifier"
* group[0].targetVersion = "4.0.1"
* group[0].element[0].code = #EI.1
* group[0].element[0].extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[0].element[0].extension[0].extension[0].url = "type"
* group[0].element[0].extension[0].extension[0].valueCode = #"ST"
* group[0].element[0].extension[0].extension[1].url = "cardinalityMin"
* group[0].element[0].extension[0].extension[1].valueInteger = 0
* group[0].element[0].extension[0].extension[2].url = "cardinalityMax"
* group[0].element[0].extension[0].extension[2].valueInteger = 1
* group[0].element[0].display = "Entity Identifier"
* group[0].element[0].target.equivalence = #equivalent
* group[0].element[0].target.code = #value
* group[0].element[0].target.display = "value"
* group[1].target = "http://hl7.org/fhir/StructureDefinition/Identifier"
* group[1].targetVersion = "6.0.0"
* group[1].element[0].code = #EI.1
* group[1].element[0].extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[1].element[0].extension[0].extension[0].url = "type"
* group[1].element[0].extension[0].extension[0].valueCode = #"ST"
* group[1].element[0].extension[0].extension[1].url = "cardinalityMin"
* group[1].element[0].extension[0].extension[1].valueInteger = 0
* group[1].element[0].extension[0].extension[2].url = "cardinalityMax"
* group[1].element[0].extension[0].extension[2].valueInteger = 1
* group[1].element[0].display = "Entity Identifier"
* group[1].element[0].target.equivalence = #equivalent
* group[1].element[0].target.code = #value
* group[1].element[0].target.display = "value"
