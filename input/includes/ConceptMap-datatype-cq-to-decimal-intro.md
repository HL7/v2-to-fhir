
This ConceptMap represents the mapping from the HL7 V2 CQ Data Type to the FHIR decimal Data Type. See also the <a href='https://github.com/HL7/v2-to-fhir/blob/master/input/fsh/Datatype CQ to decimal.fsh'>FHIR Shorthand</a> or the <a href='https://github.com/HL7/v2-to-fhir/blob/master/mappings/datatypes/HL7 Data Type - FHIR E2_ CQ%5Bdecimal%5D - Sheet1.csv'>CSV Source</a>.
<div class='v2fhir-toggle-bar d-flex justify-content-center flex-wrap'>
<button type='button' class='btn btn-outline-primary v2fhir-toggle-btn' data-tag='R4' onclick="updateStates('R4')">R4</button>
<button type='button' class='btn btn-outline-primary v2fhir-toggle-btn' data-tag='R6' onclick="updateStates('R6')">R6</button>
</div>

<table class='grid'><thead>
<tr><th colspan='6' style='border-right: 2px solid black;'>HL7 v2</th><th colspan='1'>FHIR Version</th><th colspan='4'>HL7 FHIR</th></tr>
<tr><th title='Rows are listed in sequence of how they appear in the v2 standard. The first column, Sort Order, provides a sort order that can re-create the original v2 standard sequence in case one opts to re-sort/filter the rows.'>Sort Order</th><th title='Contains the formal Data Type Name and Component Sequence according to the base standard using &quot;.&quot; as the delimiter.'>Identifier</th><th title='The formal name of the field in the most current published version.'>Name</th><th title='The data type of the field in the most current published version if not deprecated, otherwise the data type at the time it was deprecated and removed.'>Data Type</th><th title='The V2 min cardinality expressed numerically.'>Min</th><td style='border-right: 2px' title='The V2 max cardinality expressed numerically.'>Max</td><th title='The FHIR release(s) this row&apos;s mapping applies to.'>Core</th><th title='An existing FHIR attribute in the target FHIR version.'>FHIR Attribute</th><th title='The FHIR attribute&apos;s data type in the target FHIR version.'>Data Type</th><th title='The FHIR min cardinality expressed numerically.'>Min</th><th title='The FHIR max cardinality expressed numerically.'>Max</th></tr></thead>
<tbody>
<tr class='R4R6'><td>1</td><td><a href='https://hl7.eu/HL7v2plus/StructureDefinition-CQ-definitions.html#diff_CQ.1'>CQ.1</a></td><td>Quantity</td><td><a href='https://hl7.eu/HL7v2plus/StructureDefinition-NM.html'>NM</a></td><td>0</td><td style='border-right: 2px'>1</td><td>R4, R6</td><td><a href='https://hl7.org/fhir/R4/datatypes-definitions.html#decimal.decimal.$value'>decimal.$value</a></td><td><a href='https://hl7.org/fhir/R4/datatypes.html#decimal'>decimal</a></td><td>0</td><td>1</td></tr>
<tr class='R4R6'><td>2</td><td><a href='https://hl7.eu/HL7v2plus/StructureDefinition-CQ-definitions.html#diff_CQ.2'>CQ.2</a></td><td>Units</td><td><a href='https://hl7.eu/HL7v2plus/StructureDefinition-CWE.html'>CWE</a></td><td>0</td><td style='border-right: 2px'>1</td><td>R4, R6</td><td></td><td></td><td></td><td></td></tr>
</tbody>
</table>
