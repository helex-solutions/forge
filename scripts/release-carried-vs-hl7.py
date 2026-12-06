#!/usr/bin/env python3
"""How many of the cross-version extensions Forge's converters write are ones HL7 defines.

Reads docs/corpus/round-trip-carried.tsv (written by ./gradlew :forge-core:roundTripCorpus) and the
extension definitions of HL7's two cross-version packages in the FHIR package cache
(hl7.fhir.uv.xver-r4.r5#0.1.0 and hl7.fhir.uv.xver-r5.r4#0.1.0). An element carried from R4 into
R5 is the extension http://hl7.org/fhir/4.0/StructureDefinition/extension-{path}; the script says
for how many distinct elements, and how many times over the examples, that URL is defined by the
package.

It reads only and downloads nothing.

  scripts/release-carried-vs-hl7.py [--packages ~/.fhir/packages]
"""
import argparse
import collections
import glob
import json
import os

PACKAGES = {
    "r4-r5-r4": ("hl7.fhir.uv.xver-r4.r5#0.1.0", "http://hl7.org/fhir/4.0/StructureDefinition/extension-"),
    "r5-r4-r5": ("hl7.fhir.uv.xver-r5.r4#0.1.0", "http://hl7.org/fhir/5.0/StructureDefinition/extension-"),
}


def main():
    parser = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    parser.add_argument("--packages", default=os.path.expanduser("~/.fhir/packages"))
    parser.add_argument("--carried", default="docs/corpus/round-trip-carried.tsv")
    args = parser.parse_args()
    defined = {}
    for direction, (package, base) in PACKAGES.items():
        folder = os.path.join(args.packages, package, "package")
        if not os.path.isdir(folder):
            raise SystemExit("not in the package cache: " + package)
        urls = set()
        for file in glob.glob(os.path.join(folder, "StructureDefinition-*.json")):
            with open(file, encoding="utf-8") as handle:
                url = json.load(handle).get("url", "")
            if url.startswith(base):
                urls.add(url[len(base):])
        defined[direction] = urls
    elements = collections.Counter()
    examples = collections.Counter()
    seen = set()
    with open(args.carried, encoding="utf-8") as handle:
        for line in handle:
            cell = line.rstrip("\n").split("\t")
            if line.startswith("#") or len(cell) < 5 or cell[2] not in ("carried", "approximated"):
                continue
            direction, element, count = cell[0], cell[3], int(cell[4])
            # An extension's own value of a type the other release has not is not an element of a resource.
            if element.startswith("Extension."):
                continue
            known = element in defined[direction]
            # An element is counted once, whatever the types its examples are of
            # (ElementDefinition.constraint.xpath is in a StructureDefinition and in a Bundle of them).
            if (direction, element) not in seen:
                seen.add((direction, element))
                elements[(direction, known)] += 1
            examples[(direction, known)] += count
    for direction in PACKAGES:
        total = elements[(direction, True)] + elements[(direction, False)]
        print(
            "%s: %d of %d carried elements have an extension HL7 defines (%s); counted per example, %d of %d"
            % (
                direction,
                elements[(direction, True)],
                total,
                PACKAGES[direction][0],
                examples[(direction, True)],
                examples[(direction, True)] + examples[(direction, False)],
            )
        )


if __name__ == "__main__":
    main()
