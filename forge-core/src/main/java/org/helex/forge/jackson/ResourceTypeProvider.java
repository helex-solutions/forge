package org.helex.forge.jackson;

import java.util.Map;
import org.helex.forge.resource.Resource;

/**
 * Names resources that live outside {@code org.helex.forge.resource}: the resource-like logical
 * models of a Forge model jar (the exchange message models of {@code forge-ee}, which travel as entries
 * of a FHIR message {@code Bundle}). Found with {@link java.util.ServiceLoader}; a jar declares its
 * provider in {@code META-INF/services/org.helex.forge.jackson.ResourceTypeProvider}.
 *
 * <p>A FHIR resource of {@code org.helex.forge.resource} always wins: a provider cannot claim the
 * name of a resource Forge models, and two providers cannot claim one name.
 */
public interface ResourceTypeProvider {

    /** {@code resourceType} → the class instances of it are read into and written from. */
    Map<String, Class<? extends Resource>> resourceTypes();
}
