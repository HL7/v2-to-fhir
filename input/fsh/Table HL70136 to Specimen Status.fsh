// HL7 Concept Map - FHIR E2_ YesNoIndicator[AvailabilityStatus] - Sheet1.csv
Instance: TableHL70136ToSpecimenStatus
InstanceOf: ConceptMap
Title: "Table HL70136 to Specimen Status Map"
Usage: #definition
* title = "Table HL70136 to Specimen Status Map"
* description = "This ConceptMap represents a mapping from the HL7 V2 Table HL70136 to the FHIR Specimen Status Value Set."
* id = "table-hl70136-to-specimen-status"
* url = "http://hl7.org/fhir/uv/v2mappings/ConceptMap/table-hl70136-to-specimen-status"
* name = "TableHL70136ToSpecimenStatus"
* sourceUri = "http://terminology.hl7.org/ValueSet/v2-0136"
* insert PublicationData
* extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/RelatedArtifact"
* extension[0].extension[0].url = "type"
* extension[0].extension[0].valueCode = #derived-from
* extension[0].extension[1].url = "label"
* extension[0].extension[1].valueString = "Table HL70136 to Specimen Status.fsh"
* extension[0].extension[2].url = "url"
* extension[0].extension[2].valueUri = "https://docs.google.com/spreadsheets/d/1m-NouRAJcHwomFda0SmFVJ28Kd08XlH65Fz0Cy_DT0s/edit?gid=0#gid=0"
* group[0].source = "http://terminology.hl7.org/CodeSystem/v2-0532"
* group[0].target = "http://hl7.org/fhir/specimen-status"
* group[0].targetVersion = "4.0.1"
* group[0].element[0].code = #Y
* group[0].element[0].display = "Yes"
* group[0].element[0].target.equivalence = #equivalent
* group[0].element[0].target.code = #available
* group[0].element[0].target.display = "Available"
* group[0].element[1].code = #N
* group[0].element[1].display = "No"
* group[0].element[1].target.equivalence = #equivalent
* group[0].element[1].target.code = #unavailable
* group[0].element[1].target.display = "Unavailable"
* group[1].source = "http://terminology.hl7.org/CodeSystem/v2-0532"
* group[1].target = "http://hl7.org/fhir/specimen-status"
* group[1].targetVersion = "6.0.0"
* group[1].element[0].code = #Y
* group[1].element[0].display = "Yes"
* group[1].element[0].target.equivalence = #equivalent
* group[1].element[0].target.code = #available
* group[1].element[0].target.display = "Available"
* group[1].element[1].code = #N
* group[1].element[1].display = "No"
* group[1].element[1].target.equivalence = #equivalent
* group[1].element[1].target.code = #unavailable
* group[1].element[1].target.display = "Unavailable"
