package org.helex.forge.datatype;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Coding — a reference to a code defined by a terminology system.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#Coding.
 */
@Getter
@Setter
@Accessors(chain = true)
@ToString
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Coding")
public class Coding extends Element {

    private String system;
    private String version;
    private String code;
    private String display;
    private Boolean userSelected;

    public Coding() {}

    public Coding(String code) {
        this.code = code;
    }

    public Coding(String system, String code) {
        this.system = system;
        this.code = code;
    }

    public Coding(String system, String code, String display) {
        this.system = system;
        this.code = code;
        this.display = display;
    }

    public static Coding of(String system, String code) {
        return new Coding(system, code);
    }

    public static Coding of(String system, String code, String display) {
        return new Coding(system, code, display);
    }

    /** Value-level equality on system + code. */
    @JsonIgnore
    public boolean isSame(Coding other) {
        return other != null && isSame(other.system, other.code);
    }

    @JsonIgnore
    public boolean isSame(String system, String code) {
        return Objects.equals(system, this.system) && Objects.equals(code, this.code);
    }
}
