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
import org.apache.commons.lang3.StringUtils;
import org.hl7.v2tofhir.ConverterImpl.Row;

import com.opencsv.bean.CsvBindByPosition;

public class SegmentInput implements Cloneable, Convertible {
    /** The V2 coding system */
    @CsvBindByPosition(position=0)
    String v2Sort;
    @CsvBindByPosition(position=1)
    String v2Code;
    @CsvBindByPosition(position=2)
    String v2Name;
    @CsvBindByPosition(position=3)
    String v2Datatype;
    @CsvBindByPosition(position=4)
    String v2Min;
    @CsvBindByPosition(position=5)
    String v2Max;
    @CsvBindByPosition(position=6)
    String conditionANTLR;
    @CsvBindByPosition(position=7)
    String conditionfhirPath;
    @CsvBindByPosition(position=8)
    String conditionNarrative;
    @CsvBindByPosition(position=9)
    String fhirCode;
    @CsvBindByPosition(position=10)
    String fhirExtension;
    @CsvBindByPosition(position=11)
    String fhirDatatype;
    @CsvBindByPosition(position=12)
    String fhirMin;
    @CsvBindByPosition(position=13)
    String fhirMax;
    @CsvBindByPosition(position=14)
    String v2DataTypeMap;
    @CsvBindByPosition(position=15)
    String fhirVocab;
    @CsvBindByPosition(position=16)
    String fhirValue;
    @CsvBindByPosition(position=18)
    String comments;
    /** Not opencsv-bound; set by ConverterImpl.load() after parsing. See Convertible. */
    String versionTagsRaw;
    @Override
    public void setVersionTagsRaw(String raw) {
        this.versionTagsRaw = raw;
    }
    @Override
    public String getVersionTagsRaw() {
        return versionTagsRaw;
    }
    /** True if every column on this row is blank - stray padding at the end of a sheet. */
    public boolean isBlank() {
        return StringUtils.isAllBlank(v2Sort, v2Code, v2Name, v2Datatype, v2Min, v2Max,
            conditionANTLR, conditionfhirPath, conditionNarrative, fhirCode, fhirExtension,
            fhirDatatype, fhirMin, fhirMax, v2DataTypeMap, fhirVocab, fhirValue, comments);
    }

    public SegmentInput copy() {
        try {
            return (SegmentInput) clone();
        } catch (CloneNotSupportedException e) {
            // Won't happen
        }
        return null;
    }
    @Override
    public Row convert() {
        Row r = new Row();
        r.conditionANTLR = StringUtils.defaultString(this.conditionANTLR);
        r.conditionFHIRPath = StringUtils.defaultString(this.conditionfhirPath);
        r.conditionNarrative = StringUtils.defaultString(this.conditionNarrative);
        r.dataType = null;
        r.targetCode = this.fhirCode.trim();
        if (StringUtils.isBlank(this.fhirCode) || r.targetCode.toLowerCase().contains("n/a")) {
            // Discard non-applicable mappings
            return null;
        }
        r.targetDisplay = r.targetCode;
        r.targetType = this.fhirDatatype;
        r.targetMax = this.fhirMax;
        r.targetMin = this.fhirMin;
        r.sourceCode = this.v2Code;
        r.sourceType = this.v2Datatype;
        r.sourceMax = this.v2Max;
        r.sourceMin = this.v2Max;
        r.sourceDisplay = this.v2Name;
        r.targetValue = this.fhirValue;
        r.mapping = this.v2DataTypeMap;
        r.vocab = this.fhirVocab;
        r.comments = this.comments;
        r.versionTags = parseVersionTags();
        return r;
    }
}