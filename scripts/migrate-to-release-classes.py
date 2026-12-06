#!/usr/bin/env python3
"""Rewrite code that uses Forge's resource classes for the classes of 1.1.0: name the R5 class.

    migrate-to-release-classes.py <forge resource source dir> <java file or dir>...

Before 1.1.0 a type's own class was the R5 shape (`new Observation()`); now it is abstract and holds
what every release shares, and `Observation.R5` is R5's. Code that builds or reads an R5 resource
names R5's class. This rewrites, in code only (not in strings or comments):

- `new Observation()` → `new Observation.R5()`;
- a declaration, parameter, cast or type argument of a type with release classes → its R5 class
  (`Observation obs =` → `Observation.R5 obs =`, `(Observation)` → `(Observation.R5)`);
- a backbone the abstract class does not have, or has only as an abstract class
  (`Observation.Component`) → R5's (`Observation.R5.Component`), in a `new` and in a type.

It does not rewrite `Observation.class`, `instanceof Observation`, or the type of something only
read through what every release shares: those stay as they are and compile. What it rewrites more
than needed still compiles; review the diff, and keep a release-neutral type where the code is
meant for any release.
"""
import os
import re
import sys


def types_of(src):
    """type -> (base backbone classes: name -> abstract?, R5 backbone class names) for each type
    whose class is abstract and nests an R5 class."""
    out = {}
    for f in os.listdir(src):
        if not f.endswith(".java"):
            continue
        text = open(os.path.join(src, f), encoding="utf-8").read()
        t = f[:-5]
        if not re.search(r"^public abstract class %s\b" % t, text, re.M):
            continue
        if not re.search(r"^    public static class R5 extends %s\b" % t, text, re.M):
            continue
        base = {}
        for m in re.finditer(r"^    public (abstract )?static class (\w+)", text, re.M):
            if m.group(2) not in ("R4", "R5", "R6"):
                base[m.group(2)] = bool(m.group(1))
        r5_start = re.search(r"^    public static class R5 extends", text, re.M).start()
        r5_end = re.search(r"^    public static class R6 extends|^}", text[r5_start + 1:], re.M)
        r5_text = text[r5_start: r5_start + 1 + (r5_end.start() if r5_end else len(text))]
        r5 = set(re.findall(r"^        public static class (\w+)", r5_text, re.M))
        out[t] = (base, r5)
    return out


def forge_names(text, types):
    """The types a file takes from Forge: imported (by name or with the package), or used from inside
    the package, and not a class the file declares itself (a converter's own Slot is not the
    resource)."""
    own = set(re.findall(r"\b(?:class|record|interface|enum)\s+(\w+)", text))
    if re.search(r"^package org\.helex\.forge\.resource;", text, re.M) or \
            re.search(r"^import org\.helex\.forge\.resource\.\*;", text, re.M):
        named = set(types)
    else:
        named = set(re.findall(r"^import org\.helex\.forge\.resource\.(\w+);", text, re.M)) | \
            set(re.findall(r"\borg\.helex\.forge\.resource\.([A-Z]\w*)\b", text))
    return {t: types[t] for t in named - own if t in types}


def rewrite(code, types):
    # Fully qualified names are names too.
    for t in types:
        code = re.sub(r"\borg\.helex\.forge\.resource\.%s\b" % t, t, code)
    for t, (base, r5) in types.items():
        if not re.search(r"\b%s\b" % t, code):
            continue
        # A backbone the base lacks or holds only abstractly: R5's.
        for n in r5:
            if n not in base or base[n]:
                # Not in a bound or a superclass: `? extends Patient.Contact` means any release's.
                code = re.sub(r"(?<!extends )\b%s\.%s\b" % (t, n), "%s.R5.%s" % (t, n), code)
        code = re.sub(r"\bnew %s\(\)" % t, "new %s.R5()" % t, code)
        # Declarations and parameters: `Observation obs` (then = ; , or )).
        code = re.sub(r"(?<![\w.])%s(?=\s+[a-z_]\w*\s*(=|;|,|\)|:))" % t, "%s.R5" % t, code)
        # Casts and type arguments.
        code = re.sub(r"(\(\s*)%s(\s*\))" % t, r"\g<1>%s.R5\2" % t, code)
        code = re.sub(r"([<,]\s*)(?<!extends )%s(\s*[>,])" % t, r"\g<1>%s.R5\2" % t, code)
        # Return types: `public static Observation make(`.
        code = re.sub(r"(\b(?:public|private|protected|static)\s+(?:static\s+)?(?:final\s+)?)%s(\s+\w+\s*\()" % t,
                      r"\g<1>%s.R5\2" % t, code)
        # A read declared as R5's class reads R5's class: `Patient.R5 p = fromJson(json, Patient.class)`.
        code = re.sub(r"(%s\.R5\s+\w+\s*=[^;]*?)\b%s\.class\b" % (t, t), r"\g<1>%s.R5.class" % t, code)
    return code


def migrate(path, all_types):
    text = open(path, encoding="utf-8").read()
    types = forge_names(text, all_types)
    # A type whose simple name the file imports from elsewhere (a CDA Encounter beside the resource)
    # is written qualified there and left to the reader: rewriting it would change what it names.
    clash = {t for t in types if re.search(r"^import (?!org\.helex\.forge\.resource\.)[\w.]+\.%s;" % t, text, re.M)}
    types = {t: v for t, v in types.items() if t not in clash}
    if not types:
        return False
    out = []
    # Code only: strings and comments are passed through.
    pos = 0
    token = re.compile(r'"""[\s\S]*?"""|"(?:\\.|[^"\\\n])*"|//[^\n]*|/\*[\s\S]*?\*/|^import [^\n]*', re.M)
    for m in token.finditer(text):
        out.append(rewrite(text[pos:m.start()], types))
        out.append(m.group(0))
        pos = m.end()
    out.append(rewrite(text[pos:], types))
    new = "".join(out).replace(".R5.R5", ".R5")
    # A name that was written qualified is now plain: import it, unless another import has that name.
    for t in types:
        qualified = re.search(r"\borg\.helex\.forge\.resource\.%s\b" % t, text)
        imported = re.search(r"^import [\w.]+\.%s;" % t, new, re.M)
        if qualified and not imported and re.search(r"\b%s\b" % t, new) and \
                not re.search(r"^package org\.helex\.forge\.resource;", new, re.M):
            new = re.sub(r"^(import [^\n]+;\n)(?![\s\S]*^import )", r"\1import org.helex.forge.resource.%s;\n" % t,
                         new, count=1, flags=re.M)
    # The read of an R5 declaration names R5's class, across a statement's string literals too.
    for t in types:
        new = re.sub(r"(%s\.R5\s+\w+\s*=[^;]*?)\b%s\.class\b" % (t, t), r"\g<1>%s.R5.class" % t, new)
    if new != text:
        open(path, "w", encoding="utf-8").write(new)
        return True
    return False


def main():
    src = sys.argv[1]
    types = types_of(src)
    files = []
    for arg in sys.argv[2:]:
        if os.path.isdir(arg):
            for root, _, names in os.walk(arg):
                files += [os.path.join(root, n) for n in names if n.endswith(".java")]
        else:
            files.append(arg)
    changed = [f for f in files if migrate(f, types)]
    print(f"{len(types)} types with release classes; {len(changed)} of {len(files)} files rewritten")
    for f in changed:
        print("  " + f)


if __name__ == "__main__":
    main()
