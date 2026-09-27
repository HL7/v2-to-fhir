// HL7 Data Type - FHIR E2_ TQ[Task-Priority] - Sheet1.csv
Instance: DatatypeTQPriorityToTask
InstanceOf: ConceptMap
Title: "Datatype TQ [Priority] to Task Map"
Usage: #definition
* title = "Datatype TQ [Priority] to Task Map"
* description = "This ConceptMap represents a mapping from the HL7 V2 Datatype TQ to the FHIR Task Resource."
* id = "datatype-tq-priority-to-task"
* url = "http://hl7.org/fhir/uv/v2mappings/ConceptMap/datatype-tq-priority-to-task"
* name = "DatatypeTQPriorityToTask"
* insert PublicationData
* extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/RelatedArtifact"
* extension[0].extension[0].url = "type"
* extension[0].extension[0].valueCode = #derived-from
* extension[0].extension[1].url = "label"
* extension[0].extension[1].valueString = "Datatype TQ[Priority] to Task.fsh"
* extension[0].extension[2].url = "url"
* extension[0].extension[2].valueUri = "https://docs.google.com/spreadsheets/d/1EcoiuTY0NbZENw-ZKH5-LHB0udx606nr0BEtFNAKoSY/edit?gid=0#gid=0"
* group[0].target = "http://hl7.org/fhir/StructureDefinition/Task"
* group[0].targetVersion = "4.0.1"
* group[0].element[0].code = #TQ.6
* group[0].element[0].extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[0].element[0].extension[0].extension[0].url = "type"
* group[0].element[0].extension[0].extension[0].valueCode = #"ST"
* group[0].element[0].extension[0].extension[1].url = "cardinalityMin"
* group[0].element[0].extension[0].extension[1].valueInteger = 0
* group[0].element[0].extension[0].extension[2].url = "cardinalityMax"
* group[0].element[0].extension[0].extension[2].valueInteger = 1
* group[0].element[0].display = "Priority"
* group[0].element[0].target.equivalence = #equivalent
* group[0].element[0].target.code = #priority
* group[0].element[0].target.extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[0].element[0].target.extension[0].extension[0].url = "type"
* group[0].element[0].target.extension[0].extension[0].valueCode = #"code"
* group[0].element[0].target.extension[0].extension[1].url = "cardinalityMin"
* group[0].element[0].target.extension[0].extension[1].valueInteger = 1
* group[0].element[0].target.extension[0].extension[2].url = "cardinalityMax"
* group[0].element[0].target.extension[0].extension[2].valueInteger = 1
* group[0].element[0].target.extension[0].extension[3].url = "mappedVia"
* group[0].element[0].target.extension[0].extension[3].valueUrl = "ConceptMap/table-hl70485-to-request-priority"
* group[0].element[0].target.display = "priority"
* group[0].element[0].target.comment = "A translation from the text priority in the v2 message to a coded value in the request-priority value set will be required."
* group[1].target = "http://hl7.org/fhir/StructureDefinition/Task"
* group[1].targetVersion = "6.0.0"
* group[1].element[0].code = #TQ.6
* group[1].element[0].extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[1].element[0].extension[0].extension[0].url = "type"
* group[1].element[0].extension[0].extension[0].valueCode = #"ST"
* group[1].element[0].extension[0].extension[1].url = "cardinalityMin"
* group[1].element[0].extension[0].extension[1].valueInteger = 0
* group[1].element[0].extension[0].extension[2].url = "cardinalityMax"
* group[1].element[0].extension[0].extension[2].valueInteger = 1
* group[1].element[0].display = "Priority"
* group[1].element[0].target.equivalence = #equivalent
* group[1].element[0].target.code = #priority
* group[1].element[0].target.extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[1].element[0].target.extension[0].extension[0].url = "type"
* group[1].element[0].target.extension[0].extension[0].valueCode = #"code"
* group[1].element[0].target.extension[0].extension[1].url = "cardinalityMin"
* group[1].element[0].target.extension[0].extension[1].valueInteger = 1
* group[1].element[0].target.extension[0].extension[2].url = "cardinalityMax"
* group[1].element[0].target.extension[0].extension[2].valueInteger = 1
* group[1].element[0].target.extension[0].extension[3].url = "mappedVia"
* group[1].element[0].target.extension[0].extension[3].valueUrl = "ConceptMap/table-hl70485-to-request-priority"
* group[1].element[0].target.display = "priority"
* group[1].element[0].target.comment = "A translation from the text priority in the v2 message to a coded value in the request-priority value set will be required."
