#!/usr/bin/env python3
"""
Extract the subset of a FHIR release's core conformance resources that an instance
validator needs to parse and validate the resource types listed in a roots file.
It writes forge-definitions-r5 (from hl7.fhir.r5.core#5.0.0) and forge-definitions-r6
(from hl7.fhir.r6.core#6.0.0-snapshot1); nothing in it is particular to a release.

Why a subset: HAPI's DefaultProfileValidationSupport inflates the whole
hl7.fhir.r5.core package (307 StructureDefinitions plus every ValueSet and
CodeSystem) and does not fit a 512 MB service heap. The validator only needs
the definitions reachable from the resource types a service actually profiles.

Closure, starting from each root StructureDefinition:
  - baseDefinition chain (Organization -> DomainResource -> Resource)
  - every element type in the snapshot (datatypes and primitives), and any
    core profile on that type
  - ValueSets of REQUIRED bindings, and the CodeSystems those ValueSets include

Narrative (`text`) is dropped from every emitted resource: it is display-only
and is the single largest element in most StructureDefinitions.

HL7 extensions: with --extensions, every extension Forge models in
forge-hl7-extensions' `extension/hl7` package (its @TypeForged URLs) is added as a root,
resolved from the hl7.fhir.uv.extensions.r5 package Forge generated those
classes from, and emitted DIFFERENTIAL-ONLY: HAPI generates an extension's
snapshot lazily when an instance uses it, so 629 of them cost ~8 MB of heap
instead of ~57 MB. Their closure (value types, sub-extensions, required-binding
ValueSets) is computed from the package's snapshots before stripping.

Cross-version extensions: with --cross-version, every StructureDefinition in that
directory (forge-definitions-r5/cross-version/) is added as a root and emitted
differential-only, like the HL7 extensions. These are HL7 cross-version extension
canonicals (http://hl7.org/fhir/<M.m>/StructureDefinition/extension-<Path>) for
which HL7 has not published an R5-target package (hl7.fhir.uv.xver-r6.r5) yet.
Without the definition HAPI rejects the URL ("invalid Version '6.0'"). A clash
with a packaged canonical fails the run: drop the local file once HL7 ships it.

HL7 Terminology: with --terminology, ValueSets and CodeSystems the closure needs
but core does not define (required bindings such as Condition.clinicalStatus,
whose core ValueSet includes the terminology.hl7.org condition-clinical
CodeSystem) are resolved from the hl7.terminology.r5 package. Without them HAPI
cannot check a code against those bindings and rejects valid instances.

Extra terminology: with --extra-terminology, every ValueSet / CodeSystem canonical
in that file (forge-definitions-r5/extra-terminology.txt) is added as a root. The
closure follows only REQUIRED bindings, so a system R5 binds as example, preferred
or extensible is never reached; when an emr module emits codes from one anyway,
HAPI reports "Unknown Code System" for valid codes. A listed ValueSet pulls in the
CodeSystems it includes. Each line names the module that needs it.

Usage:
  gen-base-definitions.py <source> <roots.txt> <output-dir>
      [--extensions <hl7.fhir.uv.extensions.r5 package dir> --forge-hl7 <forge-hl7-extensions extension/hl7 dir>]
      [--terminology <hl7.terminology.r5 package dir>]
      [--cross-version <forge-definitions-r5/cross-version dir>]
      [--extra-terminology <forge-definitions-r5/extra-terminology.txt>]

  <source>   either definitions.json.zip (see scripts/fetch-fhir-spec.sh) or an
             unpacked hl7.fhir.r5.core or hl7.fhir.r6.core npm `package/` directory
  <roots.txt> one resource type or canonical per line; `#` starts a comment
  <output-dir> emptied, then filled with <ResourceType>-<id>.json + index.txt
"""
import argparse
import re
import json
import pathlib
import sys
import zipfile

CORE = "http://hl7.org/fhir/StructureDefinition/"
CONFORMANCE_TYPES = {"StructureDefinition", "ValueSet", "CodeSystem"}
XVER_URL = re.compile(r"^http://hl7\.org/fhir/\d+\.\d+/StructureDefinition/extension-[A-Za-z]+(\.[A-Za-z]+)+$")


