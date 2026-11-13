
This ConceptMap represents the mapping from the HL7 V2 Table HL70119 to the FHIR Request Status Value Set. See also the <a href='https://github.com/HL7/v2-to-fhir/blob/master/input/fsh/Table HL70119 to Request Status.fsh'>FHIR Shorthand</a> or the <a href='https://github.com/HL7/v2-to-fhir/blob/master/mappings/codesystems/HL7 Concept Map - FHIR E2_ OrderControlCode%5BServiceRequest.status%5D - Sheet1.csv'>CSV Source</a>.
<div class='v2fhir-toggle-bar d-flex justify-content-center flex-wrap'>
<button type='button' class='btn btn-outline-primary v2fhir-toggle-btn' data-tag='R4' onclick="updateStates('R4')">R4</button>
<button type='button' class='btn btn-outline-primary v2fhir-toggle-btn' data-tag='R6' onclick="updateStates('R6')">R6</button>
</div>

<table class='grid'><thead>
<tr><th colspan='3' style='border-right: 2px solid black;'>HL7 v2</th><th colspan='1'>FHIR Version</th><th colspan='3'>HL7 FHIR</th></tr>
<tr><th title=''>Code</th><th title=''>Text</th><td style='border-right: 2px' title=''>Code System</td><th title='The FHIR release(s) this row&apos;s mapping applies to.'>Core</th><th title=''>Code</th><th title=''>Display</th><th title=''>Code System</th></tr></thead>
<tbody>
<tr class='R4R6'><td>AF</td><td>Order/service refill request approval</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td>active</td><td>Active</td><td><a href='https://hl7.org/fhir/R4/codesystem-request-status.html'>http://hl7.org/fhir/request-status</a></td></tr>
<tr class='R4R6'><td>CA</td><td>Cancel order/service request</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td>active</td><td>Active</td><td><a href='https://hl7.org/fhir/R4/codesystem-request-status.html'>http://hl7.org/fhir/request-status</a></td></tr>
<tr class='R4R6'><td>CH</td><td>Child order/service</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>CN</td><td>Combined result</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>CP</td><td>Cancel process step</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>CR</td><td>Canceled as requested</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td>revoked</td><td>Revoked</td><td><a href='https://hl7.org/fhir/R4/codesystem-request-status.html'>http://hl7.org/fhir/request-status</a></td></tr>
<tr class='R4R6'><td>DC</td><td>Discontinue order/service request</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td>revoked</td><td>Revoked</td><td><a href='https://hl7.org/fhir/R4/codesystem-request-status.html'>http://hl7.org/fhir/request-status</a></td></tr>
<tr class='R4R6'><td>DE</td><td>Data errors</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>DF</td><td>Order/service refill request denied</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td>revoked</td><td>Revoked</td><td><a href='https://hl7.org/fhir/R4/codesystem-request-status.html'>http://hl7.org/fhir/request-status</a></td></tr>
<tr class='R4R6'><td>DR</td><td>Discontinued as requested</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td>revoked</td><td>Revoked</td><td><a href='https://hl7.org/fhir/R4/codesystem-request-status.html'>http://hl7.org/fhir/request-status</a></td></tr>
<tr class='R4R6'><td>FU</td><td>Order/service refilled, unsolicited</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td>completed</td><td>Completed</td><td><a href='https://hl7.org/fhir/R4/codesystem-request-status.html'>http://hl7.org/fhir/request-status</a></td></tr>
<tr class='R4R6'><td>HD</td><td>Hold order request</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td>active</td><td>Active</td><td><a href='https://hl7.org/fhir/R4/codesystem-request-status.html'>http://hl7.org/fhir/request-status</a></td></tr>
<tr class='R4R6'><td>HR</td><td>On hold as requested</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td>on-hold</td><td>On Hold</td><td><a href='https://hl7.org/fhir/R4/codesystem-request-status.html'>http://hl7.org/fhir/request-status</a></td></tr>
<tr class='R4R6'><td>LI</td><td>Link order/service to patient care problem or goal</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>NA</td><td>Number assigned</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>NW</td><td>New order/Service</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td>active</td><td>Active</td><td><a href='https://hl7.org/fhir/R4/codesystem-request-status.html'>http://hl7.org/fhir/request-status</a></td></tr>
<tr class='R4R6'><td>OC</td><td>Order/service canceled</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td>revoked</td><td>Revoked</td><td><a href='https://hl7.org/fhir/R4/codesystem-request-status.html'>http://hl7.org/fhir/request-status</a></td></tr>
<tr class='R4R6'><td>OD</td><td>Order/service discontinued</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td>revoked</td><td>Revoked</td><td><a href='https://hl7.org/fhir/R4/codesystem-request-status.html'>http://hl7.org/fhir/request-status</a></td></tr>
<tr class='R4R6'><td>OE</td><td>Order/service released</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>OF</td><td>Order/service refilled as requested</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>OH</td><td>Order/service held</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td>on-hold</td><td>On Hold</td><td><a href='https://hl7.org/fhir/R4/codesystem-request-status.html'>http://hl7.org/fhir/request-status</a></td></tr>
<tr class='R4R6'><td>OK</td><td>Order/service accepted &amp; OK</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td>active</td><td>Active</td><td><a href='https://hl7.org/fhir/R4/codesystem-request-status.html'>http://hl7.org/fhir/request-status</a></td></tr>
<tr class='R4R6'><td>OP</td><td>Notification of order for outside dispense</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>OR</td><td>Released as requested</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>PA</td><td>Parent order/service</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>PR</td><td>Previous Results with new order/service</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td>active</td><td>Active</td><td><a href='https://hl7.org/fhir/R4/codesystem-request-status.html'>http://hl7.org/fhir/request-status</a></td></tr>
<tr class='R4R6'><td>PY</td><td>Notification of replacement order for outside dispense</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td>active</td><td>Active</td><td><a href='https://hl7.org/fhir/R4/codesystem-request-status.html'>http://hl7.org/fhir/request-status</a></td></tr>
<tr class='R4R6'><td>RE</td><td>Observations/Performed Service to follow</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>RF</td><td>Refill order/service request</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>RL</td><td>Release previous hold</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td>active</td><td>Active</td><td><a href='https://hl7.org/fhir/R4/codesystem-request-status.html'>http://hl7.org/fhir/request-status</a></td></tr>
<tr class='R4R6'><td>RO</td><td>Replacement order</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td>active</td><td>Active</td><td><a href='https://hl7.org/fhir/R4/codesystem-request-status.html'>http://hl7.org/fhir/request-status</a></td></tr>
<tr class='R4R6'><td>RP</td><td>Order/service replace request</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>RQ</td><td>Replaced as requested</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td>active</td><td>Active</td><td><a href='https://hl7.org/fhir/R4/codesystem-request-status.html'>http://hl7.org/fhir/request-status</a></td></tr>
<tr class='R4R6'><td>RR</td><td>Request received</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>RU</td><td>Replaced unsolicited</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>SC</td><td>Status changed</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>SN</td><td>Send order/service number</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>SR</td><td>Response to send order/service status request</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>SS</td><td>Send order/service status request</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>UA</td><td>Unable to accept order/service</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>UC</td><td>Unable to cancel</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>UD</td><td>Unable to discontinue</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>UF</td><td>Unable to refill</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>UH</td><td>Unable to put on hold</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>UM</td><td>Unable to replace</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>UN</td><td>Unlink order/service from patient care problem or goal</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>UR</td><td>Unable to release</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>UX</td><td>Unable to change</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>XO</td><td>Change order/service request</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>XR</td><td>Changed as requested</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>XX</td><td>Order/service changed, unsol.</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
<tr class='R4R6'><td>MC</td><td>Miscellaneous Charge - not associated with an order</td><td style='border-right: 2px'>HL70119</td><td>R4, R6</td><td></td><td></td><td></td></tr>
</tbody>
</table>
