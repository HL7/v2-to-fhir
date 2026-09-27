// HL7 Concept Map - FHIR E2_ AdministrationMethod - Sheet1.csv
Instance: TableHL70165ToSct
InstanceOf: ConceptMap
Title: "Table HL70165 to Sct Map"
Usage: #definition
* title = "Table HL70165 to Sct Map"
* description = "This ConceptMap represents a mapping from the HL7 V2 Table HL70165 to the FHIR Sct Value Set."
* id = "table-hl70165-to-sct"
* url = "http://hl7.org/fhir/uv/v2mappings/ConceptMap/table-hl70165-to-sct"
* name = "TableHL70165ToSct"
* sourceUri = "http://terminology.hl7.org/ValueSet/v2-0165"
* insert PublicationData
* extension[0].url = "http://hl7.org/fhir/uv/v2mappings/StructureDefinition/RelatedArtifact"
* extension[0].extension[0].url = "type"
* extension[0].extension[0].valueCode = #derived-from
* extension[0].extension[1].url = "label"
* extension[0].extension[1].valueString = "Table HL70165 to Sct.fsh"
* extension[0].extension[2].url = "url"
* extension[0].extension[2].valueUri = "https://docs.google.com/spreadsheets/d/1pbHMqDWj5teLxWUwmQLEwU8it8XATlfUpPg1BjKDv2c/edit?gid=0#gid=0"
* group[0].source = "http://terminology.hl7.org/CodeSystem/v2-0165"
* group[0].target = "http://snomed.info/sct"
* group[0].element[0].code = #CH
* group[0].element[0].display = "Chew"
* group[0].element[0].target.equivalence = #equivalent
* group[0].element[0].target.code = #419747000
* group[0].element[0].target.display = "Chew"
* group[0].element[1].code = #DI
* group[0].element[1].display = "Dissolve"
* group[0].element[1].target.equivalence = #equivalent
* group[0].element[1].target.code = #421682005
* group[0].element[1].target.display = "Dissolve"
* group[0].element[2].code = #DU
* group[0].element[2].display = "Dust"
* group[0].element[2].target.equivalence = #unmatched
* group[0].element[3].code = #IF
* group[0].element[3].display = "Infiltrate"
* group[0].element[3].target.equivalence = #unmatched
* group[0].element[4].code = #IS
* group[0].element[4].display = "Insert"
* group[0].element[4].target.equivalence = #equivalent
* group[0].element[4].target.code = #421257003
* group[0].element[4].target.display = "Insert"
* group[0].element[5].code = #IR
* group[0].element[5].display = "Irrigate"
* group[0].element[5].target.equivalence = #unmatched
* group[0].element[6].code = #IVPB
* group[0].element[6].display = "IV Piggyback"
* group[0].element[6].target.equivalence = #unmatched
* group[0].element[7].code = #IVP
* group[0].element[7].display = "IV Push"
* group[0].element[7].target.equivalence = #unmatched
* group[0].element[8].code = #NB
* group[0].element[8].display = "Nebulized"
* group[0].element[8].target.equivalence = #unmatched
* group[0].element[9].code = #PT
* group[0].element[9].display = "Paint"
* group[0].element[9].target.equivalence = #unmatched
* group[0].element[10].code = #PF
* group[0].element[10].display = "Perfuse"
* group[0].element[10].target.equivalence = #unmatched
* group[0].element[11].code = #SH
* group[0].element[11].display = "Shampoo"
* group[0].element[11].target.equivalence = #equivalent
* group[0].element[11].target.code = #420606003
* group[0].element[11].target.display = "Shampoo"
* group[0].element[12].code = #SO
* group[0].element[12].display = "Soak"
* group[0].element[12].target.equivalence = #unmatched
* group[0].element[13].code = #WA
* group[0].element[13].display = "Wash"
* group[0].element[13].target.equivalence = #equivalent
* group[0].element[13].target.code = #422152000
* group[0].element[13].target.display = "Wash"
* group[0].element[14].code = #WI
* group[0].element[14].display = "Wipe"
* group[0].element[14].target.equivalence = #unmatched
