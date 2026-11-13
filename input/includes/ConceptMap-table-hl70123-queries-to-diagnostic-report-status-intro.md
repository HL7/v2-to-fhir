
This ConceptMap represents the mapping from the HL7 V2 Table HL70123 to the FHIR Diagnostic Report Status Value Set. See also the <a href='https://github.com/HL7/v2-to-fhir/blob/master/input/fsh/Table HL70123%5BQueries%5D to Diagnostic Report Status.fsh'>FHIR Shorthand</a> or the <a href='https://github.com/HL7/v2-to-fhir/blob/master/mappings/codesystems/HL7 Concept Map - FHIR E2_ ResultStatus%5BNon-Queries%5D - Sheet1.csv'>CSV Source</a>.
<div class='v2fhir-toggle-bar d-flex justify-content-center flex-wrap'>
<button type='button' class='btn btn-outline-primary v2fhir-toggle-btn' data-tag='R4' onclick="updateStates('R4')">R4</button>
<button type='button' class='btn btn-outline-primary v2fhir-toggle-btn' data-tag='R6' onclick="updateStates('R6')">R6</button>
</div>

<table class='grid'><thead>
<tr><th colspan='3' style='border-right: 2px solid black;'>HL7 v2</th><th colspan='1'>FHIR Version</th><th colspan='1' title='If the condition is true, the mapping applies.'>Condition</th><th colspan='3'>HL7 FHIR</th></tr>
<tr><th title=''>Code</th><th title=''>Text</th><td style='border-right: 2px' title=''>Code System</td><th title='The FHIR release(s) this row&apos;s mapping applies to.'>Core</th><th title=''>ANTLR</th><th title=''>Code</th><th title=''>Display</th><th title=''>Code System</th></tr></thead>
<tbody>
<tr class='R4R6'><td>O</td><td>Order received; specimen not yet received</td><td style='border-right: 2px'>HL70123</td><td>R4, R6</td><td></td><td>registered</td><td>Registered</td><td><a href='https://hl7.org/fhir/R4/codesystem-diagnostic-report-status.html'>http://hl7.org/fhir/diagnostic-report-status</a></td></tr>
<tr class='R4R6'><td>I</td><td>No results available; specimen received, procedure incomplete</td><td style='border-right: 2px'>HL70123</td><td>R4, R6</td><td></td><td>registered</td><td>Registered</td><td><a href='https://hl7.org/fhir/R4/codesystem-diagnostic-report-status.html'>http://hl7.org/fhir/diagnostic-report-status</a></td></tr>
<tr class='R4R6'><td>S</td><td>No results available; procedure scheduled, but not done</td><td style='border-right: 2px'>HL70123</td><td>R4, R6</td><td></td><td>registered</td><td>Registered</td><td><a href='https://hl7.org/fhir/R4/codesystem-diagnostic-report-status.html'>http://hl7.org/fhir/diagnostic-report-status</a></td></tr>
<tr class='R4R6'><td>A</td><td>Some, but not all, results available</td><td style='border-right: 2px'>HL70123</td><td>R4, R6</td><td></td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>P</td><td>Preliminary</td><td style='border-right: 2px'>HL70123</td><td>R4, R6</td><td></td><td>preliminary</td><td>Preliminary</td><td><a href='https://hl7.org/fhir/R4/codesystem-diagnostic-report-status.html'>http://hl7.org/fhir/diagnostic-report-status</a></td></tr>
<tr class='R4R6'><td>C</td><td>Corrected, final</td><td style='border-right: 2px'>HL70123</td><td>R4, R6</td><td></td><td>corrected</td><td>Corrected</td><td><a href='https://hl7.org/fhir/R4/codesystem-diagnostic-report-status.html'>http://hl7.org/fhir/diagnostic-report-status</a></td></tr>
<tr class='R4R6'><td>R</td><td>Results stored; not yet verified</td><td style='border-right: 2px'>HL70123</td><td>R4, R6</td><td></td><td>partial</td><td>Partial</td><td><a href='https://hl7.org/fhir/R4/codesystem-diagnostic-report-status.html'>http://hl7.org/fhir/diagnostic-report-status</a></td></tr>
<tr class='R4R6'><td>F</td><td>Final results</td><td style='border-right: 2px'>HL70123</td><td>R4, R6</td><td></td><td>final</td><td>Final</td><td><a href='https://hl7.org/fhir/R4/codesystem-diagnostic-report-status.html'>http://hl7.org/fhir/diagnostic-report-status</a></td></tr>
<tr class='R4R6'><td>X</td><td>No results available; Order canceled</td><td style='border-right: 2px'>HL70123</td><td>R4, R6</td><td></td><td>cancelled</td><td>Cancelled</td><td><a href='https://hl7.org/fhir/R4/codesystem-diagnostic-report-status.html'>http://hl7.org/fhir/diagnostic-report-status</a></td></tr>
<tr class='R4R6'><td>Y</td><td>No order on record for this test</td><td style='border-right: 2px'>HL70123</td><td>R4, R6</td><td>IF NOT MAPPED ERROR</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>Z</td><td>No record of this patient</td><td style='border-right: 2px'>HL70123</td><td>R4, R6</td><td>IF NOT MAPPED ERROR</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>M</td><td>Corrected, not final</td><td style='border-right: 2px'>HL70123</td><td>R4, R6</td><td></td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>N</td><td>Procedure completed, results pending</td><td style='border-right: 2px'>HL70123</td><td>R4, R6</td><td></td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td></td><td></td><td style='border-right: 2px'></td><td>R4, R6</td><td></td><td>appended</td><td>Appended</td><td><a href='https://hl7.org/fhir/R4/codesystem-diagnostic-report-status.html'>http://hl7.org/fhir/diagnostic-report-status</a></td></tr>
<tr class='R4R6'><td></td><td></td><td style='border-right: 2px'></td><td>R4, R6</td><td></td><td>entered-in-errror</td><td>Entered in Error</td><td><a href='https://hl7.org/fhir/R4/codesystem-diagnostic-report-status.html'>http://hl7.org/fhir/diagnostic-report-status</a></td></tr>
<tr class='R4R6'><td></td><td></td><td style='border-right: 2px'></td><td>R4, R6</td><td></td><td>unknown</td><td>Unknown</td><td><a href='https://hl7.org/fhir/R4/codesystem-diagnostic-report-status.html'>http://hl7.org/fhir/diagnostic-report-status</a></td></tr>
</tbody>
</table>
