
This ConceptMap represents the mapping from the HL7 V2 Table HL70085 to the FHIR Observation Status Value Set. See also the <a href='https://github.com/HL7/v2-to-fhir/blob/master/input/fsh/Table HL70085 to Observation Status.fsh'>FHIR Shorthand</a> or the <a href='https://github.com/HL7/v2-to-fhir/blob/master/mappings/codesystems/HL7 Concept Map - FHIR E2_ ObservationResultStatusCodesInterpretation - Sheet1.csv'>CSV Source</a>.
<div class='v2fhir-toggle-bar d-flex justify-content-center flex-wrap'>
<button type='button' class='btn btn-outline-primary v2fhir-toggle-btn' data-tag='R4' onclick="updateStates('R4')">R4</button>
<button type='button' class='btn btn-outline-primary v2fhir-toggle-btn' data-tag='R6' onclick="updateStates('R6')">R6</button>
</div>

<table class='grid'><thead>
<tr><th colspan='3' style='border-right: 2px solid black;'>HL7 v2</th><th colspan='1'>FHIR Version</th><th colspan='4'>HL7 FHIR</th></tr>
<tr><th title=''>Code</th><th title=''>Text</th><td style='border-right: 2px' title=''>Code System</td><th title='The FHIR release(s) this row&apos;s mapping applies to.'>Core</th><th title=''>Code</th><th title=''>Proposed Extension</th><th title=''>Display</th><th title=''>Code System</th></tr></thead>
<tbody>
<tr class='R4R6'><td>A</td><td>Amended based on adjustments provided by the Placer (Physician) regarding patient demographics (such as age and/or gender or other patient specific information</td><td style='border-right: 2px'>HL70085</td><td>R4, R6</td><td>amended</td><td></td><td>Amended</td><td><a href='https://hl7.org/fhir/R4/codesystem-observation-status.html'>http://hl7.org/fhir/observation-status</a></td></tr>
<tr class='R4R6'><td>B</td><td>Appended Report - Final results reviewed and further information provided for clarity without change to the original result values.</td><td style='border-right: 2px'>HL70085</td><td>R4, R6</td><td></td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>C</td><td>Record coming over is a correction and thus replaces a final result</td><td style='border-right: 2px'>HL70085</td><td>R4, R6</td><td>corrected</td><td></td><td>Corrected</td><td><a href='https://hl7.org/fhir/R4/codesystem-observation-status.html'>http://hl7.org/fhir/observation-status</a></td></tr>
<tr class='R4R6'><td>D</td><td>Deletes the OBX record</td><td style='border-right: 2px'>HL70085</td><td>R4, R6</td><td>entered-in-error</td><td></td><td>Entered in Error</td><td><a href='https://hl7.org/fhir/R4/codesystem-observation-status.html'>http://hl7.org/fhir/observation-status</a></td></tr>
<tr class='R4R6'><td>F</td><td>Final results</td><td style='border-right: 2px'>HL70085</td><td>R4, R6</td><td>final</td><td></td><td>Final</td><td><a href='https://hl7.org/fhir/R4/codesystem-observation-status.html'>http://hl7.org/fhir/observation-status</a></td></tr>
<tr class='R4R6'><td>I</td><td>Specimen in Lab; results pending</td><td style='border-right: 2px'>HL70085</td><td>R4, R6</td><td></td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>N</td><td>Not asked; used to affirmatively document that the observation identified in the OBX was not sought when the universal service ID in OBR-4 implies that it would be sought.</td><td style='border-right: 2px'>HL70085</td><td>R4, R6</td><td></td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>O</td><td>Order detail description only (no result)</td><td style='border-right: 2px'>HL70085</td><td>R4, R6</td><td></td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>P</td><td>Preliminary results</td><td style='border-right: 2px'>HL70085</td><td>R4, R6</td><td>preliminary</td><td></td><td>Preliminary</td><td><a href='https://hl7.org/fhir/R4/codesystem-observation-status.html'>http://hl7.org/fhir/observation-status</a></td></tr>
<tr class='R4R6'><td>R</td><td>Results entered -- not verified</td><td style='border-right: 2px'>HL70085</td><td>R4, R6</td><td></td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>S</td><td>Partial results.   Deprecated. Retained only for backward compatibility as of V2.6.</td><td style='border-right: 2px'>HL70085</td><td>R4, R6</td><td></td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>V</td><td>Verified - Final results reviewed and confirmed to be correct, no change to result value, normal range or abnormal flag</td><td style='border-right: 2px'>HL70085</td><td>R4, R6</td><td></td><td>Create JIRA: Final results reviewed and confirmed to be correct, no change to result value, normal range or abnormal flag</td><td></td><td></td></tr>
<tr class='R4R6'><td>X</td><td>Results cannot be obtained for this observation</td><td style='border-right: 2px'>HL70085</td><td>R4, R6</td><td>cancelled</td><td></td><td></td><td><a href='https://hl7.org/fhir/R4/codesystem-observation-status.html'>http://hl7.org/fhir/observation-status</a></td></tr>
<tr class='R4R6'><td>U</td><td>Results status change to final without retransmitting results already sent as 'preliminary.'  E.g., radiology changes status from preliminary to final</td><td style='border-right: 2px'>HL70085</td><td>R4, R6</td><td></td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>W</td><td>Post original as wrong, e.g., transmitted for wrong patient</td><td style='border-right: 2px'>HL70085</td><td>R4, R6</td><td>entered-in-error</td><td></td><td>Entered in Error</td><td><a href='https://hl7.org/fhir/R4/codesystem-observation-status.html'>http://hl7.org/fhir/observation-status</a></td></tr>
<tr class='R4R6'><td></td><td></td><td style='border-right: 2px'></td><td>R4, R6</td><td></td><td>now</td><td></td><td></td></tr>
<tr class='R4R6'><td></td><td></td><td style='border-right: 2px'></td><td>R4, R6</td><td></td><td>draft update</td><td></td><td></td></tr>
</tbody>
</table>
