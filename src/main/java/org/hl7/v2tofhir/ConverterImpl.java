package org.hl7.v2tofhir;
/*
 * Copyright 2020 Audacious Inquiry, Inc.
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
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.ArrayList;
import java.util.function.Function;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Strings;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.commons.lang3.tuple.Triple;
import org.apache.commons.text.WordUtils;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.bean.CsvToBeanBuilder;
import com.opencsv.exceptions.CsvValidationException;

public abstract class ConverterImpl<T extends Convertible> implements Converter {

    private static final String DATA_TYPE = "Data Type";
	private static final String HTML_SUFFIX = ".html";
	private static final String MESSAGE_TYPE = "Message";
	private static final String DATATYPE_TYPE = "Datatype";
	private static final String SEGMENT_TYPE = "Segment";
	private static final String TABLE_TYPE = "Table";
	private static final String CONCEPT_MAP_FILENAME = "ConceptMap-";
	private static final String FHIR_BASE = "https://hl7.org/fhir/R4/";
	// FHIR R6's documentation base is dynamically resolved (see resolveFhirBaseR6()) rather
	// than a fixed constant, since it currently doesn't have a stable "/R6/" published path
	// (confirmed 404 as of this change) - only the versioned snapshot build does. Once R6
	// publishes at a stable path, this resolves to it automatically with no code change.
	private static final String FHIR_BASE_R6_STABLE = "https://hl7.org/fhir/R6/";
	private static final String FHIR_BASE_R6_SNAPSHOT = "https://hl7.org/fhir/6.0.0-snapshot1/";
	/** System property overriding R6's documentation base outright, skipping the network probe below. */
	private static final String FHIR_BASE_R6_PROPERTY = "v2fhir.r6.base";
	private static String fhirBaseR6Cache = null;
	private static final String FHIR_TERM = "http://terminology.hl7.org/";
    private static final String IG_URL = "http://hl7.org/fhir/uv/v2mappings";
    private static boolean reportErrorsOnly = false;
    private static int errCount = 0;
    private static int warnCount = 0;
    private static File errorOutput = new File(".", "ConvertErrors.log");
    private static PrintWriter log = null;
    private final String sourceUrl;
    private String fhirPart;
    public static class Row {
        String sourceCode;
        String sourceDisplay;
        String sourceType;
        String sourceMin;
        String sourceMax;
        String targetCode;
        String targetType;
        String targetDisplay;
        String targetMin;
        String targetMax;
        String conditionFHIRPath;
        String conditionANTLR;
        String conditionNarrative;
        String dataType;
        String mapping;
        String comments;
        String targetValue;
        String vocab;
        String segmentMap;
        String references;
        String v2CodeSystem;
        String fhirCodeSystem;
        /** FHIR release(s) (e.g. "F-R4", "F-R6") this row applies to; empty if untagged. */
        Set<String> versionTags = java.util.Collections.emptySet();
    }

    private static Map<String,Triple<String,Integer,String>> fhirLinks = new TreeMap<>();
    private static Map<String,Triple<String,Integer,String>> segmentLinks = new TreeMap<>();
    private static Map<String,Triple<String,Integer,String>> tableLinks = new TreeMap<>();
    private static Map<String,Triple<String,Integer,String>> dataTypeLinks = new TreeMap<>();
    private static final String[] KNOWN_CODESYSTEM_URLS = { Converter.SNOMEDCT_URL };
	private static final String ANTLR_PROPERTY = "Computable-ANTLR";
	private static final String FHIRPATH_PROPERTY = "Computable-FHIRPath";
	private static final String NARRATIVE_PROPERTY = "Narrative-Condition";

    private static Map<String, String> mappedLinks  = new HashMap<>();
    static {
        mappedLinks.put("Reference", FHIR_BASE + "references.html");
        mappedLinks.put("Meta", FHIR_BASE + "resource.html#Meta");
        mappedLinks.put("xhtml", FHIR_BASE + "narrative.html#xhtml");
        mappedLinks.put("Narrative", FHIR_BASE + "narrative.html#Narrative");
        mappedLinks.put("Extension", FHIR_BASE + "extensibility.html#Extension");
        mappedLinks.put("Dosage", FHIR_BASE + "dosage.html#Dosage");
        mappedLinks.put("ContactDetail", FHIR_BASE + "metadatatypes.html#ContactDetail");
        mappedLinks.put("Contributor", FHIR_BASE + "metadatatypes.html#Contributor");
        mappedLinks.put("DataRequirement", FHIR_BASE + "metadatatypes.html#DataRequirement");
        mappedLinks.put("RelatedArtifact", FHIR_BASE + "metadatatypes.html#RelatedArtifact");
        mappedLinks.put("UsageContext", FHIR_BASE + "metadatatypes.html#UsageContext");
        mappedLinks.put("ParameterDefinition", FHIR_BASE + "metadatatypes.html#ParameterDefinition");
        mappedLinks.put("Expression", FHIR_BASE + "metadatatypes.html#Expression");
        mappedLinks.put("TriggerDefinition", FHIR_BASE + "metadatatypes.html#TriggerDefinition");
    }

    private String source;
    private String sourceName;
    private String qualifier;
    private String target;
    private String targetName;
    private String filename = null;
    private File theSource;
    private String type;
    private List<T> beans;
    private Class<T> classType;

    protected ConverterImpl(Class<T> classType, String sourceUrl) {
        this.classType = classType;
        this.sourceUrl = sourceUrl;
    }

    @Override
    public String getType() {
        return type;
    }

    @Override
    public void load(File f) throws IOException {
        String[] parts = null;
        theSource = f;
        filename = f.getName();
        fhirPart = StringUtils.substringBefore(
            StringUtils.substringBefore(StringUtils.substringAfter(filename, "["), "]"), "-").trim();

        qualifier = StringUtils.substringBefore(StringUtils.substringAfter(filename,"["),"]");
        target = null;
        if (!qualifier.isEmpty()) {
            qualifier = qualifier.replace(" ", "");
            if (qualifier.contains("-")) {
                target = StringUtils.substringBefore(qualifier, "-");
                qualifier = "[" + StringUtils.substringAfter(qualifier, "-") + "]";
            } else {
                target = qualifier;
                qualifier = "";
            }
        }
        filename = filename.replace("ConceptMap", "Concept Map");
        parts = filename.split("\\s*[\\._\\-]\\s*");
        sourceName = source = StringUtils.substringBefore(parts[2], "[");
        targetName = target;
        if (target != null) {
            targetName = target.replace(HTML_SUFFIX, "");
        }

        // Match leniently (case-insensitive, "HL7 " prefix optional) rather than requiring
        // an exact "HL7 <Type>" substring - some source sheet titles are missing the "HL7 "
        // prefix (a data-entry inconsistency upstream), and Convert.getType() already
        // dispatches to the right *Converter subclass leniently, so ConverterImpl.load()
        // should recognize the same files consistently rather than leaving type null and
        // crashing map-table generation later.
        boolean isConceptMap = StringUtils.containsIgnoreCase(filename, "Concept Map");
        beans = loadBeans(f, isConceptMap);

        if (isConceptMap) {
            type = TABLE_TYPE;
            sourceName = parts[1];
            setTableNames();
        } else if (StringUtils.containsIgnoreCase(filename, "Segment")) {
            type = SEGMENT_TYPE;
        } else if (StringUtils.containsIgnoreCase(filename, "Data Type")) {
            type = DATATYPE_TYPE;
        } else if (StringUtils.containsIgnoreCase(filename, "Message")) {
            type = MESSAGE_TYPE;
            target = targetName = "Bundle";
            sourceName = source = parts[2] + "_" + parts[3];
        } else {
            warn("Cannot determine artifact type from filename '%s' - map-table generation will skip it.", 0, filename);
        }
    }

    private static final String CORE_VERSION_HEADER = "Core Version";

    /**
     * Loads the CSV rows for this file and binds them to beans.
     *
     * Sheets that have migrated to the new (E2) layout carry two extra columns - Core
     * Version and Incubator Version - inserted immediately after Cardinality - Max
     * (Message/Segment/Data Type, column index 6) or Code System (Concept Map, column
     * index 3), shifting every later column by +2. Detected per file by checking whether
     * row 2 (the field-name header row) literally reads "Core Version" at that index.
     *
     * Rather than maintaining two sets of {@code @CsvBindByPosition} indices, a migrated
     * file's rows are normalized back to the pre-migration shape (the two tag columns are
     * spliced out and their values captured) before being handed to the unchanged,
     * existing positional binding - so a not-yet-migrated file and a migrated file both
     * parse through the exact same bean positions.
     *
     * @param f            The CSV file to load.
     * @param isConceptMap True if this is a Concept Map (vocabulary) sheet, which has the
     *                     tag columns at index 3 rather than 6.
     * @return             The parsed beans, each with its captured version-tag string (if
     *                     any) already set via {@link Convertible#setVersionTagsRaw}.
     */
    private List<T> loadBeans(File f, boolean isConceptMap) throws IOException {
        int tagColIdx = isConceptMap ? 3 : 6;
        List<String[]> rows = new ArrayList<>();
        try (FileReader fr = new FileReader(f);
            CSVReader r = new CSVReader(fr)) {
            String[] line;
            while ((line = r.readNext()) != null) {
                rows.add(line);
            }
        } catch (CsvValidationException e) {
            throw new IOException(e);
        }

        boolean newLayout = rows.size() > 1
            && rows.get(1).length > tagColIdx
            && CORE_VERSION_HEADER.equals(StringUtils.trim(rows.get(1)[tagColIdx]));

        List<String> versionTagsRaw = new ArrayList<>(rows.size());
        for (int i = 0; i < rows.size(); i++) {
            String[] row = rows.get(i);
            if (!newLayout) {
                versionTagsRaw.add(null);
                continue;
            }
            String core = tagColIdx < row.length ? row[tagColIdx] : "";
            String incubator = tagColIdx + 1 < row.length ? row[tagColIdx + 1] : "";
            versionTagsRaw.add(StringUtils.isAllBlank(core, incubator) ? null : core + "," + incubator);
            if (tagColIdx < row.length) {
                int removeCount = Math.min(2, row.length - tagColIdx);
                String[] spliced = new String[row.length - removeCount];
                System.arraycopy(row, 0, spliced, 0, tagColIdx);
                System.arraycopy(row, tagColIdx + removeCount, spliced, tagColIdx, row.length - tagColIdx - removeCount);
                rows.set(i, spliced);
            }
        }

        StringWriter sw = new StringWriter();
        try (CSVWriter cw = new CSVWriter(sw)) {
            for (String[] row : rows) {
                cw.writeNext(row);
            }
        }

        List<T> result;
        try (StringReader sr = new StringReader(sw.toString())) {
            result = new CsvToBeanBuilder<T>(sr).withType(classType).build().parse();
        }

        for (int i = 0; i < result.size() && i < versionTagsRaw.size(); i++) {
            result.get(i).setVersionTagsRaw(versionTagsRaw.get(i));
        }

        return result;
    }

    public void setTableNames() {
        T first = getFirstMappedBean();
        
        if (target == null) {
            target = Convert.UNKNOWN;
        }
        
        if (targetName == null) {
            targetName = Convert.UNKNOWN;
        }
        
        if (first == null) {
            source = makeId(sourceName);
            target = Convert.UNKNOWN;
            targetName = Convert.UNKNOWN;
            return;
        } else if (first instanceof ConceptMapInput) {
            ConceptMapInput bean = (ConceptMapInput)first;
            source = bean.v2CodeSystem;
            target = bean.fhirCodeSystem;
            if (StringUtils.isBlank(target)) {
                target = Convert.UNKNOWN;
            }
        }

        String v2TermPrefix = "http://terminology.hl7.org/CodeSystem/v2-";
        if (source.startsWith(v2TermPrefix)) {
            sourceName = "HL7" + source.substring(v2TermPrefix.length());
        } else {
            sourceName = source;
        }
        targetName = toFhirName(target);
    }

    private String toFhirName(String target) {
        if (target.contains("/")) {
            target = StringUtils.substringAfterLast(target, "/");
        }
        return WordUtils.capitalize(target.replace("-", " ").replace(HTML_SUFFIX, ""));
    }

    protected final T getFirstMappedBean() {
        int count = 0;
        for (T bean : beans) {
            // skip the first two lines
            if (count++ < 2) {
                continue;
            }
            Row row = bean.convert();
            // If there is no conversion, go to the next line
            if (row == null) {
                continue;
            }
            return bean;
        }
        return null;
    }

    public String getSourceFileName() {
        return theSource.getPath();
    }

    public String getFishFileName() {
        String targetnm = null;
        if (targetName != null) {
            if (targetName.equals("Urn:iso:std:iso:3166")) {
                targetnm = "ISO 3166-1";
            } else {
                targetnm = targetName.replace(HTML_SUFFIX, "");
            }
        }
        return String.format("%s %s%s to %s.fsh", type, sourceName, StringUtils.defaultString(qualifier), targetnm);
    }

    public String getId() {
        return makeId(getFishFileName());
    }

    private static String makeName(String fishFileName) {
        return WordUtils.capitalize(fishFileName.replace(".fsh","").replace(" to ", " To ").replace("[", " ").replace("]", " ").replace(".", " ")).replace(" ","").replace("-","");
    }

    public String getMdFileName(String prefix, String suffix) {
        return prefix + CONCEPT_MAP_FILENAME + getId() + suffix + ".md";
    }

    public String getHtmlFileName() {
        return CONCEPT_MAP_FILENAME + getId() + HTML_SUFFIX;
    }

    @Override
    public void store(File loc) throws IOException {
        File f;
        File intro;
        File notes;
        String output = getFishFileName();
        if (loc.isDirectory()) {
            f = new File(loc, output);
        } else {
            f = loc;
        }
        intro = new File(getMdFileName("input/includes/", "-intro"));
        if (!intro.getParentFile().exists()) {
            intro.getParentFile().mkdirs();
        }
        notes = new File(getMdFileName("input/includes/", "-notes"));
        if (!notes.getParentFile().exists()) {
            notes.getParentFile().mkdirs();
        }

        // Before writing the header, first separate the rows into groups by (target system,
        // release). Structural (Datatype/Segment/Message) targets always split by release;
        // Table-type targets only split when their code system is FHIR-defined (an external
        // terminology has no per-release version to distinguish) - see splitsByRelease().
        // A row tagged for more than one release contributes to each of that release's
        // groups, not just one, when splitting applies.
        int count = 0;
        ArrayList<Row> validRows = new ArrayList<>();
        for (T bean : beans) {
            // skip the first two lines
            if (count++ < 2) {
                continue;
            }
            // Convert the line
            Row row = bean.convert();

            // If there is no conversion, go to the next line
            if (row == null) {
                continue;
            }

            if (StringUtils.isBlank(row.sourceCode)) {
                // Don't worry about lines with sort order of "0".
                if (bean instanceof DatatypeInput && !"0".equals(((DatatypeInput)bean).getSort())) {
                    warn("Missing source for mapping", count);
                }
                continue;
            }
            validRows.add(row);
        }

        // "Unmatched" (row.fhirCodeSystem blank - no target at all) is a statement relative
        // to a specific target system/release, not a standalone, version-less fact: whether
        // a V2 code is unmatched can itself differ between R4 and R6, if the target value
        // set's membership differs. When an artifact has exactly one real (non-blank) target
        // slot, route unmatched rows into that same slot's release-groups (using each row's
        // own release tag, exactly like matched rows) rather than a separate, untagged
        // bucket - so "unmatched" is recorded against a real, versioned group, never a
        // phantom unidentified one. When an artifact has zero or more than one real target
        // slot, this substitution is deliberately skipped (ambiguous which slot an unmatched
        // row belongs to, or nothing to identify at all) and unmatched rows keep today's
        // separate, unsplit bucket.
        java.util.LinkedHashSet<String> realTargets = new java.util.LinkedHashSet<>();
        for (Row row : validRows) {
            if (StringUtils.isNotBlank(row.fhirCodeSystem)) {
                realTargets.add(row.fhirCodeSystem);
            }
        }
        String soleRealTarget = realTargets.size() == 1 ? realTargets.iterator().next() : null;

        LinkedHashMap<String, LinkedHashMap<String, ArrayList<Row>>> groupsBySystem = new LinkedHashMap<>();
        for (Row row : validRows) {
            String effectiveTarget = StringUtils.isBlank(row.fhirCodeSystem) && soleRealTarget != null
                ? soleRealTarget : StringUtils.defaultString(row.fhirCodeSystem);
            LinkedHashMap<String, ArrayList<Row>> byRelease =
                groupsBySystem.computeIfAbsent(effectiveTarget, k -> new LinkedHashMap<>());
            if (splitsByRelease(effectiveTarget)) {
                for (String release : releasesForGrouping(row.versionTags)) {
                    byRelease.computeIfAbsent(release, k -> new ArrayList<>()).add(row);
                }
            } else {
                byRelease.computeIfAbsent("", k -> new ArrayList<>()).add(row);
            }
        }

        // Flatten into an ordered list of (release, rows) per target-system slot, preserving
        // today's first-encountered code-system ordering at the outer level, and ordering
        // each slot's releases deterministically (unsplit/"" or F-R4 first, then F-R6, then
        // any other tag alphabetically) rather than relying on row-encounter order, which
        // could otherwise put a later-encountered release ahead of an earlier one.
        ArrayList<ArrayList<Row>> rowGroups = new ArrayList<>();
        ArrayList<String> groupReleases = new ArrayList<>();
        for (LinkedHashMap<String, ArrayList<Row>> byRelease : groupsBySystem.values()) {
            List<String> releaseOrder = new ArrayList<>(byRelease.keySet());
            releaseOrder.sort(ConverterImpl::compareReleaseOrder);
            for (String release : releaseOrder) {
                rowGroups.add(byRelease.get(release));
                groupReleases.add(release);
            }
        }

        String targetHeader = target;
        if (rowGroups.size() > 1) {
            // in the case of multiple code systems in the map (multiple groups), set the value set uri in targetHeader to the
            // empty string value before calling writeHeader, so that no value for 'targetUri' will be included in the ConceptMap
            targetHeader = "";
        }
        
        try (PrintWriter pw = new PrintWriter(new FileWriter(f));
            PrintWriter introWriter = new PrintWriter(new FileWriter(intro));
            PrintWriter notesWriter = new PrintWriter(new FileWriter(notes));
        ) {
            writeHeader(loc.getName(), pw, filename, type, sourceName, targetName, getFHIRDescription(), source, targetHeader, qualifier);
            if (sourceUrl != null) {
                pw.printf("* extension[0].url = \"%s/StructureDefinition/RelatedArtifact\"%n", IG_URL);
                pw.printf("* extension[0].extension[0].url = \"type\"%n");
                pw.printf("* extension[0].extension[0].valueCode = #derived-from%n");
                String name = StringUtils.substringBeforeLast(f.getName(), " - ").replace("_",":");
                pw.printf("* extension[0].extension[1].url = \"label\"%n");
                pw.printf("* extension[0].extension[1].valueString = \"%s\"%n", name);
                pw.printf("* extension[0].extension[2].url = \"url\"%n");
                pw.printf("* extension[0].extension[2].valueUri = \"%s\"%n", sourceUrl);
            }

            // now generate the FSH output for the rows, arranged by group
            int mappedGroups = 0;
            int mappedRows;
            String targetSystem;
            for (ArrayList<Row> group : rowGroups) {
                String groupRelease = groupReleases.get(mappedGroups);
                if (type == TABLE_TYPE) {
                    // output the group.source code system uri value
                    if (source != null && toValueSetUri(type, source) != null) {
                        if (source.equals("HL70399")) {
                            // handle the special case of the value set for V2 Table 0399 (country codes)
                            pw.printf("* group[%d].source = \"%s\"%n", mappedGroups, "urn:iso:std:iso:3166");
                        } else if (source.equals("HL70136")) {
                            // handle the special case of the value set for V2 Table 0136 (yes-no-Indicator)
                            // the Table 0136 value set codes are now drawn from the Table 0532 (expandedYes-NoIndicator)
                            pw.printf("* group[%d].source = \"%s\"%n", mappedGroups, "http://terminology.hl7.org/CodeSystem/v2-0532");
                        } else if (source.equals("HL70078")) {
                            // handle the special case of the value set for V2 Table 0078 (hl7VS-interpretationCode)
                            // the Table 0078 value set codes are now drawn from the V3 ObservationInterpretation code system
                            pw.printf("* group[%d].source = \"%s\"%n", mappedGroups, "http://terminology.hl7.org/CodeSystem/v3-ObservationInterpretation");
                        } else {
                            pw.printf("* group[%d].source = \"%s\"%n", mappedGroups, toValueSetUri(type, source).replace("ValueSet", "CodeSystem"));
                        }
                    }
                    // output the group.target code system uri value - unchanged real
                    // terminology meaning; targetVersion (below) is the only new part.
                    // A group may now mix matched rows with formerly-unmatched rows merged
                    // in (see "exactly one real target slot" above), so don't assume
                    // element[0] has the real fhirCodeSystem - find the first row that does.
                    targetSystem = null;
                    for (Row r : group) {
                        if (StringUtils.isNotBlank(r.fhirCodeSystem)) {
                            targetSystem = r.fhirCodeSystem;
                            break;
                        }
                    }
                    if (targetSystem != null) {
                        pw.printf("* group[%d].target = \"%s\"%n", mappedGroups, targetSystem);
                    }
                } else if (!StringUtils.isEmpty(targetName)) {
                    // Structural (Datatype/Segment/Message) target: group.target is a
                    // StructureDefinition canonical for the artifact's own declared FHIR
                    // type, the same across every release's group for this artifact -
                    // per design.md, a release-driven change in structural *path* never
                    // changes what the artifact's target type *is*.
                    pw.printf("* group[%d].target = \"http://hl7.org/fhir/StructureDefinition/%s\"%n", mappedGroups, targetName);
                }
                if (!StringUtils.isEmpty(groupRelease)) {
                    pw.printf("* group[%d].targetVersion = \"%s\"%n", mappedGroups, targetVersionFor(groupRelease));
                }
                mappedRows = 0;
                for (Row row : group) {
                    pw.printf("* group[%d].element[%d].code = #%s%n", mappedGroups, mappedRows, row.sourceCode.trim());
                    addConstraints(pw, "* group[%d].element[%d]", mappedGroups, mappedRows, row.sourceType, row.sourceMin, row.sourceMax, null, null);

                    if (!StringUtils.isEmpty(row.sourceDisplay)) {
                        pw.printf("* group[%d].element[%d].display = \"%s\"%n", mappedGroups, mappedRows, escapeFshString(row.sourceDisplay));
                    }

                    pw.printf("* group[%d].element[%d].target.equivalence = #%s%n", mappedGroups, mappedRows,
                        StringUtils.isEmpty(row.targetCode) ? "unmatched" : "equivalent");

                    if (!StringUtils.isBlank(row.targetCode)) {
                        String targetCode = row.targetCode.contains("=")
                            ? escapeFshString(StringUtils.substringBefore(row.targetCode, "="))
                            : row.targetCode;
                        String targetDisplay = row.targetCode.contains("=")
                            ? "= " + StringUtils.substringAfter(row.targetCode, "=")
                            : row.targetDisplay;

                        String comments = StringUtils.defaultString(row.comments);
                        if (targetCode.contains(",") || (targetCode.contains(" ") && (!targetCode.startsWith("\"") || !targetCode.endsWith("\""))) ) {
                            String[] parts = targetCode.split("[, ]");
                            comments = targetCode.substring(parts[0].length()) + ".  " + comments;
                            targetCode = parts[0];
                        }

                        pw.printf("* group[%d].element[%d].target.code = #%s%n", mappedGroups, mappedRows, targetCode.trim());

                        addConstraints(pw, "* group[%d].element[%d].target", mappedGroups, mappedRows, row.targetType, row.targetMin, row.targetMax, row.targetValue, row.vocab);

                        if (!StringUtils.isEmpty(escapeFshString(targetDisplay))) {
                            pw.printf("* group[%d].element[%d].target.display = \"%s\"%n", mappedGroups, mappedRows,
                                escapeFshString(targetDisplay));
                        }
                        if (!StringUtils.isEmpty(escapeFshString(comments))) {
                            pw.printf("* group[%d].element[%d].target.comment = \"%s\"%n", mappedGroups, mappedRows,
                                escapeFshString(comments));
                        }
                        
                        // Add ANTLR, FHIRPath and Narrative Conditions
                        Integer index = 0;
                        if (!StringUtils.isEmpty(row.conditionANTLR)) {
                            pw.printf("* group[%d].element[%d].target.dependsOn[0].property = \"%s\"%n", mappedGroups, mappedRows, ANTLR_PROPERTY);
                            pw.printf("* group[%d].element[%d].target.dependsOn[0].value = \"%s\"%n", mappedGroups, mappedRows, escapeFshString(row.conditionANTLR));
                            index = index + 1;
                        }
                        if (!StringUtils.isEmpty(row.conditionFHIRPath)) {
                            pw.printf("* group[%d].element[%d].target.dependsOn[%s].property = \"%s\"%n", mappedGroups, mappedRows, index, FHIRPATH_PROPERTY);
                            pw.printf("* group[%d].element[%d].target.dependsOn[%s].value = \"%s\"%n", mappedGroups, mappedRows, index, escapeFshString(row.conditionFHIRPath));
                            index = index + 1;
                        }
                        if (!StringUtils.isEmpty(row.conditionNarrative)) {
                            pw.printf("* group[%d].element[%d].target.dependsOn[%s].property = \"%s\"%n", mappedGroups, mappedRows, index, NARRATIVE_PROPERTY);
                            pw.printf("* group[%d].element[%d].target.dependsOn[%s].value = \"%s\"%n", mappedGroups, mappedRows, index, escapeFshString(row.conditionNarrative));
                        }
                    }
                    mappedRows++;
                }
                mappedGroups++;
            }

            if (introWriter != null) {
                introWriter.printf(
                    "%nThis ConceptMap represents the mapping from the HL7 V2 %s to the FHIR %s. "
                        + "See also the <a href='https://github.com/HL7/v2-to-fhir/blob/master/input/fsh/%s'>FHIR Shorthand</a> or "
                        + "the <a href='https://github.com/HL7/v2-to-fhir/blob/master/mappings/%s'>CSV Source</a>.%n",
                        getV2Description(),
                        getFHIRDescription(),
                        output.replace("[", "%5B").replace("]", "%5D"), StringUtils.substringAfterLast(theSource.getPath().replace("\\","/"), "mappings/").replace("[", "%5B").replace("]", "%5D"));

                writeIntro(beans, introWriter);
            }
        } catch (IOException ioex) {
            ioex.printStackTrace();
        }
    }

    private static void writeHeader(String fn, PrintWriter pw,
        String sourceFilename, String type, String sourceName, String targetName, String fhirType,
        String source, String target, String qualifier) {
        String filename = fn;
        String titleStr;
        String targetNm;
        if (targetName.equals("Urn:iso:std:iso:3166")) {
            targetNm = "ISO 3166-1";
        } else {
            targetNm = targetName;
        }
        if (!StringUtils.isEmpty(qualifier)) {
            titleStr = type + " " + sourceName + " " + qualifier + " to " + targetNm + " Map";
        } else {
            titleStr = type + " " + sourceName + " to " + targetNm + " Map";
        }
        if (source == null) {
            titleStr = titleStr + " - Unsupported";
            filename = "Unsupported " + filename;
        }
        pw.printf("// %s%n", sourceFilename);
        pw.printf("Instance: %s%n", makeName(filename));
        pw.println("InstanceOf: ConceptMap");
        pw.println("Title: \"" + titleStr + "\"");
        pw.println("Usage: #definition");
        pw.println("* title = \"" + titleStr + "\"");
        pw.printf("* description = \"This ConceptMap represents a mapping from the HL7 V2 %s %s to the FHIR %s.%s\"%n",
            type, sourceName, fhirType, source == null ? " It is not yet supported." : "");
        pw.printf("* id = \"%s\"%n", makeId(filename));
        pw.printf("* url = \"%s/ConceptMap/%s\"%n", IG_URL, makeId(filename));
        pw.printf("* name = \"%s\"%n", makeName(filename));
        String vs;
        if (Strings.CS.equals(source, "HL70399")) {
            // handle the special case of the value set for V2 Table 0399 (country codes)
            vs = toValueSetUri(type, "HL7notAllCodes-0399");
        } else if (Strings.CS.equals(source, "HL70078")) {
            // handle the special case of the value set for V2 Table 0078 (hl7VS-interpretationCode)
            // the V2 value set and code system have been deprecating, and the codes are not being supported on tx.fhir.org
            // so using the V3 value set instead
            vs = "http://terminology.hl7.org/ValueSet/v3-ObservationInterpretation";
        } else {
            vs = toValueSetUri(type, source);
        }
        if (vs != null) {
            pw.printf("* sourceUri = \"%s\"%n", vs);
        } else {
        	System.err.printf("Source: %s %s %s%n", sourceName, type, source);
        }
        if (Strings.CS.equals(target, "urn:iso:std:iso:3166")){
            // handle the special case of the value set for ISO 3166 Part 1 3-letter country Codes
            vs = "http://hl7.org/fhir/ValueSet/iso3166-1-3";
        } else if (Strings.CS.equals(target, "http://terminology.hl7.org/CodeSystem/practitioner-role")) {
            // handle the special case of the FHIR value set for practitioner-role (this code system has a THO url)
            vs = "http://hl7.org/fhir/ValueSet/practitioner-role";
        } else {
            vs = toValueSetUri(type, target);
        }
        if (vs != null) {
            if (!vs.equals("")) {
                // only specify the target value set if there is a single code system group in the map
                // if there are multiple code systems present in the map, the vs variable will be set to the empty string
                pw.printf("* targetUri = \"%s\"%n", vs);
            }
        } else {
        	System.err.printf("Target: %s %s%n", targetName, target);
        }
        pw.println("* insert PublicationData");
    }

    /**
     * Convert code system URIs and other special things to
     * appropriate value set URIs.
     * 
     * @param uri	The input URI
     * @return	The correct valueset URI for the code system or other thing (e.g., message, segment, data type, et cetera).
     */
	private static String toValueSetUri(String type, String uri) {
		if (uri == null) {
			return null;
		}
		if (uri.equals("")) {
			// pass the empty string value through (for checking in writeHeader)
            return uri;
		}
		if (uri.contains("/R4/")) {
			uri = uri.replace("/R4/", "/");
		}
		if (StringUtils.startsWithIgnoreCase(uri, "HL7")) {
			return "http://terminology.hl7.org/ValueSet/v2-" + uri.substring(3);
		}
		if (StringUtils.startsWithIgnoreCase(uri, "http://hl7.org/fhir/") && 
			!StringUtils.startsWithIgnoreCase(uri, "http://hl7.org/fhir/ValueSet/")) {
			return "http://hl7.org/fhir/ValueSet/" + StringUtils.substringAfter(uri, "/fhir/");
		}
		if (StringUtils.startsWithIgnoreCase(uri, "http://terminology.hl7.org/CodeSystem/")) {
			return "http://terminology.hl7.org/ValueSet/" + StringUtils.substringAfter(uri, "/CodeSystem/");
		}
		if (StringUtils.startsWithIgnoreCase(uri, "http://hl7.org/fhir/ValueSet/")
            || StringUtils.startsWithIgnoreCase(uri, "urn:")) {
			return uri;
		}
		
		return null;
	}
	
	private void addConstraints(PrintWriter pw, String string, int group, int row, String dataType, String min, String max, String value, String vocab) {
        if (!StringUtils.isAllBlank(dataType, min, max, value, vocab)) {
            pw.printf(string + ".extension[0].url = \"%s/StructureDefinition/TypeInfo\"%n", group, row, IG_URL);

            int parts = 0;
            if (!StringUtils.isBlank(dataType)) {
                pw.printf(string + ".extension[0].extension[%d].url = \"%s\"%n", group, row, parts, "type");
                pw.printf(string + ".extension[0].extension[%d].valueCode = #\"%s\"%n", group, row, parts++, dataType);
            }
            if (!StringUtils.isBlank(min)) {
                pw.printf(string + ".extension[0].extension[%d].url = \"%s\"%n", group, row, parts, "cardinalityMin");
                pw.printf(string + ".extension[0].extension[%d].valueInteger = %s%n", group, row, parts++, min);
            }
            if (!StringUtils.isBlank(max)) {
                pw.printf(string + ".extension[0].extension[%d].url = \"%s\"%n", group, row, parts, "cardinalityMax");
                pw.printf(string + ".extension[0].extension[%d].valueInteger = %s%n", group, row, parts++, max);
            }
            if (!StringUtils.isBlank(value)) {
                pw.printf(string + ".extension[0].extension[%d].url = \"%s\"%n", group, row, parts, "assignment");
                pw.printf(string + ".extension[0].extension[%d].valueString = \"%s\"%n", group, row, parts++, escapeFshString(value));
            }
            if (!StringUtils.isBlank(vocab)) {
            	String link = ConceptMapConverter.getLinkFromName(vocab);
                if (link != null) {
                	vocab = link.replace(HTML_SUFFIX, "").replace(CONCEPT_MAP_FILENAME, "ConceptMap/");
                }
                pw.printf(string + ".extension[0].extension[%d].url = \"%s\"%n", group, row, parts, "mappedVia");
                pw.printf(string + ".extension[0].extension[%d].valueUrl = \"%s\"%n", group, row, parts++, vocab);
            }
        }
    }

    private String getFHIRDescription() {
        String target = getTargetName().replace(",html", "");
        if (target.equals("Urn:iso:std:iso:3166")) {
            target = "ISO 3166-1";
        }
        switch (type) {
        case TABLE_TYPE:
            return String.format("%s Value Set", target);
        case MESSAGE_TYPE:
            return "Message Bundle";
        case SEGMENT_TYPE:
        case DATATYPE_TYPE:
            return String.format("%s %s", target, isResource(target, 0, null) != null ? "Resource" : DATA_TYPE);
        }
        return null;
    }

    private String getV2Description() {
        switch (type) {
        case TABLE_TYPE:
            return String.format("Table %s", getSourceName());
        case MESSAGE_TYPE:
            return String.format("%s Message", getSourceName());
        case SEGMENT_TYPE:
            return String.format("%s Segment", getSourceName());
        case DATATYPE_TYPE:
            return String.format("%s Data Type", getSourceName());
        }
        return null;
    }

    protected String escapeFshString(String comments) {
        if (comments == null) {
            return comments;
        }
        String value = comments.replace("\r", "");
        // If there is a newline, use Sushi """ syntax
        if (value.contains("\n")) {
            value = "\"\"\n" + value.trim() + "\\\n\"\"";
        } else {
            // Only do quote escaping if not in a multiline string.
            value = value.replace("\"", "\\\"");
        }
        return value.trim();
    }

    private static final Pattern LINK_PATTERN = Pattern.compile("http:|https:|ftp:|mailto:");
	private static String staticQualifier;

    protected String escapeHtmlString(String html) {
        if (html == null) {
            return "";
        }
        Matcher m = LINK_PATTERN.matcher(html);
        if (!m.find()) {
            return simpleEscapeHtmlString(html);
        }
        // OK, so we have some links in text that should be made into real links.
        StringBuilder links = new StringBuilder();
        int start = 0;
        while (start < html.length()) {
            int end = m.start();
            String chunk;
            if (end != 0) {
                chunk = html.substring(start, end);
                links.append(simpleEscapeHtmlString(chunk));
            }
            start = end;
            for (end = start; end < html.length(); end++) {
                int c = html.charAt(end);
                if (!Character.isLetterOrDigit(c) && "-+&@#/%?=~_|$!:,.;".indexOf(c) < 0)
                    break;
            }
            // End is either after the last character, or the character that doesn't match a URL character
            // NOTE: While ( and ) are legal in URLs, we are assuming they won't appear in text.

            chunk = html.substring(start, end);
            String addr = chunk;    // Assume address is same as chunk

            // Fix addr for missing protocol
            if (!addr.matches("^(http:|https:|ftp:|mailto:).*$")) {
                addr = addSchema(addr);
            }
            links.append("<a href='" + escapeHtmlAttr(addr) + "'>")
                .append(simpleEscapeHtmlString(chunk))
                .append("</a>");
            start = end;
            if (!m.find()) {
                chunk = html.substring(start);
                links.append(simpleEscapeHtmlString(chunk));
                break;
            }
        }
        return links.toString();
    }

	private String addSchema(String addr) {
		if (addr.contains("@")) {
		    addr = "mailto:" + addr;
		} else if (addr.startsWith("www")) {
		    addr = "http://" + addr;
		} else if (addr.startsWith("ftp")) {
		    addr = "ftp://" + addr;
		} else {
		    addr = "http://" + addr;
		}
		return addr;
	}

    protected String escapeHtmlAttr(String attr) {
        return simpleEscapeHtmlString(attr).replace("'", "&apos;").replace("\"", "&quot;");
    }

    protected String simpleEscapeHtmlString(String html) {
        return html.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    protected abstract void writeIntro(List<T> bean, PrintWriter introWriter);

    private static String makeId(String name) {
        name = name.contains("/") ? StringUtils.substringAfterLast(name, "/") : name;
        if (name.endsWith(".fsh")) {
            name = name.substring(0, name.length()-4);
        }
        return StringUtils.truncate(StringUtils.replaceChars(name.toLowerCase(), "! _[].", "------").replaceAll("--+", "-"),
            64);
    }

    @Override
    public String getSourceName() {
        return sourceName;
    }

    @Override
    public String getTargetName() {
        return targetName;
    }
    
    @Override
    public String getTarget() {
    	return target;
    }

    @Override
    public void store() throws IOException {
        store(new File("."));
    }

    @Override
    public String getQualifier() {
        return qualifier;
    }

    /** Returns the FHIR spec base URL for a single release tag (e.g. "F-R4", "F-R6"). */
    private static String fhirBase(String release) {
        return "F-R6".equals(release) ? resolveFhirBaseR6() : FHIR_BASE;
    }

    /**
     * R6's documentation base, resolved once per run and cached: the
     * {@value #FHIR_BASE_R6_PROPERTY} system property if set (no network access, always
     * wins); otherwise the stable {@code /R6/} path if it actually resolves right now
     * (a lightweight HEAD probe, so this starts working automatically the day R6
     * publishes, with no code change); otherwise the versioned snapshot build, which is
     * always available regardless of network reachability. A probe failure (offline,
     * timeout, anything) falls back to the snapshot silently - this must never fail or
     * block a build that doesn't otherwise need network access.
     */
    private static synchronized String resolveFhirBaseR6() {
        if (fhirBaseR6Cache != null) {
            return fhirBaseR6Cache;
        }
        String configured = System.getProperty(FHIR_BASE_R6_PROPERTY);
        if (StringUtils.isNotBlank(configured)) {
            fhirBaseR6Cache = configured;
            return fhirBaseR6Cache;
        }
        fhirBaseR6Cache = urlExists(FHIR_BASE_R6_STABLE) ? FHIR_BASE_R6_STABLE : FHIR_BASE_R6_SNAPSHOT;
        return fhirBaseR6Cache;
    }

    private static boolean urlExists(String url) {
        try {
            java.net.HttpURLConnection conn = (java.net.HttpURLConnection) new java.net.URL(url).openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);
            // Any non-200 response (404, redirect that doesn't land on 200, 5xx, etc.) or
            // any exception (offline, timeout, DNS failure, anything) falls back to the
            // snapshot default below - this probe must never fail or block a build that
            // doesn't otherwise need network access.
            return conn.getResponseCode() == java.net.HttpURLConnection.HTTP_OK;
        } catch (Exception e) {
            return false;
        }
    }

    // R4's FHIR Data Types all live on one combined "datatypes.html" catalog page - R6
    // split several of them out onto dedicated topic pages instead, confirmed live against
    // the 6.0.0-snapshot1 build while chasing a broken-link regression this change
    // introduced (CodeableReference, the one R6-only data type actually referenced by real
    // mapping content right now, 404's on datatypes.html - it lives on references.html).
    // Only entries actually verified live are listed; other R6-only additions in
    // chapterdata.csv (integer64, CanonicalResource, MetadataResource) were NOT found on
    // datatypes.html either but their real page wasn't tracked down since nothing currently
    // targets them - if a future row does, verify and add an entry here first.
    private static final Map<String, String> R6_DATATYPE_PAGE_OVERRIDES = new HashMap<>();
    static {
        R6_DATATYPE_PAGE_OVERRIDES.put("CodeableReference", "references.html");
        R6_DATATYPE_PAGE_OVERRIDES.put("MonetaryComponent", "metadatatypes.html");
        R6_DATATYPE_PAGE_OVERRIDES.put("ExtendedContactDetail", "metadatatypes.html");
        R6_DATATYPE_PAGE_OVERRIDES.put("VirtualServiceDetail", "metadatatypes.html");
        R6_DATATYPE_PAGE_OVERRIDES.put("Availability", "metadatatypes.html");
        R6_DATATYPE_PAGE_OVERRIDES.put("DosageCondition", "dosage.html");
        R6_DATATYPE_PAGE_OVERRIDES.put("DosageDetails", "dosage.html");
        R6_DATATYPE_PAGE_OVERRIDES.put("DosageSafety", "dosage.html");
    }

    /** The FHIR Data Type catalog page for {@code name} under {@code release} - "datatypes.html" unless overridden above. */
    private static String dataTypePage(String release, String name) {
        if ("F-R6".equals(release)) {
            String override = R6_DATATYPE_PAGE_OVERRIDES.get(name);
            if (override != null) {
                return override;
            }
        }
        return "datatypes.html";
    }

    /**
     * Picks the release to try first for a row's link resolution: "F-R4" if present (or if
     * the row has no version tags at all - the legacy/pre-migration case, which must resolve
     * exactly as it always has), otherwise whichever other tag is present.
     */
    private static String resolveRelease(Set<String> versionTags) {
        if (versionTags == null || versionTags.isEmpty() || versionTags.contains("F-R4")) {
            return "F-R4";
        }
        return versionTags.iterator().next();
    }

    /**
     * The full set of releases a row contributes to when its target is release-split (see
     * {@link #splitsByRelease}) - every tag it carries, or {@code {"F-R4"}} if untagged,
     * matching {@link #resolveRelease}'s same legacy-defaults-to-R4 convention. Unlike
     * {@link #resolveRelease}, this returns every tag (a dual-tagged row contributes to
     * both releases' groups), not just one primary pick.
     */
    private static Set<String> releasesForGrouping(Set<String> versionTags) {
        return (versionTags == null || versionTags.isEmpty())
            ? java.util.Collections.singleton("F-R4") : versionTags;
    }

    /**
     * Whether a target with this artifact's {@link #type} and, for Table-type artifacts,
     * this specific target code system, should be partitioned into one {@code group} per
     * release. Structural (Datatype/Segment/Message) targets always split - their target is
     * a {@code StructureDefinition}, whose {@code targetVersion} always differs by release
     * regardless of whether any given row's content happens to differ. Table-type targets
     * split only when the target code system is FHIR-defined; external terminologies
     * (SNOMED CT, LOINC, UCUM, etc.) carry no FHIR-release versioning to distinguish.
     */
    private boolean splitsByRelease(String fhirCodeSystem) {
        return type != TABLE_TYPE || isFhirDefinedCodeSystem(fhirCodeSystem);
    }

    // FHIR core's own code system/value set canonicals are bare "http://hl7.org/fhir/{id}"
    // URIs (version-independent identifiers, e.g. ".../administrative-gender") - a
    // completely different URI shape from FHIR_BASE/resolveFhirBaseR6() above, which are
    // release-specific documentation *page* bases used for links, not canonicals.
    // Confirmed live against the real generated corpus while implementing this check - the
    // earlier draft mistakenly checked against those documentation bases and matched nothing.
    private static final String FHIR_CANONICAL_BASE = "http://hl7.org/fhir/";

    private static boolean isFhirDefinedCodeSystem(String uri) {
        if (StringUtils.isBlank(uri)) {
            return false;
        }
        // Deliberately excludes terminology.hl7.org's V2/V3 table mirrors (e.g.
        // ".../CodeSystem/v2-0001") - those are static mirrors of V2/V3 tables, not core
        // FHIR structures, and don't carry a version that tracks the FHIR release at all.
        return uri.startsWith(FHIR_CANONICAL_BASE);
    }

    /**
     * Orders releases within one target's group slot deterministically rather than relying
     * on row-encounter order: the unsplit marker ("", for targets that don't split by
     * release) sorts first, then "F-R4", then "F-R6", then any other tag (an Incubator
     * Version name) alphabetically.
     */
    private static int compareReleaseOrder(String a, String b) {
        if (a.equals(b)) {
            return 0;
        }
        if (a.isEmpty()) {
            return -1;
        }
        if (b.isEmpty()) {
            return 1;
        }
        if (a.equals("F-R4")) {
            return -1;
        }
        if (b.equals("F-R4")) {
            return 1;
        }
        if (a.equals("F-R6")) {
            return -1;
        }
        if (b.equals("F-R6")) {
            return 1;
        }
        return a.compareTo(b);
    }

    /** {@code group.targetVersion} for a release tag: "6.0.0" for F-R6, "4.0.1" for everything else. */
    private static String targetVersionFor(String release) {
        return "F-R6".equals(release) ? "6.0.0" : "4.0.1";
    }

    /**
     * The literal CSS class for an intro table row's {@code <tr>}: every version/incubator
     * tag the row carries, concatenated into one token (e.g. {@code "R4R6"}) rather than
     * emitted as separate space-delimited classes, so the version-toggle JS can test
     * membership with a single substring check instead of parsing a multi-token class list.
     * Ordered R4, then R6, then any other tag (an Incubator Version name) alphabetically, via
     * the same {@link #compareReleaseOrder} used for group ordering. Untagged rows default to
     * {@code "R4"}, matching {@link #releasesForGrouping}'s legacy-defaults-to-R4 convention.
     */
    protected static String comboClass(Set<String> versionTags) {
        List<String> tags = new ArrayList<>(releasesForGrouping(versionTags));
        tags.sort(ConverterImpl::compareReleaseOrder);
        StringBuilder sb = new StringBuilder();
        for (String tag : tags) {
            sb.append(tag.startsWith("F-") ? tag.substring(2) : tag);
        }
        return sb.toString();
    }

    /**
     * The Bootstrap-styled version/incubator toggle bar for one intro table page: one button
     * per distinct release/Incubator Version tag actually present among {@code beans} (which
     * always starts with the two header rows every {@code *Converter.writeIntro()} skips), in
     * the same R4-then-R6-then-alphabetical order as {@link #comboClass}. Runtime filtering
     * behavior lives in {@code template/content/assets/js/version-toggle.js}, which matches
     * each button's {@code data-tag} against rows' {@link #comboClass} via substring test.
     * Returns an empty string for a page with no rows at all (nothing to filter).
     */
    protected static String renderToggleButtons(List<? extends Convertible> beans) {
        Set<String> present = new java.util.LinkedHashSet<>();
        int count = 0;
        for (Convertible bean : beans) {
            if (count++ < 2) {
                continue;
            }
            present.addAll(releasesForGrouping(bean.parseVersionTags()));
        }
        if (present.isEmpty()) {
            return "";
        }
        List<String> tags = new ArrayList<>(present);
        tags.sort(ConverterImpl::compareReleaseOrder);
        StringBuilder sb = new StringBuilder();
        sb.append("<div class='v2fhir-toggle-bar d-flex justify-content-center flex-wrap'>\n");
        for (String tag : tags) {
            String label = tag.startsWith("F-") ? tag.substring(2) : tag;
            sb.append(String.format(
                "<button type='button' class='btn btn-outline-primary v2fhir-toggle-btn' data-tag='%s' onclick=\"updateStates('%s')\">%s</button>%n",
                label, label, label));
        }
        sb.append("</div>\n");
        return sb.toString();
    }

    /** "R4" / "R4, R6" / etc., for a generated table's Core-version column. */
    protected static String coreVersionDisplay(Set<String> versionTags) {
        return displayTags(versionTags, true);
    }

    /** Incubator Version tag name(s), if any, for a generated table's Incubator column. */
    protected static String incubatorVersionDisplay(Set<String> versionTags) {
        return displayTags(versionTags, false);
    }

    private static String displayTags(Set<String> versionTags, boolean core) {
        List<String> tags = new ArrayList<>();
        for (String tag : releasesForGrouping(versionTags)) {
            if (tag.startsWith("F-") == core) {
                tags.add(core ? tag.substring(2) : tag);
            }
        }
        tags.sort(ConverterImpl::compareReleaseOrder);
        return String.join(", ", tags);
    }

    /**
     * One column of a generated intro table: header text/tooltip, whether it takes the
     * group's right-hand border, and how to read its displayed text from one bean. Used for
     * both the empty-column-pruning pass and the actual cell rendering in
     * {@link #renderIntroTable}, so the two can never drift out of sync with each other.
     */
    protected static final class Col<T> {
        final String header;
        final String title;
        final boolean borderRight;
        final java.util.function.BiFunction<T, Integer, String> text;

        Col(String header, String title, boolean borderRight, Function<T, String> text) {
            this(header, title, borderRight, (bean, line) -> text.apply(bean));
        }

        Col(String header, String title, boolean borderRight, java.util.function.BiFunction<T, Integer, String> text) {
            this.header = header;
            this.title = title;
            this.borderRight = borderRight;
            this.text = text;
        }
    }

    /**
     * One visual group of columns sharing a top-row header cell (e.g. "HL7 v2"). A
     * {@code rowSpanTrailing} group (used for a single column like "Comments") gets a
     * {@code rowspan='2'} cell in the top header row instead of a {@code colspan} cell, and
     * contributes no cell to the second header row - matching this project's existing,
     * hand-written table markup.
     */
    protected static final class ColGroup<T> {
        final String label;
        final String title;
        final boolean rowSpanTrailing;
        final List<Col<T>> cols;

        ColGroup(String label, List<Col<T>> cols) {
            this(label, "", false, cols);
        }

        ColGroup(String label, String title, List<Col<T>> cols) {
            this(label, title, false, cols);
        }

        ColGroup(String label, boolean rowSpanTrailing, List<Col<T>> cols) {
            this(label, "", rowSpanTrailing, cols);
        }

        ColGroup(String label, String title, boolean rowSpanTrailing, List<Col<T>> cols) {
            this.label = label;
            this.title = title;
            this.rowSpanTrailing = rowSpanTrailing;
            this.cols = cols;
        }
    }

    /**
     * Renders one generated intro table with automatic empty-column pruning: a column is
     * omitted entirely (from both header rows and every row's cells) if every row's text for
     * it is blank - "empty columns are a distraction to the reader," per the design this
     * implements. Pruning is a single pass over the already-filtered {@code rows}, reading
     * each column's real displayed text exactly once (the same value used for rendering), so
     * link-resolving columns (e.g. {@code makeFhirLink}) never run twice and can't double up
     * on the warnings some of them emit.
     */
    protected <T> void renderIntroTable(List<T> rows, int[] lineNumbers, PrintWriter w,
            List<ColGroup<T>> groups, Function<T, String> rowClass) {
        List<Col<T>> allCols = new ArrayList<>();
        for (ColGroup<T> g : groups) {
            allCols.addAll(g.cols);
        }
        String[][] cellText = new String[rows.size()][allCols.size()];
        boolean[] keep = new boolean[allCols.size()];
        for (int r = 0; r < rows.size(); r++) {
            for (int c = 0; c < allCols.size(); c++) {
                String text = allCols.get(c).text.apply(rows.get(r), lineNumbers[r]);
                cellText[r][c] = text;
                if (StringUtils.isNotBlank(text)) {
                    keep[c] = true;
                }
            }
        }

        w.println("<table class='grid'><thead>");
        w.print("<tr>");
        int idx = 0;
        for (ColGroup<T> g : groups) {
            int span = 0;
            boolean lastKeptBorderRight = false;
            for (int c = 0; c < g.cols.size(); c++, idx++) {
                if (keep[idx]) {
                    span++;
                    lastKeptBorderRight = g.cols.get(c).borderRight;
                }
            }
            if (span == 0) {
                continue;
            }
            String title = StringUtils.isNotBlank(g.title) ? g.title : g.rowSpanTrailing ? g.cols.get(0).title : "";
            String titleAttr = StringUtils.isBlank(title) ? "" : String.format(" title='%s'", escapeHtmlAttr(title));
            if (g.rowSpanTrailing) {
                w.printf("<th rowspan='2'%s>%s</th>", titleAttr, g.label);
            } else if (lastKeptBorderRight) {
                w.printf("<th colspan='%d' style='border-right: 2px solid black;'%s>%s</th>", span, titleAttr, g.label);
            } else {
                w.printf("<th colspan='%d'%s>%s</th>", span, titleAttr, g.label);
            }
        }
        w.println("</tr>");
        w.print("<tr>");
        idx = 0;
        for (ColGroup<T> g : groups) {
            for (Col<T> c : g.cols) {
                if (keep[idx++] && !g.rowSpanTrailing) {
                    String tag = c.borderRight ? "td" : "th";
                    String style = c.borderRight ? " style='border-right: 2px'" : "";
                    w.printf("<%s%s title='%s'>%s</%s>", tag, style, escapeHtmlAttr(c.title), c.header, tag);
                }
            }
        }
        w.println("</tr></thead>");
        w.println("<tbody>");
        for (int r = 0; r < rows.size(); r++) {
            w.printf("<tr class='%s'>", rowClass.apply(rows.get(r)));
            for (int c = 0; c < allCols.size(); c++) {
                if (keep[c]) {
                    String style = allCols.get(c).borderRight ? " style='border-right: 2px'" : "";
                    w.printf("<td%s>%s</td>", style, cellText[r][c]);
                }
            }
            w.println("</tr>");
        }
        w.println("</tbody>\n</table>");
    }

    /** The release tags in {@code versionTags} other than {@code primary}, tried as fallbacks. */
    /**
     * Whether the "Identifier" and "Data Type" columns on generated Segment/Datatype intro
     * tables link out to hl7.eu/HL7v2plus/ (a proposed FHIR-alike remodeling of HL7 V2).
     * Experimental - not yet an HL7 committee-endorsed decision, so it's a single, easily
     * flippable constant rather than a per-run setting: flip to {@code false} here if
     * committee review says not to ship these links.
     */
    protected static final boolean LINK_TO_V2PLUS_GUIDE = true;

    private static final String V2PLUS_BASE = "https://hl7.eu/HL7v2plus/";
    private static Map<String, String> v2plusFieldCrosswalk;
    private static Set<String> v2plusKnownCodes;

    /**
     * Loads {@code mappings/v2plus-crosswalk.csv} once (Code,V2 Identifier,V2 Name,V2Plus
     * Field) - see {@code Convert.buildV2PlusCrosswalk()}, the one-time tool that generates
     * it from a locally extracted hl7.eu/HL7v2plus/ package.tgz, since that site publishes
     * no number/identifier-to-name crosswalk of its own. Missing file or read failure just
     * leaves both lookups empty - links silently don't render rather than failing the build.
     */
    private static synchronized void loadV2PlusCrosswalk() {
        if (v2plusFieldCrosswalk != null) {
            return;
        }
        v2plusFieldCrosswalk = new HashMap<>();
        v2plusKnownCodes = new HashSet<>();
        File f = new File("mappings/v2plus-crosswalk.csv");
        if (!f.exists()) {
            return;
        }
        try (CSVReader r = new CSVReader(new FileReader(f))) {
            String[] line;
            boolean first = true;
            while ((line = r.readNext()) != null) {
                if (first) {
                    first = false;
                    continue;
                }
                if (line.length < 4) {
                    continue;
                }
                v2plusKnownCodes.add(line[0]);
                v2plusFieldCrosswalk.put(line[1], line[3]);
            }
        } catch (IOException | CsvValidationException e) {
            System.err.printf("Unable to read mappings/v2plus-crosswalk.csv: %s%n", e.getMessage());
        }
    }

    /** "PID" from "PID-3" or "CWE" from "CWE.1" - the segment/data type code a V2 identifier belongs to. */
    private static String v2PlusCode(String v2Identifier) {
        Matcher m = Pattern.compile("^[A-Za-z0-9]+").matcher(v2Identifier.trim());
        return m.find() ? m.group() : null;
    }

    /**
     * Links a Segment/Datatype table's "Identifier" cell (e.g. "PID-3", "CWE.1", or a bare
     * segment/data type code like "OBR" for the row representing the whole segment) to
     * hl7.eu/HL7v2plus/, if {@link #LINK_TO_V2PLUS_GUIDE} is on - plain, unlinked
     * {@code displayText} otherwise (no exact match is ever guessed at).
     *
     * <p>Field-level anchors use the {@code diff_} prefix (e.g.
     * {@code #diff_PID.patientIdentifierList}), confirmed against the real rendered page
     * (not just its raw JSON): a definitions page's "Differential"/"Key Elements"/
     * "Snapshot" content are three jQuery UI tabs sharing one page, each with its own
     * identically-suffixed anchor ({@code diff_}/{@code key_}/no prefix) - only the
     * default-active tab ("Differential") is actually visible on page load, so jumping to
     * the unprefixed (Snapshot-tab) anchor lands on `display:none` content and doesn't
     * scroll anywhere. Found by a real-browser check after the un-prefixed anchor shipped
     * broken.
     */
    protected static String makeV2PlusIdentifierLink(String v2Identifier, String displayText) {
        if (!LINK_TO_V2PLUS_GUIDE || StringUtils.isBlank(v2Identifier)) {
            return displayText;
        }
        loadV2PlusCrosswalk();
        String trimmed = v2Identifier.trim();
        String code = v2PlusCode(v2Identifier);
        if (code == null) {
            return displayText;
        }
        if (trimmed.equals(code)) {
            // A bare segment/data type code (no "-N"/".N" suffix) - the row representing
            // the whole segment/type itself, not one specific field. Link to its overview
            // page, matching makeV2PlusDatatypeLink()'s target for the same code.
            return v2plusKnownCodes.contains(code)
                ? String.format("<a href='%sStructureDefinition-%s.html'>%s</a>", V2PLUS_BASE, code, displayText)
                : displayText;
        }
        String field = v2plusFieldCrosswalk.get(trimmed);
        if (field == null) {
            return displayText;
        }
        return String.format("<a href='%sStructureDefinition-%s-definitions.html#diff_%s.%s'>%s</a>",
            V2PLUS_BASE, code, code, field, displayText);
    }

    /**
     * Links a Segment/Datatype table's "Data Type" cell (the V2-side data type code, e.g.
     * "CWE") to that data type's page on hl7.eu/HL7v2plus/, if {@link #LINK_TO_V2PLUS_GUIDE}
     * is on and the code is confirmed present there - plain, unlinked {@code displayText}
     * otherwise.
     */
    protected static String makeV2PlusDatatypeLink(String v2Datatype, String displayText) {
        if (!LINK_TO_V2PLUS_GUIDE || StringUtils.isBlank(v2Datatype)) {
            return displayText;
        }
        loadV2PlusCrosswalk();
        if (!v2plusKnownCodes.contains(v2Datatype.trim())) {
            return displayText;
        }
        return String.format("<a href='%sStructureDefinition-%s.html'>%s</a>", V2PLUS_BASE, v2Datatype.trim(), displayText);
    }

    private static Iterable<String> otherReleases(Set<String> versionTags, String primary) {
        if (versionTags == null) {
            return java.util.Collections.emptyList();
        }
        java.util.List<String> others = new java.util.ArrayList<>(versionTags);
        others.remove(primary);
        return others;
    }

    protected String makeFhirLink(String fhirCode, int count, Set<String> versionTags) {

        if (StringUtils.isEmpty(fhirCode) || "N/A".equals(fhirCode.trim().toUpperCase())) {
            return fhirCode;
        }

        String primary = resolveRelease(versionTags);
        String FHIR_BASE = fhirBase(primary);
        String fhirLinks[] = null;

        // Remove everything after the equals
        String myFhirCode = StringUtils.substringBefore(fhirCode, "=").trim();
        // Remove everything between [] inclusive
        myFhirCode = myFhirCode.replaceAll("\\[[^\\]]*\\]", "");
        // Split at ( and )
        fhirLinks = myFhirCode.split("[\\(\\{\\}\\)]");
        // Create a link for every part remaining.
        StringBuilder links = new StringBuilder();
        String name = null;
        Pair<String, String> dtLink = null;
        int pos = 0;
        for (String fhirLink: fhirLinks) {
            if (fhirLink == null) {
                continue;
            }
            String mapped = mappedLinks.get(fhirLink);
            String link = null;
            if (mapped != null) {
                links.append(makeLink(fhirLink, mapped));
            } else if (StringUtils.startsWith(fhirLink, "http://hl7.org/fhir") &&
                !StringUtils.startsWith(fhirLink, "http://hl7.org/fhir/R4")) {
                // if it starts with http://hl7.org/fhir and does not contain R4, insert R4
                // and convert to codesystem- style.
                links.append(makeLink(fhirLink,
                    fhirLink.replace("http://hl7.org/fhir/", FHIR_BASE + "codesystem-") + (fhirLink.endsWith(HTML_SUFFIX) ? "" : HTML_SUFFIX)));
            } else if (StringUtils.startsWith(fhirLink, FHIR_TERM + "CodeSystem/v3-")) {
                // if it starts with  http://terminology.hl7.org/CodeSystem/v2- replace with http://hl7.org/fhir/R4/v2/
                // and append /index.html
                links.append(makeLink(fhirLink,
                        fhirLink.replace(FHIR_TERM + "CodeSystem/v3-", FHIR_BASE + "v3/") +
                        "/cs.html")
                );
            } else if (StringUtils.startsWith(fhirLink,  FHIR_TERM + "CodeSystem/v2-")) {                
                // if it starts with  http://terminology.hl7.org/CodeSystem/v2- replace with http://hl7.org/fhir/R4/v2/
                // and append /index.html
                if (StringUtils.startsWith(fhirLink,  FHIR_TERM + "CodeSystem/v2-0360")) {
                    // but first handle the special case of V2 Table 0360, which doesn't have a single code system in FHIR R4 (it has two - one for V2 2.3.1-2.6, and another one for 2.7+)
                    // so in this case we will keep the THO url
                    links.append(makeLink(fhirLink, fhirLink));
                } else {
                    links.append(makeLink(fhirLink,
                        fhirLink.replace(FHIR_TERM + "CodeSystem/v2-", FHIR_BASE + "v2/") + "/index.html")
                    );
                }
            } else if (StringUtils.startsWith(fhirLink,  FHIR_TERM + "CodeSystem/")) {
                links.append(makeLink(fhirLink, fhirLink));
            } else if (Arrays.asList(KNOWN_CODESYSTEM_URLS).contains(fhirLink)) {
                links.append(makeLink(fhirLink, fhirLink));
            } else if (StringUtils.equals(fhirLink, "urn:iso:std:iso:3166")) {
                links.append(makeLink(fhirLink, "https://hl7.org/fhir/R4/iso3166.html"));
            } else if (isMetaField(fhirLink)) {
                links.append(makeLink(fhirLink, FHIR_BASE + "resource.html#Meta"));
            } else if ((dtLink = isFhirDataType(fhirLink, count, versionTags)) != null) {
                // If a FHIR Data Type, link to  http://hl7.org/fhir/R4/datatypes.html#{datatype}
                links.append(makeLink(dtLink.getLeft(), fhirBase(dtLink.getRight()) + dataTypePage(dtLink.getRight(), dtLink.getLeft()) + "#" + dtLink.getLeft()));
            } else if (((dtLink = isFhirDataTypeField(fhirPart + "." + fhirLink, count, versionTags)) != null)) {
                links.append(makeLink(dtLink.getLeft(), fhirBase(dtLink.getRight()) + "datatypes-definitions.html#" + fhirPart + "." + dtLink.getLeft()));
            } else if ((dtLink = isResourceField(fhirPart + "." + fhirLink, count, versionTags)) != null) {
                link = dtLink.getLeft();
                name = StringUtils.substringBefore(link, ".");
                // Fix for FHIR Attribute links
                links.append(makeLink(link, fhirBase(dtLink.getRight()) + name + "-definitions.html#" + link));
            } else if ((dtLink = isFhirDataTypeField(fhirLink, count, versionTags)) != null) {
                // If a FHIR Data Type field, link to fhir/R4/datatypes-definitions.html#{field}
                links.append(makeLink(dtLink.getLeft(), fhirBase(dtLink.getRight()) + "datatypes-definitions.html#" + dtLink.getLeft()));
            } else if ((dtLink = isResource(fhirLink, count, versionTags)) != null) {
                // If a FHIR Resource, link to fhir/R4/{resource}.html
                link = dtLink.getLeft();
                links.append(makeLink(link, fhirBase(dtLink.getRight()) + link.toLowerCase() + HTML_SUFFIX));
            } else if ((dtLink = isResourceField(fhirLink, count, versionTags)) != null) {
                // If a FHIR Resource field, link to fhir/R4/{resource}-definitions.html#{field}
                link = dtLink.getLeft();
                name = StringUtils.substringBefore(link, ".");
                links.append(makeLink(link, fhirBase(dtLink.getRight()) + name.toLowerCase() + "-definitions.html#" + link));
            } else if (fhirLink.matches("^p?[0-9\\-]*$")) {
                links.append(fhirLink);
            } else {
                // Otherwise, force what is likely to be broken link, making someone go through a fix.
                links.append(makeLink(makeBrokenLink(fhirLink, count),"#broken"));
                error("Link to %s not found.%n", count+1, fhirLink);
            }

            // Append the delimiter character
            pos += fhirLink.length();
            if (pos < myFhirCode.length()) {
                links.append(myFhirCode.charAt(pos++));
            }
        }
        return links.toString();
    }

    private Pair<String, String> isFhirDataTypeField(String fhirLink, int count, Set<String> versionTags) {
        Pair<String, String> found = null;
        if (fhirLink.contains(".") && (found = isFhirDataType(StringUtils.substringBefore(fhirLink,"."), 0, versionTags)) != null) {
            String link = found.getLeft() + "." + StringUtils.substringAfter(fhirLink,".");
            if (!link.equals(fhirLink)) {
                warn("%s used where %s meant.%n", count, fhirLink, link);
            }
            return Pair.of(link, found.getRight());
        }
        return null;
    }

    /**
     * Looks up {@code fhirLink} as a FHIR Data Type, resolving the row's primary release
     * first (see {@link #resolveRelease}) and, if not found there, independently trying any
     * other release the row is also tagged with - so a name valid under only one of a row's
     * multiple tagged releases (e.g. R6-only CodeableReference on an "F-R4, F-R6" row) still
     * resolves, against the release it's actually valid under, rather than falling through to
     * a broken-link fallback. Returns the canonical name paired with whichever release
     * actually resolved it (needed by the caller to pick the matching FHIR_BASE), or null.
     */
    private Pair<String, String> isFhirDataType(String fhirLink, int count, Set<String> versionTags) {
        String primary = resolveRelease(versionTags);
        Pair<String, String> found = isFhirDataTypeForRelease(fhirLink, count, primary);
        if (found != null) {
            return found;
        }
        for (String alt : otherReleases(versionTags, primary)) {
            found = isFhirDataTypeForRelease(fhirLink, count, alt);
            if (found != null) {
                warn("%s is not a recognized FHIR Data Type under %s, but is under %s.%n", count, fhirLink, primary, alt);
                return found;
            }
        }
        return null;
    }

    private Pair<String, String> isFhirDataTypeForRelease(String fhirLink, int count, String release) {
        Map<String, Map<String, Triple<String, String, String>>> m = ConverterMap.getMap(release);
        Triple<String, String, String> t = m.get("FHIR Data Type").get(fhirLink.toLowerCase());
        if (t != null) {
            if (!t.getRight().equals(fhirLink) && count != 0) {
                warn("%s used where %s meant.%n", count, fhirLink, t.getRight());
            }
            return Pair.of(t.getRight(), release);
        }
        return null;
    }

    private Pair<String, String> isResourceField(String fhirLink, int count, Set<String> versionTags) {
        Pair<String, String> found = null;
        if (fhirLink.contains(".") && (found = isResource(StringUtils.substringBefore(fhirLink,"."), 0, versionTags)) != null) {
            String link = found.getLeft() + "." + StringUtils.substringAfter(fhirLink, ".");
            if (!link.equals(fhirLink) && count != 0) {
                warn("%s used where %s meant.%n", count, fhirLink, link);
            }
            return Pair.of(link, found.getRight());
        }
        return null;
    }

    private static boolean isMetaField(String fhirLink) {
        return fhirLink.contains("meta.");
    }

    /** Same independent-per-release resolution strategy as {@link #isFhirDataType}, for FHIR Resources. */
    private Pair<String, String> isResource(String fhirLink, int count, Set<String> versionTags) {
        if (fhirLink == null) {
            return null;
        }
        String primary = resolveRelease(versionTags);
        Pair<String, String> found = isResourceForRelease(fhirLink, count, primary);
        if (found != null) {
            return found;
        }
        for (String alt : otherReleases(versionTags, primary)) {
            found = isResourceForRelease(fhirLink, count, alt);
            if (found != null) {
                warn("%s is not a recognized FHIR Resource under %s, but is under %s.%n", count, fhirLink, primary, alt);
                return found;
            }
        }
        return null;
    }

    private Pair<String, String> isResourceForRelease(String fhirLink, int count, String release) {
        Map<String, Map<String, Triple<String, String, String>>> m = ConverterMap.getMap(release);
        Triple<String, String, String> t = m.get("FHIR Resource").get(fhirLink.toLowerCase());
        if (t != null) {
            if (!t.getRight().equals(fhirLink)) {
                warn("%s used where %s meant.%n", count, fhirLink, t.getRight());
            }
            return Pair.of(t.getRight(), release);
        }
        return null;
    }

    protected String makeSegmentLink(String segmentMap, String fhirCode, int count) {
        // if segmentMap is empty, return the value w/o a link.
        if (StringUtils.isBlank(segmentMap)) {
            return segmentMap;
        }

        // if in the form DTNAME-name1 convert to ConceptMap-datatype-DTNAME-to-name1.html
        return makeLink(SEGMENT_TYPE, segmentMap, "ConceptMap-segment-" + parseMap(segmentMap, fhirCode) + HTML_SUFFIX, count);
    }

    protected String makeTableLink(String fhirVocab, int count) {
    	String link = null;
        if (!StringUtils.isBlank(fhirVocab)) {
        	link = ConceptMapConverter.getLinkFromName(fhirVocab);
        	if (link == null) {
        		this.warn("Missing vocabulary mapping for %s", count, fhirVocab);
            	link = ConceptMapConverter.getLinkFromName(fhirVocab);
        	} else {
        		tableLinks.put(link, Triple.of(fhirVocab, count, link));
        	}
        }
        return makeLink(TABLE_TYPE, fhirVocab, link, count); 
    }

    protected String makeDataTypeLink(String v2DataType, String fhirDatatype, int count) {

        // if v2DataTypeMap is empty, return the value w/o a link.
        if (StringUtils.isBlank(v2DataType)) {
            return v2DataType;
        }

        return makeLink(DATA_TYPE, v2DataType,
            "ConceptMap-datatype-" + parseMap(v2DataType, fhirDatatype) + HTML_SUFFIX, count);
    }


    private String parseMap(String map, String fhirCode) {
        // Replace all Reference(name) with name
        String myMap = map.replaceAll("Reference\\(([^\\)]*)\\)","$1");

        // if in the form DTNAME[FhirType-other], convert to ConceptMap-datatype-XX[other]-to-XX
        if (myMap.matches("[A-Z0-9]{2,3}\\[[^\\]]*\\]")) {
            String prefix = StringUtils.substringBefore(map, "[");
            String fhirPart = StringUtils.substringBefore(StringUtils.substringAfter(myMap, "["), "]");
            String other = StringUtils.substringAfter(fhirPart,"-");
            if (other.length() != 0) {
                myMap = prefix + "[" + other + "]";
            } else {
                myMap = prefix;
            }
            if (StringUtils.isBlank(fhirCode) || true) {
                fhirCode = StringUtils.substringBefore(fhirPart,"-");;
            }
        }

        // If fhirCode ends with [1], remove it.
        // if in the form XX- convert to ConceptMap-datatype-XX-to-XX.html
        String myFhirCode = fhirCode.replaceAll("Reference\\(([^\\)]*)\\)","$1")
                                    .replaceAll("[\\[\\(][^\\]\\)]*[\\]\\)]","");


        return makeId(String.format("%s-to-%s", myMap, myFhirCode));
    }

    private static String makeBrokenLink(String fhirLink, int count) {
        return "<span style='font-weight: bold; color: red'>" + fhirLink + "</span>";
    }

    private String makeLink(String type, String text, String link, int count) {
        Map<String, Triple<String, Integer, String>> t;
        switch (type) {
        case SEGMENT_TYPE:
            t = segmentLinks;
            break;
        case DATA_TYPE:
            t = dataTypeLinks;
            break;
        case TABLE_TYPE:
            t = tableLinks;
            break;
        default:
        	t = null;
        	break;
        }
        if (t != null && link != null) {
            t.put(link, Triple.of(text, count, getSourceFileName()));
            return makeLink(text, link);
        }
        return text;
    }

    private String makeLink(String text, String link) {
        return String.format("<a href='%s'>%s</a>", link, text);
    }

    static boolean printLinkData(String output) {
        String names[] = { "FHIR", "Segments", "Tables", "Data Types" };

        Set<String> htmlFiles = new HashSet<>();
        Collection<File> files = FileUtils.listFiles(new File(output), new String[] { "fsh" }, false);
        for (File file: files) {
            htmlFiles.add(CONCEPT_MAP_FILENAME + makeId(file.getName()) + HTML_SUFFIX);
        }
        List<Map<String,Triple<String, Integer, String>>> maps = Arrays.asList(fhirLinks, segmentLinks, tableLinks, dataTypeLinks);
        boolean allValid = true;
        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i]);
            for (Map.Entry<String, Triple<String, Integer, String>> link: maps.get(i).entrySet()) {
                // Verify the link target, and report if not valid
                String page = link.getKey();
                if (page.equals(ConceptMapConverter.UNSPECIFIED_MAPPING)) {
                	continue;
                }
                if (page.contains(HTML_SUFFIX) && !htmlFiles.contains(page)) {
                    report(true, link.getValue().getRight(), link.getValue().getMiddle(), "%s%n",
                        explainProblem(link.getValue(), output));
                    allValid = false;
                }
            }
        }

        return allValid;
    }

    /**
     * Diagnose the problem in a link.
     * @param triple  The link string.
     * @param output
     * @return  A string describing the problem with it.
     */
    protected static String explainProblem(Triple<String, Integer, String> triple, String output) {
        String link = triple.getLeft();
        String type = StringUtils.substringBefore(link, "[");
        String qual = StringUtils.substringBetween(link, "[", "]");
        String[] qualParts = qual == null ? new String[0] : qual.split("[^A-Za-z0-9.]", 2);
        String typeFound = null;
        if (StringUtils.isAllEmpty(type)) {
            return String.format("%s is missing the V2 artifact.", link);
        }

        if (type.contains(".#ext-")) {
            return String.format("Extensions not supported yet for %s", type);
        }

        boolean found = false;
        for (Map.Entry<String, Map<String, Triple<String, String, String>>> e: ConverterMap.getMap().entrySet()) {
            if (Arrays.asList(DATA_TYPE, "Message Type", TABLE_TYPE, SEGMENT_TYPE).contains(e.getKey()) && (e.getValue().get(type) != null)) {
                found = true;
                switch (e.getKey()) {
                case DATA_TYPE:
                    typeFound = DATATYPE_TYPE;
                    break;
                case "Message Type":
                    typeFound = MESSAGE_TYPE;
                    break;
                case TABLE_TYPE:
                case SEGMENT_TYPE:
                    typeFound = e.getKey();
                    break;
                default:
                	typeFound = "";
                	break;
                }
                break;
            }
        }
        if (!found) {
            return String.format("%s is not a recognized V2 artifact", type);
        }

        if (qualParts.length < 1 || qualParts[0].length() < 1) {
            return String.format("%s has no FHIR Structure Specified", link);
        }

        found = false;
        for (Map.Entry<String, Map<String, Triple<String, String, String>>> e: ConverterMap.getMap().entrySet()) {
            if (Arrays.asList("FHIR Data Type", "FHIR Resource").contains(e.getKey())) {
                if (e.getValue().get(qualParts[0].toLowerCase()) != null) {
                    found = true;
                    break;
                }
            }
        }
        if (!found) {
            return String.format("%s is not a recognized FHIR artifact", qualParts[0]);
        }

        String fshFilename = qualParts.length > 1 ?
            String.format("%s %s[%s] to %s.fsh", typeFound, type, qualParts[1], qualParts[0]) :
            String.format("%s %s to %s.fsh", typeFound, type, qualParts[0]);
        String filename = null;
        switch (typeFound) {
        case DATATYPE_TYPE:
            filename = qualParts.length > 1 ?
                String.format("HL7 Data Type - FHIR E2_ %s[%s-%s] - Sheet1.csv", type, qualParts[0], qualParts[1]) :
                String.format("HL7 Data Type - FHIR E2_ %s[%s] - Sheet1.csv", type, qualParts[0]);
            break;
        case MESSAGE_TYPE:
            filename = qualParts.length > 1 ?
                String.format("HL7 Message - FHIR E2_ %s[%s-%s] - Sheet1.csv", type, qualParts[0], qualParts[1]) :
                String.format("HL7 Message - FHIR E2_ %s[%s] - Sheet1.csv", type, qualParts[0]);
            break;
        case SEGMENT_TYPE:
            filename = qualParts.length > 1 ?
                String.format("HL7 Segment - FHIR E2_ %s[%s-%s] - Sheet1.csv", type, qualParts[0], qualParts[1]) :
                String.format("HL7 Segment - FHIR E2_ %s[%s] - Sheet1.csv", type, qualParts[0]);
            break;
        case TABLE_TYPE:
            filename = String.format("HL7 Concept Map - FHIR E2_ %s - Sheet1.csv", type);
            break;
        }

        staticQualifier = "";
        if (qualParts.length > 1) {
        	staticQualifier = "[" + qualParts[1] + "]";
        }
        createMissingFish(output, fshFilename, typeFound, triple.getRight() + ":" + triple.getMiddle(), type, qualParts[0]);
        return String.format("No mapping for %s. Missing file: %s", triple.getLeft(), filename);
    }

    protected static void createMissingFish(String output, String fshFilename, String typeFound,
        String sourceFileName, String v2Type, String fhirType) {

        File f = new File(output, "Unsupported " + fshFilename);
        if (!f.exists() || f.lastModified() - System.currentTimeMillis() > 20000) {
            try (FileWriter fw = new FileWriter(f);
                PrintWriter pw = new PrintWriter(fw);) {
                writeHeader(fshFilename, pw, sourceFileName, typeFound, v2Type, fhirType, fhirType, null, null, null);
            } catch (Exception e) {
                e.printStackTrace(log);
            }
        }
    }

    protected void error(String format, int line, Object ... args) {
        report(true, getSourceFileName(), line, format, args);
    }

    protected void warn(String format, int line, Object ... args) {
        report(false, getSourceFileName(), line, format, args);
    }

    protected void info(String format, int line, Object ... args) {
        System.out.printf(source + ": " + format, args);
    }

    protected static void report(boolean isError, String source, int line, String format, Object ...args) {
        if (isError) {
            errCount++;
        } else {
            warnCount++;
        }

        if (log == null) {
            try {
                log = new PrintWriter(new FileWriter(errorOutput));
            } catch (IOException e) {
            }
        }
        String subStrBeforeLast = StringUtils.substringBeforeLast(source, "\\");
        if (subStrBeforeLast != null) {
            subStrBeforeLast = subStrBeforeLast.replace("\\", ".");
        }
        String message = String.format((isError ? "E" + errCount : "W" + warnCount) + ") " + format + "\tat " + subStrBeforeLast + "(" + StringUtils.substringAfterLast(source, "\\") + ":" + line + ")\n", args);
        if (!reportErrorsOnly || isError) {
            System.err.print(message);
            log.print(message);
        }
        if (line > 0 && source != null && source.length() > 5) {
            message = getLine(source, line);
            if (message == null) { 
                message = "No corresponding line (" + line + ") in source file!";
            }
            System.err.printf("\tnear: %s%n", message);
            log.printf("\tnear: %s%n", message);
        }
    }

    private static String getLine(String source, int line) {
        String filestr;
        String[] sa;
        try {
            filestr = FileUtils.readFileToString(new File(source), StandardCharsets.UTF_8);
            sa = filestr.split("\r\n");
            if (line < sa.length) {
                return sa[line-1];
            } else {
                return null;
            }
        } catch (IOException e) {
            return e.getMessage();
        }
    }

    protected static int getErrorCount() {
        return errCount;
    }

    protected static int getWarnCount() {
        return warnCount;
    }

    /**
     * Generate this file and include it in resources so that resources that change
     * nothing other than publication date don't show up as changed files.
     * 
     * @param output	The location to put the publication data.
     */
	public static void generatePublicationData(String output) {
		File f = new File(StringUtils.defaultIfEmpty(output, "."), "PublicationData.fsh");
		try (PrintWriter pw = new PrintWriter(new FileWriter(f, StandardCharsets.UTF_8))) {
			pw.println("RuleSet: PublicationData");
	        pw.println("* version = \"1.0\"");
	        pw.println("* status = #active");
	        pw.println("* experimental = true");
	        pw.println("* publisher = \"HL7 International, Inc\"");
	        pw.println("* contact.telecom.system = #email");
	        pw.println("* contact.telecom.value = \"v2-to-fhir@lists.hl7.org\"");
	        Calendar cal = Calendar.getInstance();
	        pw.printf("* date = \"%tF\"%n", cal);
	        pw.printf("* copyright = \"Copyright (c) %d, HL7 International, Inc., All Rights Reserved.\"%n", cal.get(Calendar.YEAR));
		} catch (IOException e) {
			log.println("Cannot write to " + f + ": " + e.getMessage());
		}
	}
}
