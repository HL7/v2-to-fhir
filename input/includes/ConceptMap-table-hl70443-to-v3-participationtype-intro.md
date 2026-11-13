
This ConceptMap represents the mapping from the HL7 V2 Table HL70443 to the FHIR V3 ParticipationType Value Set. See also the <a href='https://github.com/HL7/v2-to-fhir/blob/master/input/fsh/Table HL70443 to V3 ParticipationType.fsh'>FHIR Shorthand</a> or the <a href='https://github.com/HL7/v2-to-fhir/blob/master/mappings/codesystems/HL7 Concept Map - FHIR E2_ ProviderRole - Sheet1.csv'>CSV Source</a>.
<div class='v2fhir-toggle-bar d-flex justify-content-center flex-wrap'>
<button type='button' class='btn btn-outline-primary v2fhir-toggle-btn' data-tag='R4' onclick="updateStates('R4')">R4</button>
<button type='button' class='btn btn-outline-primary v2fhir-toggle-btn' data-tag='R6' onclick="updateStates('R6')">R6</button>
</div>

<table class='grid'><thead>
<tr><th colspan='3' style='border-right: 2px solid black;'>HL7 v2</th><th colspan='1'>FHIR Version</th><th colspan='3'>HL7 FHIR</th></tr>
<tr><th title=''>Code</th><th title=''>Text</th><td style='border-right: 2px' title=''>Code System</td><th title='The FHIR release(s) this row&apos;s mapping applies to.'>Core</th><th title=''>Code</th><th title=''>Display</th><th title=''>Code System</th></tr></thead>
<tbody>
<tr class='R4R6'><td>AD</td><td>Admitting</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td>ADM</td><td>admitter</td><td><a href='https://hl7.org/fhir/R4/v3/ParticipationType/cs.html'>http://terminology.hl7.org/CodeSystem/v3-ParticipationType</a></td></tr>
<tr class='R4R6'><td>AP</td><td>Administering Provider</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>AT</td><td>Attending</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td>ATND</td><td>attender</td><td><a href='https://hl7.org/fhir/R4/v3/ParticipationType/cs.html'>http://terminology.hl7.org/CodeSystem/v3-ParticipationType</a></td></tr>
<tr class='R4R6'><td>CLP</td><td>Collecting Provider</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>CP</td><td>Consulting Provider</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td>CON</td><td>consultant</td><td><a href='https://hl7.org/fhir/R4/v3/ParticipationType/cs.html'>http://terminology.hl7.org/CodeSystem/v3-ParticipationType</a></td></tr>
<tr class='R4R6'><td>DP</td><td>Dispensing Provider</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>EP</td><td>Entering Provider (probably not the same as transcriptionist?)</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>FHCP</td><td>Family Health Care Professional</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>IP</td><td>Initiating Provider (as in action by)</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>MDIR</td><td>Medical Director</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>OP</td><td>Ordering Provider</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>PH</td><td>Pharmacist   (not sure how to dissect Pharmacist/Treatment Supplier's Verifier ID)</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>PP</td><td>Primary Care Provider</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td>446050000</td><td>	PCP - Primary care physician</td><td><a href='http://snomed.info/sct'>http://snomed.info/sct</a></td></tr>
<tr class='R4R6'><td>RO</td><td>Responsible Observer</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>RP</td><td>Referring Provider</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td>REF</td><td>referrer</td><td><a href='https://hl7.org/fhir/R4/v3/ParticipationType/cs.html'>http://terminology.hl7.org/CodeSystem/v3-ParticipationType</a></td></tr>
<tr class='R4R6'><td>RT</td><td>Referred to Provider</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>TR</td><td>Transcriptionist</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>PI</td><td>Primary Interpreter</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td>40570005</td><td>Interpreter</td><td><a href='http://snomed.info/sct'>http://snomed.info/sct</a></td></tr>
<tr class='R4R6'><td>AI</td><td>Assistant/Alternate Interpreter</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>TN</td><td>Technician</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>VP</td><td>Verifying Provider</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>VPS</td><td>Verifying Pharmaceutical Supplier   (not sure how to dissect Pharmacist/Treatment Supplier's Verifier ID)</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>VTS</td><td>Verifying Treatment Supplier   (not sure how to dissect Pharmacist/Treatment Supplier's Verifier ID)</td><td style='border-right: 2px'>HL70443</td><td>R4, R6</td><td></td><td></td><td></td></tr>
</tbody>
</table>
