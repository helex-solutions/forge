#!/usr/bin/env python3
"""
Generate Forge hand-written-style Java extension classes from the
hl7.fhir.uv.extensions.r5 npm package StructureDefinition JSON files.

Output:
  - one Java file per Extension under the target package directory
  - a names file listing every emitted simple class name (for the
    ForgeGenerator.HAND_WRITTEN_TYPES drift guard) + its canonical URL
    (for gen-hl7-uv-bootstrap.py, which emits HL7ExtensionsBootstrap)
"""
import json
import os
import pathlib
import re
import sys

SRC = pathlib.Path(sys.argv[1])     # node_modules/hl7.fhir.uv.extensions.r5
DST = pathlib.Path(sys.argv[2])     # forge-hl7-extensions/src/main/java/org/helex/forge/extension/hl7
MANIFEST = pathlib.Path(sys.argv[3])  # path to write the names+urls manifest

PKG = "org.helex.forge.extension.hl7"

# FHIR primitive type → Java type + required import (None if java.lang)
PRIMITIVE_TYPES = {
    "boolean": ("Boolean", None),
    "decimal": ("BigDecimal", "java.math.BigDecimal"),
    "integer": ("Integer", None),
    "integer64": ("Long", None),
    "positiveInt": ("Integer", None),
    "unsignedInt": ("Integer", None),
    "date": ("LocalDate", "java.time.LocalDate"),
    "dateTime": ("OffsetDateTime", "java.time.OffsetDateTime"),
    "instant": ("OffsetDateTime", "java.time.OffsetDateTime"),
    "time": ("LocalTime", "java.time.LocalTime"),
    "string": ("String", None),
    "code": ("String", None),
    "uri": ("String", None),
    "url": ("String", None),
    "canonical": ("String", None),
    "markdown": ("String", None),
    "id": ("String", None),
    "oid": ("String", None),
    "uuid": ("String", None),
    "base64Binary": ("String", None),
    "xhtml": ("String", None),
}

# FHIR datatypes that live in org.helex.forge.datatype.
DATATYPES = {
    "Address", "Age", "Annotation", "Attachment", "Availability",
    "CodeableConcept", "CodeableReference", "Coding", "ContactDetail",
    "ContactPoint", "Count", "DataRequirement", "Distance", "Dosage",
    "Duration", "ExtendedContactDetail", "Expression", "HumanName",
    "Identifier", "Meta", "Money", "MonetaryComponent", "MoneyQuantity",
    "Narrative", "ParameterDefinition", "Period", "Quantity", "Range",
    "Ratio", "RatioRange", "Reference", "RelatedArtifact", "SampledData",
    "Signature", "SimpleQuantity", "Timing", "UsageContext",
    "VirtualServiceDetail",
}

# Extension ids that are "complex" (sub-extensions). For these we emit inner
# classes. For "simple", a single `value` field.


def to_field_ident(s: str) -> str:
    """Sanitise a FHIR slice name to a Java field identifier (camelCase)."""
    # Strip bracket suffix (value[x] → valueX)
    s = re.sub(r"\[x\]", "X", s)
    # Split on any non-identifier char and camelCase-join
    parts = [p for p in re.split(r"[^A-Za-z0-9]+", s) if p]
    if not parts:
        return ""
    out = parts[0]
    # Lowercase first letter
    out = out[0].lower() + out[1:]
    for p in parts[1:]:
        out += p[0].upper() + p[1:]
    if out and out[0].isdigit():
        out = "x" + out
    # Java reserved words
    if out in _JAVA_KEYWORDS:
        out += "_"
    return out


_JAVA_KEYWORDS = {
    "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char",
    "class", "const", "continue", "default", "do", "double", "else", "enum",
    "extends", "final", "finally", "float", "for", "goto", "if", "implements",
    "import", "instanceof", "int", "interface", "long", "native", "new",
    "package", "private", "protected", "public", "return", "short", "static",
    "strictfp", "super", "switch", "synchronized", "this", "throw", "throws",
    "transient", "try", "void", "volatile", "while", "record", "yield",
    "sealed", "permits", "non-sealed",
}


