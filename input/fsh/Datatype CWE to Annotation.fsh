// HL7 Data Type - FHIR E2_ CWE[Annotation] - Sheet1.csv
Instance: DatatypeCWEToAnnotation
InstanceOf: ConceptMap
Title: "Datatype CWE to Annotation Map"
Usage: #definition
* title = "Datatype CWE to Annotation Map"
* description = "This ConceptMap represents a mapping from the HL7 V2 Datatype CWE to the FHIR Annotation Data Type."
* id = "datatype-cwe-to-annotation"
* url = "http://hl7.org/fhir/uv/v2mappings/ConceptMap/datatype-cwe-to-annotation"
* name = "DatatypeCWEToAnnotation"
* insert PublicationData
* extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/RelatedArtifact"
* extension[0].extension[0].url = "type"
* extension[0].extension[0].valueCode = #derived-from
* extension[0].extension[1].url = "label"
* extension[0].extension[1].valueString = "Datatype CWE to Annotation.fsh"
* extension[0].extension[2].url = "url"
* extension[0].extension[2].valueUri = "https://docs.google.com/spreadsheets/d/1TSqL6FPY8eBJwZ0Yk6CqRE3R6jIcjgg0HHuYazO2i18/edit?gid=0#gid=0"
* group[0].target = "http://hl7.org/fhir/StructureDefinition/Annotation"
* group[0].targetVersion = "4.0.1"
* group[0].element[0].code = #CWE
* group[0].element[0].target.equivalence = #equivalent
* group[0].element[0].target.code = #text
* group[0].element[0].target.extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[0].element[0].target.extension[0].extension[0].url = "type"
* group[0].element[0].target.extension[0].extension[0].valueCode = #"markdown"
* group[0].element[0].target.extension[0].extension[1].url = "assignment"
* group[0].element[0].target.extension[0].extension[1].valueString = "/include full field (inlcuding delimiters or xml tags)/"
* group[0].element[0].target.display = "text"
* group[1].target = "http://hl7.org/fhir/StructureDefinition/Annotation"
* group[1].targetVersion = "6.0.0"
* group[1].element[0].code = #CWE
* group[1].element[0].target.equivalence = #equivalent
* group[1].element[0].target.code = #text
* group[1].element[0].target.extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/TypeInfo"
* group[1].element[0].target.extension[0].extension[0].url = "type"
* group[1].element[0].target.extension[0].extension[0].valueCode = #"markdown"
* group[1].element[0].target.extension[0].extension[1].url = "assignment"
* group[1].element[0].target.extension[0].extension[1].valueString = "/include full field (inlcuding delimiters or xml tags)/"
* group[1].element[0].target.display = "text"
