// Version/Incubator toggle controls above generated intro tables. Each generated <tr>
// carries one combo-class naming every tag it's valid under (e.g. "R4R6"), computed by
// ConverterImpl.comboClass(). Visibility is driven entirely by one CSS rule per
// combo-class actually present on the page - toggling a tag recomputes those rules'
// display value directly, never walks the rows themselves.

var v2fhirComboClasses = null;
var v2fhirTags = null;

function v2fhirStorageKey(tag) {
    return "v2fhir-show-" + tag;
}

function v2fhirIsEnabled(tag) {
    var v = localStorage.getItem(v2fhirStorageKey(tag));
    return v === null ? true : v === "true";
}

function v2fhirComboClassesOnPage() {
    if (!v2fhirComboClasses) {
        var seen = {};
        Array.prototype.forEach.call(document.querySelectorAll("table.grid tbody tr"), function (row) {
            seen[row.className] = true;
        });
        v2fhirComboClasses = Object.keys(seen);
    }
    return v2fhirComboClasses;
}

function v2fhirTagsOnPage() {
    if (!v2fhirTags) {
        v2fhirTags = Array.prototype.map.call(document.querySelectorAll(".v2fhir-toggle-btn"), function (b) {
            return b.getAttribute("data-tag");
        });
    }
    return v2fhirTags;
}

function getCSSRule(className) {
    var style = document.getElementById("v2fhir-toggle-rules");
    if (!style) {
        style = document.createElement("style");
        style.id = "v2fhir-toggle-rules";
        document.head.appendChild(style);
    }
    var sheet = style.sheet;
    for (var i = 0; i < sheet.cssRules.length; i++) {
        if (sheet.cssRules[i].selectorText === "." + className) {
            return sheet.cssRules[i].style;
        }
    }
    return sheet.cssRules[sheet.insertRule("." + className + " {}", sheet.cssRules.length)].style;
}

function updateStyles() {
    v2fhirComboClassesOnPage().forEach(function (comboClass) {
        var visible = v2fhirTagsOnPage().some(function (tag) {
            return v2fhirIsEnabled(tag) && comboClass.indexOf(tag) !== -1;
        });
        getCSSRule(comboClass).display = visible ? "" : "none";
    });
    Array.prototype.forEach.call(document.querySelectorAll(".v2fhir-toggle-btn"), function (b) {
        b.classList.toggle("v2fhir-toggle-off", !v2fhirIsEnabled(b.getAttribute("data-tag")));
    });
}

function updateStates(tag) {
    var enabled = v2fhirIsEnabled(tag);
    if (enabled) {
        // Never let every button on the page end up disabled at once: if this is the
        // last one enabled, swap - enable another button instead of hiding every row.
        var others = v2fhirTagsOnPage().filter(function (t) { return t !== tag; });
        if (!others.some(v2fhirIsEnabled)) {
            if (others.length === 0) {
                return; // sole control on the page - nothing to swap to
            }
            localStorage.setItem(v2fhirStorageKey(others[0]), "true");
        }
    }
    localStorage.setItem(v2fhirStorageKey(tag), enabled ? "false" : "true");
    updateStyles();
}

document.addEventListener("DOMContentLoaded", updateStyles);
