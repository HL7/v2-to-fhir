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

public class MessageConverter extends ConverterImpl<MessageInput> implements Converter {

    public MessageConverter(File f, String sourceUrl) throws IOException {
        super(MessageInput.class, sourceUrl);
        load(f);
    }

    @Override
    protected void writeIntro(List<MessageInput> beans, PrintWriter w) {
        w.println(renderToggleButtons(beans));

        List<MessageInput> rows = new ArrayList<>();
        List<Integer> lines = new ArrayList<>();
        int count = 0;
        for (MessageInput bean: beans) {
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

        List<ColGroup<MessageInput>> groups = Arrays.asList(
            new ColGroup<>("HL7 v2", Arrays.asList(
                new Col<>("Sort Order", "Rows are listed in sequence of how they appear in the v2 standard. "
                    + "The first column, Sort Order, provides a sort order that can re-create "
                    + "the original v2 standard sequence in case one opts to re-sort/filter the rows.",
                    false, (MessageInput b) -> b.v2Sort),
                new Col<>("Identifier", "Contains an xml/json like path using the HL7 v2 XML approach of "
                    + "[MessageStructure].[GroupName or CHOICE].[SegmentName] where there may be multiple Group "
                    + "Names in play.", false, (MessageInput b) -> b.v2Code),
                new Col<>("Syntax", "Contains the first column of the Message Structure Table in the base standard.",
                    false, (MessageInput b) -> escapeHtmlString(b.v2Message)),
                new Col<>("Name", "The formal name of the segment or group.",
                    false, (MessageInput b) -> escapeHtmlString(b.v2Name)),
                new Col<>("Min", "The min cardinality expressed numerically.", false, (MessageInput b) -> b.v2Min),
                new Col<>("Max", "The max cardinality expressed numerically.", true, (MessageInput b) -> b.v2Max)
            )),
            new ColGroup<>("FHIR Version", Arrays.asList(
                new Col<>("Core", "The FHIR release(s) this row's mapping applies to.",
                    false, (MessageInput b) -> coreVersionDisplay(b.parseVersionTags())),
                new Col<>("Incubator", "The Incubator Version this row's mapping applies to, if not a core release.",
                    true, (MessageInput b) -> incubatorVersionDisplay(b.parseVersionTags()))
            )),
            new ColGroup<>("Condition", "If the condition is true, the mapping applies.", Arrays.asList(
                new Col<>("ANTLR", "Condition in an easy to read syntax (Computable ANTLR)",
                    false, (MessageInput b) -> escapeHtmlString(b.conditionANTLR)),
                new Col<>("FHIRPath", "Condition in FHIRPath Notation",
                    false, (MessageInput b) -> escapeHtmlString(b.conditionfhirPath)),
                new Col<>("Narrative", "Condition expressed in narrative form",
                    true, (MessageInput b) -> escapeHtmlString(b.conditionNarrative))
            )),
            new ColGroup<>("HL7 FHIR", Arrays.asList(
                new Col<>("Primary Target", "The FHIR resource that is the main resource that the v2 segment will "
                    + "map to.", false, (MessageInput b, Integer line) -> makeFhirLink(b.fhirCode, line, b.parseVersionTags())),
                new Col<>("Segment Map", "The URL to the Segment Map that is to be used for the segment in this "
                    + "message structure in this location.", false,
                    (MessageInput b, Integer line) -> makeSegmentLink(b.segmentMap, b.fhirCode, line)),
                new Col<>("References", "Defines for the Primary Target resource which resource.id it needs to "
                    + "reference.", false, (MessageInput b) -> escapeHtmlString(b.reference))
            )),
            new ColGroup<>("Comments", true, Arrays.asList(
                new Col<>("Comments", "Comments about the mapping", false, (MessageInput b) -> escapeHtmlString(b.comments))
            ))
        );

        int[] lineNumbers = lines.stream().mapToInt(Integer::intValue).toArray();
        renderIntroTable(rows, lineNumbers, w, groups, (MessageInput b) -> comboClass(b.parseVersionTags()));
    }

}