def pascal(s: str) -> str:
    """Convert kebab/camel mixed segments to PascalCase Java class."""
    out = []
    for part in s.split("-"):
        if not part:
            continue
        out.append(part[0].upper() + part[1:])
    name = "".join(out)
    # Java identifiers cannot start with a digit. Prefix with "X" to keep the
    # canonical IG ordinal (e.g. "11179-ObjectClass" → "X11179ObjectClass").
    if name and name[0].isdigit():
        name = "X" + name
    return name


def java_type_for(code: str):
    """Return (java_type, extra_import, is_forge_datatype)."""
    if code in PRIMITIVE_TYPES:
        jt, imp = PRIMITIVE_TYPES[code]
        return jt, imp, False
    if code in DATATYPES:
        return code, f"org.helex.forge.datatype.{code}", True
    # Fallback — keep as String (some non-standard codes end up here).
    return "String", None, False


def find_value_x(elements, depth):
    """Find the value[x] element at Extension.(extension.){depth}value[x]."""
    target = "Extension." + ".".join(["extension"] * depth) + (".value[x]" if depth == 0 else ".value[x]")
    for el in elements:
        if el.get("path") == target and el.get("type"):
            return el
    return None


def parse_sd(path: pathlib.Path):
    """Parse a StructureDefinition Extension; returns a spec dict."""
    data = json.loads(path.read_text())
    if data.get("type") != "Extension":
        return None
    name = data["id"]
    url = data["url"]
    title = data.get("title") or data.get("name") or name
    description = (data.get("description") or title).strip()

    elements = data.get("differential", {}).get("element", [])
    sub_extensions = []  # [(slice_name, value_type_code, min, max, short)]
    top_value_type = None

    # Walk and collect.
    cur_slice = None
    for el in elements:
        p = el.get("path", "")
        if p == "Extension.value[x]":
            t = el.get("type") or []
            if t:
                top_value_type = t[0].get("code")
            continue
        if p == "Extension.extension" and el.get("sliceName"):
            cur_slice = {
                "name": el["sliceName"],
                "min": el.get("min") or 0,
                "max": el.get("max") or "1",
                "value_type": None,
                "short": el.get("short") or el.get("definition") or "",
            }
            sub_extensions.append(cur_slice)
            continue
        if p == "Extension.extension.value[x]" and cur_slice is not None:
            t = el.get("type") or []
            if t:
                cur_slice["value_type"] = t[0].get("code")
            continue

    if sub_extensions:
        return {
            "kind": "complex",
            "name": name,
            "url": url,
            "title": title,
            "description": description,
            "subs": sub_extensions,
        }
    if top_value_type:
        return {
            "kind": "simple",
            "name": name,
            "url": url,
            "title": title,
            "description": description,
            "value_type": top_value_type,
        }
    return None


def render_simple(spec):
    cls = pascal(spec["name"]) + "Extension"
    value_type = spec["value_type"]
    jt, extra_import, is_forge = java_type_for(value_type)
    imports = ["lombok.Getter", "lombok.Setter", "lombok.experimental.Accessors",
               "org.helex.forge.extension.ExtensionModel",
               "org.helex.forge.validation.TypeForged"]
    if extra_import:
        imports.append(extra_import)
    imports = sorted(set(imports))
    imports_block = "\n".join(f"import {i};" for i in imports)
    desc = spec["description"].replace("\n", " ").strip()
    # Truncate overly long descriptions to one sentence or ~300 chars
    desc_short = desc[:500]
    return cls, f"""package {PKG};

{imports_block}

/**
 * {escape_javadoc(desc_short)}
 *
 * <p>Canonical URL: {{@code {spec["url"]}}}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "{spec["url"]}")
public class {cls} extends ExtensionModel {{

    /** FHIR {{@code value{value_type[:1].upper() + value_type[1:]}}}. */
    private {jt} value;
}}
"""


