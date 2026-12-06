package org.helex.forge.modelgen;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * How a matched SD URL becomes a Java type: which capture groups carry the sub-package and the
 * class name.
 *
 * <p>Separated from the URL pattern itself because the two vary independently. The wearable IG
 * encodes a vendor segment ({@code .../StructureDefinition/apple/HKSample} → sub-package
 * {@code apple}, class {@code HKSample}); an X-Road producer's models are flat
 * ({@code .../StructureDefinition/kirst/RtaSaatmineRequest} → one sub-package for the whole
 * producer, class from group 2); a single-namespace IG may want no sub-package at all.
 *
 * <p>A naming is a pure function of the URL, never of the model's {@code name} field, because the
 * emitter also resolves <em>cross-references</em> through it — and at that point a reference is
 * only a URL string, with no StructureDefinition in hand. The two uses therefore cannot drift. The
 * cost is that the class name has to be derivable from the URL, which is what {@link #dekebabbed()}
 * is for; pair it with a test asserting the derived name equals each model's {@code name}, so a
 * generator cannot silently publish a class under a name the IG does not use.
 */
public interface TypeNaming {

    /** Sub-package under the base package, or {@code ""} for none. */
    String subPackage(Matcher match);

    /** Simple class name. */
    String typeName(Matcher match);

    /**
     * Read both from capture groups.
     *
     * @param subPackageGroup capture group holding the sub-package, or {@code 0} for none
     * @param typeNameGroup   capture group holding the class name
     */
    static TypeNaming fromGroups(int subPackageGroup, int typeNameGroup) {
        if (typeNameGroup < 1) {
            throw new IllegalArgumentException("typeNameGroup must be >= 1, was " + typeNameGroup);
        }
        return new TypeNaming() {
            @Override
            public String subPackage(Matcher match) {
                return subPackageGroup < 1 ? "" : match.group(subPackageGroup);
            }

            @Override
            public String typeName(Matcher match) {
                return match.group(typeNameGroup);
            }
        };
    }

    /** All models in one fixed sub-package, class name from a capture group. */
    static TypeNaming fixedSubPackage(String subPackage, int typeNameGroup) {
        return new TypeNaming() {
            @Override
            public String subPackage(Matcher match) {
                return subPackage;
            }

            @Override
            public String typeName(Matcher match) {
                return match.group(typeNameGroup);
            }
        };
    }

    /**
     * De-kebab the class name this naming derives: {@code tvl-arst-2} becomes {@code TvlArst2}.
     *
     * <p>Needed by every FSH-authored IG, because SUSHI's convention is kebab-case ids — so a
     * logical model's id is never a Java identifier, and a URL that ends in one cannot be used as a
     * class name unchanged. An IG that already publishes PascalCase ids does not need this.
     */
    default TypeNaming dekebabbed() {
        TypeNaming delegate = this;
        return new TypeNaming() {
            @Override
            public String subPackage(Matcher match) {
                return delegate.subPackage(match);
            }

            @Override
            public String typeName(Matcher match) {
                return dekebab(delegate.typeName(match));
            }
        };
    }

    /** {@code tvl-kergem-too-arst-2} → {@code TvlKergemTooArst2}. Empty segments are dropped. */
    static String dekebab(String kebab) {
        StringBuilder out = new StringBuilder(kebab.length());
        for (String part : kebab.split("-")) {
            if (part.isEmpty()) continue;
            out.append(Character.toUpperCase(part.charAt(0))).append(part, 1, part.length());
        }
        return out.toString();
    }

    Pattern ROUTE_TARGET = Pattern.compile("(?:([a-z][a-z0-9]*(?:\\.[a-z][a-z0-9]*)*)\\.)?([A-Z][A-Za-z0-9]*)");

    /**
     * Send named types to a different sub-package and/or class name.
     *
     * <p>This is how a generated layer meets hand-written classes that already model some of the
     * same schema types. The emitter preserves any target file that lacks its {@code @Generated}
     * marker, so routing a model onto a hand-written class makes the hand-written one win and
     * reports it as preserved — while every generated cross-reference still points at it, since
     * references resolve through this same naming.
     *
     * <p>Keys are the names this naming <em>already</em> produces, so chain this after
     * {@link #dekebabbed()}, not before. Values are {@code "sub.package.ClassName"}, or a bare
     * {@code "ClassName"} to rename within the same sub-package. Renaming matters as much as
     * re-homing: a hand-written class may model the same schema type under a different name (KIRST
     * declares {@code veadLoeteluType}, which this repo has always called {@code Vead}), and a
     * router that could only change the package would emit a second class for the one type — the
     * exact duplication it exists to prevent.
     *
     * <p>Malformed targets throw here, at construction. A wrong-but-well-formed target cannot be
     * detected here, so assert the emitted file set in the generator's test rather than trusting
     * this map by reading it.
     */
    default TypeNaming routing(Map<String, String> targets) {
        TypeNaming delegate = this;
        Map<String, String> toPackage = new LinkedHashMap<>();
        Map<String, String> toName = new LinkedHashMap<>();
        targets.forEach((from, to) -> {
            Matcher m = ROUTE_TARGET.matcher(to);
            if (!m.matches()) {
                throw new IllegalArgumentException("route target for " + from
                        + " must be \"sub.package.ClassName\" or \"ClassName\", was \"" + to + "\"");
            }
            if (m.group(1) != null) toPackage.put(from, m.group(1));
            toName.put(from, m.group(2));
        });
        return new TypeNaming() {
            @Override
            public String subPackage(Matcher match) {
                String derived = delegate.typeName(match);
                String routed = toPackage.get(derived);
                return routed != null ? routed : delegate.subPackage(match);
            }

            @Override
            public String typeName(Matcher match) {
                String derived = delegate.typeName(match);
                return toName.getOrDefault(derived, derived);
            }
        };
    }
}