def load_source(src):
    """Return {canonical url (no version): resource} for SD/VS/CS in the source."""
    out = {}

    def add(res):
        if isinstance(res, dict) and res.get("resourceType") in CONFORMANCE_TYPES and res.get("url"):
            out[res["url"]] = res

    if src.is_file() and src.suffix == ".zip":
        with zipfile.ZipFile(src) as z:
            for name in z.namelist():
                if not name.endswith(".json"):
                    continue
                doc = json.loads(z.read(name))
                if doc.get("resourceType") == "Bundle":
                    for entry in doc.get("entry", []):
                        add(entry.get("resource"))
                else:
                    add(doc)
    elif src.is_dir():
        for f in sorted(src.glob("*.json")):
            if f.name.split("-", 1)[0] in CONFORMANCE_TYPES:
                add(json.loads(f.read_text(encoding="utf-8")))
    else:
        sys.exit(f"source must be definitions.json.zip or a package directory: {src}")
    return out


def unversioned(canonical):
    return canonical.split("|", 1)[0]


def read_roots(path):
    roots = []
    for line in path.read_text(encoding="utf-8").splitlines():
        line = line.split("#", 1)[0].strip()
        if line:
            roots.append(line if line.startswith("http") else CORE + line)
    return roots


def closure(index, roots):
    seen, missing = set(), set()
    stack = list(roots)
    while stack:
        url = unversioned(stack.pop())
        if url in seen:
            continue
        res = index.get(url)
        if res is None:
            missing.add(url)
            continue
        seen.add(url)
        kind = res["resourceType"]
        if kind == "StructureDefinition":
            if res.get("baseDefinition"):
                stack.append(res["baseDefinition"])
            # Differential too: differential-only extensions keep abstract types (DataType)
            # that their package snapshot had expanded.
            elements = res.get("snapshot", {}).get("element", []) + res.get("differential", {}).get("element", [])
            for el in elements:
                for t in el.get("type", []):
                    code = t.get("code", "")
                    if code.startswith("http://hl7.org/fhirpath/"):
                        continue  # FHIRPath system types, not StructureDefinitions
                    stack.append(code if code.startswith("http") else CORE + code)
                    stack.extend(p for p in t.get("profile", []) if p.startswith(CORE))
                binding = el.get("binding", {})
                if binding.get("strength") == "required" and binding.get("valueSet"):
                    stack.append(binding["valueSet"])
        elif kind == "ValueSet":
            for inc in res.get("compose", {}).get("include", []):
                if inc.get("system"):
                    stack.append(inc["system"])
                stack.extend(inc.get("valueSet", []))
    return seen, missing


TYPE_FORGED = re.compile(r'@TypeForged\(url = "(http://hl7\.org/fhir/StructureDefinition/[^"]+)"')


def forge_hl7_extension_urls(forge_hl7_dir):
    """Canonicals of the HL7 extensions Forge models — one @TypeForged per class."""
    urls = set()
    for f in sorted(forge_hl7_dir.glob("*.java")):
        urls.update(TYPE_FORGED.findall(f.read_text(encoding="utf-8")))
    return sorted(urls)


