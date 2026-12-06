package org.helex.forge.extension.hl7;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A comment containing additional documentation, a review comment, usage guidance, or other relevant information from a particular user.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-artifactComment}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-artifactComment")
public class CqfArtifactCommentExtension extends ExtensionModel {

    /** {@code extension[type]} (1..1) — value[x] = {@code code}. */
    private Type type;
    /** {@code extension[text]} (1..1) — value[x] = {@code markdown}. */
    private Text text;
    /** {@code extension[target]} (0..*) — value[x] = {@code uri}. */
    private Target target;
    /** {@code extension[reference]} (0..*) — value[x] = {@code uri}. */
    private Reference reference;
    /** {@code extension[user]} (0..1) — value[x] = {@code string}. */
    private User user;
    /** {@code extension[authoredOn]} (0..1) — value[x] = {@code dateTime}. */
    private AuthoredOn authoredOn;

    /** {@code extension[type].value[x]} ({@code code}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Type extends ExtensionModel {
        private String value;
    }

    /** {@code extension[text].value[x]} ({@code markdown}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Text extends ExtensionModel {
        private String value;
    }

    /** {@code extension[target].value[x]} ({@code uri}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Target extends ExtensionModel {
        private String value;
    }

    /** {@code extension[reference].value[x]} ({@code uri}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Reference extends ExtensionModel {
        private String value;
    }

    /** {@code extension[user].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class User extends ExtensionModel {
        private String value;
    }

    /** {@code extension[authoredOn].value[x]} ({@code dateTime}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class AuthoredOn extends ExtensionModel {
        private OffsetDateTime value;
    }
}
