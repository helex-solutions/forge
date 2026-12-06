package org.helex.forge.modelgen;

import com.squareup.javapoet.ArrayTypeName;
import com.squareup.javapoet.ClassName;
import com.squareup.javapoet.ParameterizedTypeName;
import com.squareup.javapoet.TypeName;
import java.util.Set;
import java.util.TreeSet;

/**
 * Collects imports and renders type references for a hand-built source file.
 *
 * <p>JavaPoet would normally do this, but JavaPoet 1.13 — the last release, archived — has no
 * {@code TypeSpec.recordBuilder}: {@code classBuilder}, {@code interfaceBuilder},
 * {@code enumBuilder} and {@code annotationBuilder} are all it offers. Emitting records therefore
 * means writing source text, and writing source text means resolving simple names and imports by
 * hand. This class is that, and nothing more.
 */
final class SourceNames {

    private final String packageName;
    private final String ownTopLevelType;
    private final Set<String> declared;
    private final Set<String> imports = new TreeSet<>();

    SourceNames(String packageName, String ownTopLevelType) {
        this(packageName, ownTopLevelType, Set.of());
    }

    /**
     * @param declared every simple name the file itself declares (its top-level type and each
     *     nested record). A schema can name an element after a JDK type -- rets's
     *     {@code ravimvormidResponse} has an inline {@code <list>} -- and the nested record it
     *     becomes ({@code List}) then shadows the import for the rest of the file, so
     *     {@code List<String>} resolves to the record and javac reports "type List does not take
     *     parameters". A foreign type whose simple name is declared here is therefore written
     *     fully qualified and never imported; every other reference keeps its simple name.
     */
    SourceNames(String packageName, String ownTopLevelType, Set<String> declared) {
        this.packageName = packageName;
        this.ownTopLevelType = ownTopLevelType;
        this.declared = Set.copyOf(declared);
    }

    /** Render {@code type}, registering whatever imports that needs. */
    String ref(TypeName type) {
        if (type instanceof ParameterizedTypeName p) {
            StringBuilder sb = new StringBuilder(ref(p.rawType)).append('<');
            for (int i = 0; i < p.typeArguments.size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(ref(p.typeArguments.get(i)));
            }
            return sb.append('>').toString();
        }
        if (type instanceof ArrayTypeName a) {
            return ref(a.componentType) + "[]";
        }
        if (type instanceof ClassName c) {
            return refClass(c);
        }
        return type.toString();
    }

    /** Register an import for {@code type} without rendering it. */
    void use(ClassName type) {
        refClass(type);
    }

    private String refClass(ClassName c) {
        ClassName top = c.topLevelClassName();
        // A type nested in the file's own top-level type is in scope under its simple name,
        // which is how the hand-written X-Road records refer to their nested wrappers.
        if (top.simpleName().equals(ownTopLevelType) && top.packageName().equals(packageName)) {
            return c.simpleName();
        }
        if (declared.contains(top.simpleName())) {
            return c.canonicalName();
        }
        if (!"java.lang".equals(top.packageName()) && !top.packageName().equals(packageName)) {
            imports.add(top.packageName() + "." + top.simpleName());
        }
        return c.simpleNames().size() == 1 ? c.simpleName() : String.join(".", c.simpleNames());
    }

    /** The collected imports, sorted — the order spotless/palantir expects. */
    Set<String> imports() {
        return imports;
    }
}
