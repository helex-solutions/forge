#!/usr/bin/env python3
"""Compare the shape of every type two FHIR releases share.

  scripts/release-shape-diff.py [--from DIR] [--to DIR] [--kind resource|complex-type] [TYPE ...]

DIR is the `package` folder of a FHIR core package; the defaults are the two the FHIR package
cache holds, ~/.fhir/packages/hl7.fhir.r4.core#4.0.1/package and hl7.fhir.r5.core#5.0.0/package.
Nothing is downloaded.

The shape of a type is its elements as JSON carries them: the path, the type codes the element
allows and whether it repeats. Per type the script says which of four cases it is:

  same      every element is in both releases with the same types and the same repetition
  subset    the first release's elements are all in the second, unchanged; the second adds some
  superset  the reverse
  differs   an element only the first has, beside one only the second has, or one whose types or
            repetition changed

With TYPE arguments it prints those types element by element (- only in the first, + only in the
second, ~ changed); without, one line per type and the totals. docs/release-conversion.md quotes its output.
"""
import argparse
import json
import os
import sys

HOME = os.path.expanduser("~/.fhir/packages")


def shapes(folder, kind):
    """{type name: {element path below the type: (type codes, repeats)}} for one release."""
    out = {}
    for name in sorted(os.listdir(folder)):
        if not (name.startswith("StructureDefinition-") and name.endswith(".json")):
            continue
        with open(os.path.join(folder, name), encoding="utf-8") as f:
            sd = json.load(f)
        if sd.get("kind") != kind or sd.get("derivation") == "constraint" or sd.get("abstract"):
            continue
        root = sd["type"]
        elements = {}
        for row in sd.get("snapshot", {}).get("element", []):
            path = row["path"]
            if path == root or row.get("max") == "0":
                continue
            last = path.rsplit(".", 1)[-1]
            if last in ("id", "extension", "modifierExtension"):
                continue
            codes = tuple(sorted(t.get("code", "") for t in row.get("type", [])))
            if not codes and "contentReference" in row:
                codes = ("@" + row["contentReference"].lstrip("#"),)
            elements[path[len(root) + 1:]] = (codes, row.get("max") not in ("0", "1"))
        out[root] = elements
    return out


def compare(a, b):
    only_a = sorted(p for p in a if p not in b)
    only_b = sorted(p for p in b if p not in a)
    changed = sorted(p for p in a if p in b and a[p] != b[p])
    if not only_a and not only_b and not changed:
        case = "same"
    elif not only_a and not changed:
        case = "subset"
    elif not only_b and not changed:
        case = "superset"
    else:
        case = "differs"
    return case, only_a, only_b, changed


def show(shape):
    codes, repeats = shape
    return "|".join(codes) + (" *" if repeats else "")


def main():
    parser = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    parser.add_argument("--from", dest="first", default=os.path.join(HOME, "hl7.fhir.r4.core#4.0.1", "package"))
    parser.add_argument("--to", dest="second", default=os.path.join(HOME, "hl7.fhir.r5.core#5.0.0", "package"))
    parser.add_argument("--kind", default="resource", choices=["resource", "complex-type"])
    parser.add_argument("types", nargs="*")
    args = parser.parse_args()
    for folder in (args.first, args.second):
        if not os.path.isdir(folder):
            sys.exit("no such package folder: " + folder)

    first, second = shapes(args.first, args.kind), shapes(args.second, args.kind)
    if args.types:
        for name in args.types:
            if name not in first or name not in second:
                print(f"{name}: in {'the first only' if name in first else 'the second only' if name in second else 'neither'}")
                continue
            case, only_a, only_b, changed = compare(first[name], second[name])
            print(f"{name}: {case}")
            top = sorted({p.split(".")[0] for p in first[name]})
            touched = {p.split(".")[0] for p in only_a + only_b + changed}
            print(f"  = {len(top) - len(touched & set(top))} of the first release's {len(top)} top-level elements"
                  " are in the second unchanged, with everything below them")
            for p in only_a:
                print(f"  - {p}  ({show(first[name][p])})")
            for p in only_b:
                print(f"  + {p}  ({show(second[name][p])})")
            for p in changed:
                print(f"  ~ {p}  ({show(first[name][p])} -> {show(second[name][p])})")
        return

    totals = {"same": 0, "subset": 0, "superset": 0, "differs": 0}
    shared = sorted(set(first) & set(second))
    for name in shared:
        case, only_a, only_b, changed = compare(first[name], second[name])
        totals[case] += 1
        print(f"{name}\t{case}\t-{len(only_a)}\t+{len(only_b)}\t~{len(changed)}")
    print()
    print(f"{args.kind}: {len(first)} in the first release, {len(second)} in the second, {len(shared)} in both")
    print("only in the first: " + ", ".join(sorted(set(first) - set(second))))
    print("only in the second: " + ", ".join(sorted(set(second) - set(first))))
    print("of those in both: " + ", ".join(f"{count} {case}" for case, count in totals.items()))


if __name__ == "__main__":
    main()