def render_complex(spec):
    cls = pascal(spec["name"]) + "Extension"
    imports = {"lombok.Getter", "lombok.Setter", "lombok.experimental.Accessors",
               "org.helex.forge.extension.ExtensionModel",
               "org.helex.forge.validation.TypeForged"}
    fields = []
    inners = []
    used_names = set()
    for sub in spec["subs"]:
        raw = sub["name"]
        vt = sub["value_type"]
        if vt is None:
            continue
        # Field name — camelCase and strip non-identifier chars.
        fld = to_field_ident(raw)
        # Avoid overriding ExtensionModel.getUrl() (String return type) with a
        # covariant inner-class return. Rename the field/inner class.
        if fld == "url":
            fld = "urlSub"
        if fld in used_names or not fld:
            # Deterministic collision resolver — suffix with _2, _3, …
            i = 2
            while f"{fld}_{i}" in used_names:
                i += 1
            fld = f"{fld}_{i}"
        used_names.add(fld)
        # Inner class name — PascalCase of the sanitised field name.
        inner_cls = fld[0].upper() + fld[1:]
        if inner_cls == cls:
            inner_cls += "Sub"
        jt, extra_import, is_forge = java_type_for(vt)
        if extra_import:
            imports.add(extra_import)
        fields.append((fld, inner_cls, sub["min"], sub["max"], vt, sub["short"], raw))
        inners.append((inner_cls, jt, vt, raw))

    imports_sorted = "\n".join(f"import {i};" for i in sorted(imports))
    field_block = "\n".join(
        f"    /** {{@code extension[{raw}]}} ({mn}..{mx}) — value[x] = {{@code {vt}}}. */\n"
        f"    private {inner} {fld};"
        for fld, inner, mn, mx, vt, _short, raw in fields
    )
    inner_block = "\n\n".join(
        f"    /** {{@code extension[{raw}].value[x]}} ({{@code {vt}}}). */\n"
        f"    @Getter\n    @Setter\n    @Accessors(chain = true)\n"
        f"    public static class {inner} extends ExtensionModel {{\n"
        f"        private {jt} value;\n"
        f"    }}"
        for inner, jt, vt, raw in inners
    )
    desc = spec["description"].replace("\n", " ").strip()[:500]
    return cls, f"""package {PKG};

{imports_sorted}

/**
 * {escape_javadoc(desc)}
 *
 * <p>Canonical URL: {{@code {spec["url"]}}}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "{spec["url"]}")
public class {cls} extends ExtensionModel {{

{field_block}

{inner_block}
}}
"""


def escape_javadoc(s: str) -> str:
    # Escape HTML-significant chars inside javadoc and collapse whitespace.
    s = s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
    s = re.sub(r"\s+", " ", s).strip()
    # Escape * / to avoid closing the javadoc
    s = s.replace("*/", "* /")
    if not s:
        s = "Generated extension."
    return s


def main():
    DST.mkdir(parents=True, exist_ok=True)
    names = []
    urls = []
    skipped = []
    for f in sorted(SRC.glob("StructureDefinition-*.json")):
        spec = parse_sd(f)
        if spec is None:
            continue
        if spec["kind"] == "simple":
            cls, body = render_simple(spec)
        else:
            cls, body = render_complex(spec)
        (DST / f"{cls}.java").write_text(body)
        names.append(cls)
        urls.append((cls, spec["url"]))

    MANIFEST.write_text(
        "# name\turl\n"
        + "\n".join(f"{c}\t{u}" for c, u in urls)
    )
    print(f"emitted {len(names)} extension classes to {DST}")
    print(f"manifest -> {MANIFEST}")


if __name__ == "__main__":
    main()
