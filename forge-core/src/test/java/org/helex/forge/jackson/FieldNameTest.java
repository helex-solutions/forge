package org.helex.forge.jackson;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

/**
 * An element named one lower-case letter and then an upper-case one ({@code fScore}) is read and
 * written under that name, once: Lombok's getter {@code getFScore} alone would give Jackson the
 * property {@code FScore}.
 */
class FieldNameTest {

    @Test
    void anElementNamedLikeFScoreKeepsItsName() {
        String json = "{\"resourceType\":\"MolecularSequence\",\"id\":\"m1\",\"type\":\"dna\","
                + "\"quality\":[{\"type\":\"snp\",\"fScore\":0.545551}]}";

        String written =
                ForgeMapper.writeResource(ForgeMapper.readResource(json, org.helex.forge.registry.FhirVersion.R4));

        assertThat(written)
                .contains("\"fScore\":0.545551")
                .doesNotContain("FScore")
                .doesNotContain("fscore");
    }
}
