package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Supports automated discovery of OAuth2 endpoints.
 *
 * <p>Canonical URL: {@code http://fhir-registry.smarthealthit.org/StructureDefinition/oauth-uris}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://fhir-registry.smarthealthit.org/StructureDefinition/oauth-uris")
public class OauthUrisExtension extends ExtensionModel {

    /** {@code extension[authorize]} (1..1) — value[x] = {@code uri}. */
    private Authorize authorize;
    /** {@code extension[token]} (1..1) — value[x] = {@code uri}. */
    private Token token;
    /** {@code extension[register]} (0..1) — value[x] = {@code uri}. */
    private Register register;
    /** {@code extension[manage]} (0..1) — value[x] = {@code uri}. */
    private Manage manage;

    /** {@code extension[authorize].value[x]} ({@code uri}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Authorize extends ExtensionModel {
        private String value;
    }

    /** {@code extension[token].value[x]} ({@code uri}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Token extends ExtensionModel {
        private String value;
    }

    /** {@code extension[register].value[x]} ({@code uri}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Register extends ExtensionModel {
        private String value;
    }

    /** {@code extension[manage].value[x]} ({@code uri}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Manage extends ExtensionModel {
        private String value;
    }
}
