package org.helex.forge.datatype;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;
import org.helex.forge.util.Lists;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR CodeableConcept — a value supplied as one or more references to a terminology or
 * ontology, possibly with a text fallback.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#CodeableConcept.
 */
@Getter
@Setter
@Accessors(chain = true)
@ToString
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CodeableConcept")
public class CodeableConcept extends Element {

    private List<Coding> coding;
    private String text;

    public CodeableConcept() {}

    /**
     * Convenience constructor for code — never a JSON creator. Its parameter is named like the
     * {@code coding} property (Forge compiles with {@code -parameters}), so Jackson 3 would otherwise
     * adopt it as an implicit properties creator and pass {@code null} for a text-only concept.
     * JSON goes through the no-arg constructor and the setters.
     */
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    public CodeableConcept(Coding... coding) {
        this.coding = coding == null ? null : Arrays.asList(coding);
    }

    public static CodeableConcept of(Coding... coding) {
        return new CodeableConcept(coding);
    }

    public static CodeableConcept fromCodes(String... codes) {
        return new CodeableConcept()
                .setCoding(Stream.of(codes)
                        .filter(Objects::nonNull)
                        .map(Coding::new)
                        .collect(Collectors.toList()));
    }

    public static CodeableConcept text(String text) {
        return new CodeableConcept().setText(text);
    }

    public CodeableConcept addCoding(Coding c) {
        this.coding = Lists.add(this.coding, c);
        return this;
    }

    /** Return all codes across all codings. */
    @JsonIgnore
    public Stream<String> getCodes() {
        if (coding == null) {
            return Stream.empty();
        }
        return coding.stream().map(Coding::getCode);
    }

    /** Return the first code whose system matches {@code system} (case-insensitive), or {@code null}. */
    public String getCode(String system) {
        if (coding == null || system == null) {
            return null;
        }
        return coding.stream()
                .filter(c -> system.equalsIgnoreCase(c.getSystem()))
                .findFirst()
                .map(Coding::getCode)
                .orElse(null);
    }

    /** Return the first display whose system matches {@code system} (case-insensitive), or {@code null}. */
    public String getDisplay(String system) {
        if (coding == null || system == null) {
            return null;
        }
        return coding.stream()
                .filter(c -> system.equalsIgnoreCase(c.getSystem()))
                .findFirst()
                .map(Coding::getDisplay)
                .orElse(null);
    }

    /** True if any coding matches the given system + code. */
    public boolean hasCoding(String system, String code) {
        if (coding == null) {
            return false;
        }
        return coding.stream().anyMatch(c -> c.isSame(system, code));
    }
}
