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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;


public class ConceptMapConverter extends ConverterImpl<ConceptMapInput> implements Converter {
	public static Map<String, String> vocabToLinkMap = new LinkedHashMap<>();
	public static final String UNSPECIFIED_MAPPING = "unspecified_mapping.html";
	
    public ConceptMapConverter(File f, String sourceUrl) throws IOException {
        super(ConceptMapInput.class, sourceUrl);
        load(f);
        String name = f.getName().toLowerCase().replaceAll("[^a-z_ ]+","");
        // The table name follows the last underscore, regardless of whether the sheet
        // name is "... Concept Map_ <table>..." (pre-E2) or "... Concept Map - FHIR
        // E2_ <table>..." (E2) - both leave the table name immediately after the last
        // "_" once digits/hyphens/brackets are stripped above. Anchoring on the literal
        // "map_ " (as before) broke once sheet titles started inserting a FHIR version
        // qualifier between "Map" and the table name.
        String afterLastUnderscore = StringUtils.substringAfterLast(name, "_");
        String link = afterLastUnderscore == null
            ? null : StringUtils.substringBefore(afterLastUnderscore.trim(), " ");
        if (StringUtils.isBlank(link)) {
            warn("link is null for: %s%n", 0, name);
            return;
        }
        if (StringUtils.containsIgnoreCase(getHtmlFileName(), "unknown")) {
        	// TODO: Skip these for now.
        	// warn("Linking to unknown (no FHIR Mapping Content) for %s%n", 0, getSourceFileName());
        	vocabToLinkMap.put(link, UNSPECIFIED_MAPPING);
        } else {
            vocabToLinkMap.put(link, getHtmlFileName());
        }
    }
    
    public static String getLinkFromName(String name) {
    	return vocabToLinkMap.get(name.toLowerCase().replaceAll("[^a-z]+",""));
    }

    @Override
    protected void writeIntro(List<ConceptMapInput> beans, PrintWriter w) {
        w.println(renderToggleButtons(beans));

        List<ConceptMapInput> rows = new ArrayList<>();
        List<Integer> lines = new ArrayList<>();
        int count = 0;
        for (ConceptMapInput bean: beans) {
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

        List<ColGroup<ConceptMapInput>> groups = Arrays.asList(
            new ColGroup<>("HL7 v2", Arrays.asList(
                new Col<>("Code", "", false, (ConceptMapInput b) -> escapeHtmlString(b.v2Code)),
                new Col<>("Text", "", false, (ConceptMapInput b) -> escapeHtmlString(b.v2Text)),
                new Col<>("Code System", "", true, (ConceptMapInput b) -> escapeHtmlString(b.v2CodeSystem))
            )),
            new ColGroup<>("FHIR Version", Arrays.asList(
                new Col<>("Core", "The FHIR release(s) this row's mapping applies to.",
                    false, (ConceptMapInput b) -> coreVersionDisplay(b.parseVersionTags())),
                new Col<>("Incubator", "The Incubator Version this row's mapping applies to, if not a core release.",
                    true, (ConceptMapInput b) -> incubatorVersionDisplay(b.parseVersionTags()))
            )),
            new ColGroup<>("Condition", "If the condition is true, the mapping applies.", Arrays.asList(
                new Col<>("ANTLR", "", false, (ConceptMapInput b) -> escapeHtmlString(b.conditionANTLR)),
                new Col<>("FHIRPath", "", false, (ConceptMapInput b) -> escapeHtmlString(b.conditionfhirPath)),
                new Col<>("Narrative", "", true, (ConceptMapInput b) -> escapeHtmlString(b.conditionNarrative))
            )),
            new ColGroup<>("HL7 FHIR", Arrays.asList(
                new Col<>("Code", "", false, (ConceptMapInput b) -> escapeHtmlString(b.fhirCode)),
                new Col<>("Proposed Extension", "", false, (ConceptMapInput b) -> escapeHtmlString(b.fhirExtension)),
                new Col<>("Display", "", false, (ConceptMapInput b) -> escapeHtmlString(b.fhirDisplay)),
                new Col<>("Code System", "", false,
                    (ConceptMapInput b, Integer line) -> makeFhirLink(b.fhirCodeSystem, line, b.parseVersionTags()))
            )),
            new ColGroup<>("Comments", true, Arrays.asList(
                new Col<>("Comments", "", false, (ConceptMapInput b) -> escapeHtmlString(b.comments))
            ))
        );

        int[] lineNumbers = lines.stream().mapToInt(Integer::intValue).toArray();
        renderIntroTable(rows, lineNumbers, w, groups, (ConceptMapInput b) -> comboClass(b.parseVersionTags()));
    }
}
