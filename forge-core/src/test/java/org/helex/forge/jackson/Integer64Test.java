package org.helex.forge.jackson;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.registry.FhirVersion;
import org.helex.forge.resource.Patient;
import org.helex.forge.resource.Resource;
import org.junit.jupiter.api.Test;

/**
 * An {@code integer64} is a JSON string in R5's wire form and a number everywhere else: in an R4
 * resource, whose {@code Attachment.size} is an {@code unsignedInt}, and in {@code toJson}, the
 * stored form. Both are read.
 */
class Integer64Test {

    private static Patient withPhoto(Patient patient) {
        patient.setPhoto(
                List.of(new Attachment().setUrl("http://example.org/p.png").setSize(9007199254740993L)));
        return patient;
    }

    @Test
    void anR5ResourceIsWrittenWithTheText() {
        assertThat(ForgeMapper.writeResource(withPhoto(new Patient.R5()))).contains("\"size\":\"9007199254740993\"");
    }

    @Test
    void anR4ResourceAndTheStoredFormAreWrittenWithTheNumber() {
        assertThat(ForgeMapper.writeResource(withPhoto(new Patient.R4()))).contains("\"size\":9007199254740993");
        assertThat(ForgeMapper.toJson(withPhoto(new Patient.R5()))).contains("\"size\":9007199254740993");
    }

    /** A consumer's own subclass of an R4 class is R4 too. */
    static class OwnPatient extends Patient.R4 {}

    @Test
    void aSubclassOfAnR4ClassIsWrittenAsR4() {
        assertThat(ForgeMapper.writeResource(withPhoto(new OwnPatient()))).contains("\"size\":9007199254740993");
    }

    @Test
    void bothFormsAreRead() {
        for (String size : List.of("\"12\"", "12")) {
            Resource read = ForgeMapper.readResource(
                    "{\"resourceType\":\"Patient\",\"photo\":[{\"size\":" + size + "}]}", FhirVersion.R5);

            assertThat(((Patient.R5) read).getPhoto().get(0).getSize()).isEqualTo(12L);
        }
    }
}
