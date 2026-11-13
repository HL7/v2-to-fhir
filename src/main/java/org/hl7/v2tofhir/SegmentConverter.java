package org.hl7.v2tofhir;
/*
 * Copyright 2020 Audiacious Inquiry, Inc.
 * 
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy
 * of the License at http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations
 * under the License.
 */
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

public class SegmentConverter extends ConverterImpl<SegmentInput> implements Converter {

    public SegmentConverter(File f, String sourceUrl) throws IOException {
        super(SegmentInput.class, sourceUrl);
        load(f);
    }

    @Override
    protected void writeIntro(List<SegmentInput> beans, PrintWriter w) {
        w.println(renderToggleButtons(beans));

        List<SegmentInput> rows = new ArrayList<>();
        List<Integer> lines = new ArrayList<>();
        int count = 0;
        for (SegmentInput bean : beans) {
            if (count++ < 2) {
                continue;
            }
            if (bean.isBlank()) {
                continue;
            }
            if (StringUtils.isBlank(bean.v2Code)) {
                warn("Row has no V2 identifier%n", count);
            }
            rows.add(bean);
            lines.add(count);
        }

        List<ColGroup<SegmentInput>> groups = Arrays.asList(
            new ColGroup<>("HL7 v2", Arrays.asList(
                new Col<>("Sort Order", "Rows are listed in sequence of how they appear in the v2 standard. "
                    + "The first column, Sort Order, provides a sort order that can re-create "
                    + "the original v2 standard sequence in case one opts to re-sort/filter the rows.",
                    false, (SegmentInput b) -> b.v2Sort),
                new Col<>("Identifier", "Contains the formal Segment Name and Field Sequence according to the "
                    + "base standard using \"-\" as the delimiter.", false,
                    (SegmentInput b) -> makeV2PlusIdentifierLink(b.v2Code, escapeHtmlString(b.v2Code))),
                new Col<>("Name", "The formal name of the field in the most current published version.",
                    false, (SegmentInput b) -> escapeHtmlString(b.v2Name)),
                new Col<>("Data Type", "The data type of the field in the most current published version if not "
                    + "deprecated, otherwise the data type at the time it was deprecated and removed.",
                    false, (SegmentInput b) -> makeV2PlusDatatypeLink(b.v2Datatype, b.v2Datatype)),
                new Col<>("Min", "The V2 min cardinality expressed numerically.", false, (SegmentInput b) -> b.v2Min),
                new Col<>("Max", "The V2 max cardinality expressed numerically.", true, (SegmentInput b) -> b.v2Max)
            )),
            new ColGroup<>("FHIR Version", Arrays.asList(
                new Col<>("Core", "The FHIR release(s) this row's mapping applies to.",
                    false, (SegmentInput b) -> coreVersionDisplay(b.parseVersionTags())),
                new Col<>("Incubator", "The Incubator Version this row's mapping applies to, if not a core release.",
                    true, (SegmentInput b) -> incubatorVersionDisplay(b.parseVersionTags()))
            )),
            new ColGroup<>("Condition", "If the condition is true, the mapping applies.", Arrays.asList(
                new Col<>("ANTLR", "Condition in an easy to read syntax (Computable ANTLR)",
                    false, (SegmentInput b) -> escapeHtmlString(b.conditionANTLR)),
                new Col<>("FHIRPath", "Condition in FHIRPath Notation",
                    false, (SegmentInput b) -> escapeHtmlString(b.conditionfhirPath)),
                new Col<>("Narrative", "Condition expressed in narrative form",
                    true, (SegmentInput b) -> escapeHtmlString(b.conditionNarrative))
            )),
            new ColGroup<>("HL7 FHIR", Arrays.asList(
                new Col<>("FHIR Attribute", "An existing FHIR attribute in the target FHIR version.", false,
                    (SegmentInput b, Integer line) -> makeFhirLink(b.fhirCode, line, b.parseVersionTags())),
                new Col<>("Extension", "A proposed extension. It will be expressed with #ext-...# around the "
                    + "proposed name. ", false, (SegmentInput b) -> escapeHtmlString(b.fhirExtension)),
                new Col<>("Data Type", "The FHIR attribute's data type in the target FHIR version.", false,
                    (SegmentInput b, Integer line) -> makeFhirLink(b.fhirDatatype, line, b.parseVersionTags())),
                new Col<>("Min", "The FHIR min cardinality expressed numerically.", false, (SegmentInput b) -> b.fhirMin),
                new Col<>("Max", "The FHIR max cardinality expressed numerically.", false, (SegmentInput b) -> b.fhirMax),
                new Col<>("Data Type Mapping", "The URL to the Data Type Map that is to be used for the attribute "
                    + "in this segment.", false,
                    (SegmentInput b, Integer line) -> makeDataTypeLink(b.v2DataTypeMap, b.fhirDatatype, line)),
                new Col<>("Vocabulary Mapping", "Applies to IS, ID, CE, CEN and CWE", false,
                    (SegmentInput b, Integer line) -> makeTableLink(b.fhirVocab, line)),
                new Col<>("Assignment", "The fixed or computed value to assign", false,
                    (SegmentInput b) -> escapeHtmlString(b.fhirValue))
            )),
            new ColGroup<>("Comments", true, Arrays.asList(
                new Col<>("Comments", "", false, (SegmentInput b) -> escapeHtmlString(b.comments))
            ))
        );

        int[] lineNumbers = lines.stream().mapToInt(Integer::intValue).toArray();
        renderIntroTable(rows, lineNumbers, w, groups, (SegmentInput b) -> comboClass(b.parseVersionTags()));
    }

}
