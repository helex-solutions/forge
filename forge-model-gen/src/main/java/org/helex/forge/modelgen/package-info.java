/**
 * The reusable emitter for FHIR logical models: {@code StructureDefinition} with
 * {@code kind = logical} in, Java types out.
 *
 * <p>Entry point is {@link org.helex.forge.modelgen.LogicalModelEmitter}, configured with a
 * {@link org.helex.forge.modelgen.LogicalModelSpec}. Two carriers are available —
 * {@link org.helex.forge.modelgen.ModelStyle#LOMBOK_POJO} (what {@code forge-wearable} emits) and
 * {@link org.helex.forge.modelgen.ModelStyle#WIRE_RECORD} (records with Jackson XML annotations,
 * for logical models that describe an XML structure on the wire).
 *
 * <p>This module is a build-time tool. Nothing in a published model jar may need it at run time:
 * a consumer wires it into a maintainer-only Gradle task, as
 * {@code :forge-wearable:generateModels} does.
 *
 * <p>It is deliberately <em>not</em> part of {@code forge-gen}. That generator emits resources and
 * only resources — every complex type in Forge is hand-written, and
 * {@code ForgeGenerator} skips a non-resource SD as a documented invariant. Relaxing it to admit
 * logical models would put two unrelated contracts in one pipeline.
 */
package org.helex.forge.modelgen;
