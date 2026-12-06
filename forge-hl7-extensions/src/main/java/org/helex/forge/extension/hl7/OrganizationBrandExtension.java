package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Coding;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Organization-level Brand information.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/organization-brand}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/organization-brand")
public class OrganizationBrandExtension extends ExtensionModel {

    /** {@code extension[brandLogo]} (0..*) — value[x] = {@code url}. */
    private BrandLogo brandLogo;
    /** {@code extension[brandLogoLicenseType]} (0..*) — value[x] = {@code Coding}. */
    private BrandLogoLicenseType brandLogoLicenseType;
    /** {@code extension[brandLogoLicense]} (0..*) — value[x] = {@code url}. */
    private BrandLogoLicense brandLogoLicense;
    /** {@code extension[brandBundle]} (0..*) — value[x] = {@code url}. */
    private BrandBundle brandBundle;

    /** {@code extension[brandLogo].value[x]} ({@code url}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class BrandLogo extends ExtensionModel {
        private String value;
    }

    /** {@code extension[brandLogoLicenseType].value[x]} ({@code Coding}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class BrandLogoLicenseType extends ExtensionModel {
        private Coding value;
    }

    /** {@code extension[brandLogoLicense].value[x]} ({@code url}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class BrandLogoLicense extends ExtensionModel {
        private String value;
    }

    /** {@code extension[brandBundle].value[x]} ({@code url}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class BrandBundle extends ExtensionModel {
        private String value;
    }
}
