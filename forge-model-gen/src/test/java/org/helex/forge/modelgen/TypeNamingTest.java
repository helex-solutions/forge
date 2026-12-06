package org.helex.forge.modelgen;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;

/**
 * Deriving a Java type from a kebab-case FSH id, and re-homing the few models a hand-written class
 * already covers.
 *
 * <p>The routing cases are the load-bearing ones, and the reason is a near miss: of 32 KIRST data
 * types converted from the WSDL, three were already hand-written in
 * {@code org.helex.forge.xroad.kirst.common}, and only two of those three shared the generated
 * name. The third declares {@code veadLoeteluType} — which this repo has always called
 * {@code Vead} — so a check that compared class names reported two collisions and waved the third
 * through, leaving two Java classes for one schema type. Hence {@link #routesAcrossBothPackageAndName}:
 * a router that could only change the package would still emit the duplicate it exists to prevent.
 */
class TypeNamingTest {

    private static final Pattern URL =
            Pattern.compile("^https://helex\\.org/fhir/ixe/StructureDefinition/(kirst)-(.+)$");

    /** The naming the KIRST wire run uses: one sub-package, de-kebabbed, three types re-homed. */
    private static final TypeNaming KIRST = TypeNaming.fixedSubPackage("tvl", 2)
            .dekebabbed()
            .routing(Map.of(
                    "IsikLiht", "common.IsikLiht",
                    "JurIsikLiht", "common.JurIsikLiht",
                    "VeaElement", "common.VeaElement",
                    "VeadLoetelu", "common.Vead"));

    private static Matcher match(String id) {
        Matcher m = URL.matcher("https://helex.org/fhir/ixe/StructureDefinition/" + id);
        assertThat(m.matches())
                .as("fixture id %s must match the run's URL pattern", id)
                .isTrue();
        return m;
    }

    @Test
    void dekebabsRealIds() {
        assertThat(TypeNaming.dekebab("tvl-arst-2")).isEqualTo("TvlArst2");
        assertThat(TypeNaming.dekebab("tvl-kergem-too-arst-2")).isEqualTo("TvlKergemTooArst2");
        assertThat(TypeNaming.dekebab("tvl-loetelu-2-request")).isEqualTo("TvlLoetelu2Request");
        assertThat(TypeNaming.dekebab("vea-element")).isEqualTo("VeaElement");
        assertThat(TypeNaming.dekebab("tv-periood")).isEqualTo("TvPeriood");
    }

    /** An already-PascalCase segment survives, so one naming serves both id conventions. */
    @Test
    void dekebabLeavesASingleSegmentAlone() {
        assertThat(TypeNaming.dekebab("HKSample")).isEqualTo("HKSample");
    }

    @Test
    void leavesUnroutedTypesInTheRunsSubPackage() {
        Matcher m = match("kirst-tvl-arst-2");
        assertThat(KIRST.subPackage(m)).isEqualTo("tvl");
        assertThat(KIRST.typeName(m)).isEqualTo("TvlArst2");
    }

    @Test
    void routesAHandWrittenTypeToItsOwnPackage() {
        Matcher m = match("kirst-isik-liht");
        assertThat(KIRST.subPackage(m)).isEqualTo("common");
        assertThat(KIRST.typeName(m)).isEqualTo("IsikLiht");
    }

    /** The case a package-only router drops: same schema type, different hand-written name. */
    @Test
    void routesAcrossBothPackageAndName() {
        Matcher m = match("kirst-vead-loetelu");
        assertThat(KIRST.subPackage(m)).isEqualTo("common");
        assertThat(KIRST.typeName(m)).isEqualTo("Vead");
    }

    @Test
    void renamesWithinTheSameSubPackageWhenNoPackageIsGiven() {
        TypeNaming naming =
                TypeNaming.fixedSubPackage("tvl", 2).dekebabbed().routing(Map.of("TvlArst2", "TvlDoctorList"));
        Matcher m = match("kirst-tvl-arst-2");
        assertThat(naming.subPackage(m)).isEqualTo("tvl");
        assertThat(naming.typeName(m)).isEqualTo("TvlDoctorList");
    }

    /**
     * Routing keys are the names the naming already produces, so a key written in the id's own
     * kebab spelling never fires. Asserted rather than only documented: a route that silently does
     * nothing leaves the duplicate class in place and the build still green.
     */
    @Test
    void routingKeysAreDerivedNamesNotIds() {
        TypeNaming naming =
                TypeNaming.fixedSubPackage("tvl", 2).dekebabbed().routing(Map.of("vead-loetelu", "common.Vead"));
        assertThat(naming.typeName(match("kirst-vead-loetelu"))).isEqualTo("VeadLoetelu");
        assertThat(naming.subPackage(match("kirst-vead-loetelu"))).isEqualTo("tvl");
    }

    @Test
    void rejectsAMalformedRouteTargetNamingTheKey() {
        assertThatThrownBy(() -> TypeNaming.fixedSubPackage("tvl", 2).routing(Map.of("VeadLoetelu", "common.vead")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("VeadLoetelu")
                .hasMessageContaining("common.vead");
    }

    @Test
    void rejectsARouteTargetWithAnUpperCasePackageSegment() {
        assertThatThrownBy(() -> TypeNaming.fixedSubPackage("tvl", 2).routing(Map.of("VeadLoetelu", "Common.Vead")))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
