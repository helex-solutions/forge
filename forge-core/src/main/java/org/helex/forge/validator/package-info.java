/**
 * Forge phase-1 validator: {@link org.helex.forge.validator.ForgeValidator} walks an object graph
 * and applies the annotations and descriptors of {@code org.helex.forge.validation}.
 *
 * <p>The validator lives apart from those annotations because it reads the {@code ForgeRegistry}:
 * the annotations and types ship in {@code forge-model}, the validator in {@code forge-core}, and
 * no package is split across the two jars.
 */
package org.helex.forge.validator;
