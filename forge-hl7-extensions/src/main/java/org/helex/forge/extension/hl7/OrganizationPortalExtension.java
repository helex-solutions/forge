package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Organization-level portal information.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/organization-portal}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/organization-portal")
public class OrganizationPortalExtension extends ExtensionModel {

    /** {@code extension[portalName]} (0..1) — value[x] = {@code string}. */
    private PortalName portalName;
    /** {@code extension[portalDescription]} (0..1) — value[x] = {@code markdown}. */
    private PortalDescription portalDescription;
    /** {@code extension[portalUrl]} (0..1) — value[x] = {@code url}. */
    private PortalUrl portalUrl;
    /** {@code extension[portalLogo]} (0..*) — value[x] = {@code url}. */
    private PortalLogo portalLogo;
    /** {@code extension[portalLogoLicenseType]} (0..*) — value[x] = {@code Coding}. */
    private PortalLogoLicenseType portalLogoLicenseType;
    /** {@code extension[portalLogoLicense]} (0..*) — value[x] = {@code url}. */
    private PortalLogoLicense portalLogoLicense;
    /** {@code extension[portalEndpoint]} (0..*) — value[x] = {@code Reference}. */
    private PortalEndpoint portalEndpoint;

    /** {@code extension[portalName].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class PortalName extends ExtensionModel {
        private String value;
    }

    /** {@code extension[portalDescription].value[x]} ({@code markdown}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class PortalDescription extends ExtensionModel {
        private String value;
    }

    /** {@code extension[portalUrl].value[x]} ({@code url}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class PortalUrl extends ExtensionModel {
        private String value;
    }

    /** {@code extension[portalLogo].value[x]} ({@code url}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class PortalLogo extends ExtensionModel {
        private String value;
    }

    /** {@code extension[portalLogoLicenseType].value[x]} ({@code Coding}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class PortalLogoLicenseType extends ExtensionModel {
        private Coding value;
    }

    /** {@code extension[portalLogoLicense].value[x]} ({@code url}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class PortalLogoLicense extends ExtensionModel {
        private String value;
    }

    /** {@code extension[portalEndpoint].value[x]} ({@code Reference}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class PortalEndpoint extends ExtensionModel {
        private Reference value;
    }
}