def main():
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("source", type=pathlib.Path)
    ap.add_argument("roots", type=pathlib.Path)
    ap.add_argument("out", type=pathlib.Path)
    ap.add_argument("--extensions", type=pathlib.Path, help="hl7.fhir.uv.extensions.r5 package/ dir")
    ap.add_argument("--forge-hl7", type=pathlib.Path, help="forge-hl7-extensions .../extension/hl7 source dir")
    ap.add_argument("--terminology", type=pathlib.Path, help="hl7.terminology.r5 package/ dir")
    ap.add_argument("--cross-version", type=pathlib.Path, help="forge-definitions-r5/cross-version dir")
    ap.add_argument("--extra-terminology", type=pathlib.Path, help="forge-definitions-r5/extra-terminology.txt")
    args = ap.parse_args()
    if bool(args.extensions) != bool(args.forge_hl7):
        sys.exit("--extensions and --forge-hl7 go together")
    src, roots_file, out = args.source, args.roots, args.out
    index = load_source(src)
    diff_only = set()
    roots = read_roots(roots_file)
    if args.extensions:
        ext_index = load_source(args.extensions)
        for url, res in ext_index.items():
            if url not in index:  # core wins on a clash
                index[url] = res
                if res["resourceType"] == "StructureDefinition":
                    diff_only.add(url)
        ext_roots = forge_hl7_extension_urls(args.forge_hl7)
        not_in_package = [u for u in ext_roots if u not in ext_index]
        if not_in_package:
            sys.exit(f"Forge models extensions the package does not define: {not_in_package}")
        roots += ext_roots
        print(f"HL7 extension roots from Forge: {len(ext_roots)}")
    if args.terminology:
        added = 0
        for url, res in load_source(args.terminology).items():
            # Terminology only, and core (or the extensions package) wins on a clash.
            if res["resourceType"] in ("ValueSet", "CodeSystem") and url not in index:
                index[url] = res
                added += 1
        print(f"HL7 Terminology ValueSets/CodeSystems available: {added}")
    if args.cross_version:
        xver = load_source(args.cross_version)
        for url, res in xver.items():
            if res["resourceType"] != "StructureDefinition" or res.get("type") != "Extension" or not XVER_URL.match(url):
                sys.exit(f"--cross-version holds only cross-version extension StructureDefinitions: {url}")
            if url in index:
                sys.exit(f"cross-version extension now defined by a package, drop the local copy: {url}")
            index[url] = res
            diff_only.add(url)
        roots += sorted(xver)
        print(f"cross-version extension roots: {len(xver)}")
    if args.extra_terminology:
        extra = read_roots(args.extra_terminology)
        not_terminology = [u for u in extra if index.get(u, {}).get("resourceType") not in ("ValueSet", "CodeSystem")]
        if not_terminology:
            sys.exit(f"--extra-terminology lists canonicals that are not a known ValueSet/CodeSystem: {not_terminology}")
        roots += extra
        print(f"extra terminology roots: {len(extra)}")
    unknown_roots = [r for r in roots if r not in index]
    if unknown_roots:
        sys.exit(f"roots not found in source: {unknown_roots}")

    urls, missing = closure(index, roots)

    out.mkdir(parents=True, exist_ok=True)
    for old in out.glob("*.json"):
        old.unlink()
    names = []
    taken = set()  # case-insensitive: StructureDefinition-DataType vs -datatype collide on macOS/Windows
    for url in sorted(urls):
        res = dict(index[url])
        res.pop("text", None)
        if url in diff_only:
            res.pop("snapshot", None)
        name = f"{res['resourceType']}-{res['id']}.json"
        n = 2
        while name.lower() in taken:
            name = f"{res['resourceType']}-{res['id']}-{n}.json"
            n += 1
        taken.add(name.lower())
        (out / name).write_text(json.dumps(res, ensure_ascii=False, separators=(",", ":")) + "\n", encoding="utf-8")
        names.append(name)
    (out / "index.txt").write_text("\n".join(names) + "\n", encoding="utf-8")

    by_kind = {}
    for url in urls:
        by_kind[index[url]["resourceType"]] = by_kind.get(index[url]["resourceType"], 0) + 1
    size = sum((out / n).stat().st_size for n in names)
    print(f"wrote {len(names)} resources ({by_kind}), {size / 1e6:.1f} MB, to {out}")
    # External code systems (BCP-47, BCP-13, UCUM, ISO …) are not in the core
    # package; HAPI's CommonCodeSystemsTerminologyService covers them.
    if diff_only:
        print(f"of which differential-only extension-package StructureDefinitions: {len(urls & diff_only)}")
    if missing:
        print(f"not in source (external, expected): {len(missing)}")
        for url in sorted(missing):
            print(f"  {url}")


if __name__ == "__main__":
    main()
