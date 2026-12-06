package org.helex.forge.modelgen;

import com.squareup.javapoet.ClassName;
import com.squareup.javapoet.TypeName;
import java.util.List;
import tools.jackson.databind.JsonNode;

/**
 * A logical {@code StructureDefinition} resolved against one generation run: the target Java type,
 * its superclass, and its elements in SD order.
 *
 * @param type        the class to emit
 * @param sdName      {@code StructureDefinition.name} — also the root of every element path
 * @param url         {@code StructureDefinition.url}, recorded on the emitted type
 * @param isAbstract  {@code StructureDefinition.abstract}
 * @param superClass  resolved parent: another model in the run, or the configured fallback
 * @param extendsPeer true when {@code superClass} is another logical model from this run rather
 *                    than the fallback base type
 * @param fields      elements in SD order
 * @param root        the parsed SD, for readers that need more than the above (wire extensions)
 * @param doc         the SD's {@code title} / {@code description} as unrendered markdown, or
 *                    {@code null} when the SD carries neither
 */
public record LogicalModel(
        ClassName type,
        String sdName,
        String url,
        boolean isAbstract,
        TypeName superClass,
        boolean extendsPeer,
        List<ModelField> fields,
        JsonNode root,
        String doc) {

    /** {@code <sub-package>/<Name>}, for log lines. */
    public String label() {
        String pkg = type.packageName();
        int dot = pkg.lastIndexOf('.');
        return (dot < 0 ? pkg : pkg.substring(dot + 1)) + "/" + type.simpleName();
    }
}
