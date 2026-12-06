package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR MessageDefinition — defines the characteristics of a FHIR messaging message.
 *
 * <p>See https://hl7.org/fhir/messagedefinition.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MessageDefinition")
public abstract class MessageDefinition extends DomainResource {

    private String url;
    private List<Identifier> identifier;
    private String version;
    private String name;
    private String title;
    private List<String> replaces;
    private String status;
    private Boolean experimental;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime date;

    private String publisher;
    private List<ContactDetail> contact;
    private String description;
    private List<UsageContext> useContext;
    private List<CodeableConcept> jurisdiction;
    private String purpose;
    private String copyright;

    private String base;
    private List<String> parent;
    private Coding eventCoding;
    private String eventUri;
    private String category; // consequence | currency | notification
    private List<Focus> focus;
    private String responseRequired;
    private List<AllowedResponse> allowedResponse;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Focus extends BackboneElement {
        private String code;
        private String profile;
        private Integer min;
        private String max;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class AllowedResponse extends BackboneElement {
        private String message;
        private String situation;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MessageDefinition", fhirVersion = "4.0.1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "name",
        "title",
        "replaces",
        "status",
        "experimental",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "copyright",
        "base",
        "parent",
        "eventCoding",
        "eventUri",
        "category",
        "focus",
        "responseRequired",
        "allowedResponse",
        "graph"
    })
    public static class R4 extends MessageDefinition {
        private List<String> graph;

        @Override
        public R4 setUrl(String url) {
            super.setUrl(url);
            return this;
        }

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setVersion(String version) {
            super.setVersion(version);
            return this;
        }

        @Override
        public R4 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R4 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R4 setReplaces(List<String> replaces) {
            super.setReplaces(replaces);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setExperimental(Boolean experimental) {
            super.setExperimental(experimental);
            return this;
        }

        @Override
        public R4 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R4 setPublisher(String publisher) {
            super.setPublisher(publisher);
            return this;
        }

        @Override
        public R4 setContact(List<ContactDetail> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R4 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R4 setUseContext(List<UsageContext> useContext) {
            super.setUseContext(useContext);
            return this;
        }

        @Override
        public R4 setJurisdiction(List<CodeableConcept> jurisdiction) {
            super.setJurisdiction(jurisdiction);
            return this;
        }

        @Override
        public R4 setPurpose(String purpose) {
            super.setPurpose(purpose);
            return this;
        }

        @Override
        public R4 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R4 setBase(String base) {
            super.setBase(base);
            return this;
        }

        @Override
        public R4 setParent(List<String> parent) {
            super.setParent(parent);
            return this;
        }

        @Override
        public R4 setEventCoding(Coding eventCoding) {
            super.setEventCoding(eventCoding);
            return this;
        }

        @Override
        public R4 setEventUri(String eventUri) {
            super.setEventUri(eventUri);
            return this;
        }

        @Override
        public R4 setCategory(String category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R4 setFocus(List<Focus> focus) {
            super.setFocus(focus);
            return this;
        }

        @Override
        public R4 setResponseRequired(String responseRequired) {
            super.setResponseRequired(responseRequired);
            return this;
        }

        @Override
        public R4 setAllowedResponse(List<AllowedResponse> allowedResponse) {
            super.setAllowedResponse(allowedResponse);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MessageDefinition", fhirVersion = "5.0.0")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "replaces",
        "status",
        "experimental",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "copyright",
        "copyrightLabel",
        "base",
        "parent",
        "eventCoding",
        "eventUri",
        "category",
        "focus",
        "responseRequired",
        "allowedResponse",
        "graph"
    })
    public static class R5 extends MessageDefinition {
        private String versionAlgorithmString;
        private Coding versionAlgorithmCoding;
        private String copyrightLabel;
        private String graph;

        @Override
        public R5 setUrl(String url) {
            super.setUrl(url);
            return this;
        }

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setVersion(String version) {
            super.setVersion(version);
            return this;
        }

        @Override
        public R5 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R5 setReplaces(List<String> replaces) {
            super.setReplaces(replaces);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setExperimental(Boolean experimental) {
            super.setExperimental(experimental);
            return this;
        }

        @Override
        public R5 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R5 setPublisher(String publisher) {
            super.setPublisher(publisher);
            return this;
        }

        @Override
        public R5 setContact(List<ContactDetail> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setUseContext(List<UsageContext> useContext) {
            super.setUseContext(useContext);
            return this;
        }

        @Override
        public R5 setJurisdiction(List<CodeableConcept> jurisdiction) {
            super.setJurisdiction(jurisdiction);
            return this;
        }

        @Override
        public R5 setPurpose(String purpose) {
            super.setPurpose(purpose);
            return this;
        }

        @Override
        public R5 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R5 setBase(String base) {
            super.setBase(base);
            return this;
        }

        @Override
        public R5 setParent(List<String> parent) {
            super.setParent(parent);
            return this;
        }

        @Override
        public R5 setEventCoding(Coding eventCoding) {
            super.setEventCoding(eventCoding);
            return this;
        }

        @Override
        public R5 setEventUri(String eventUri) {
            super.setEventUri(eventUri);
            return this;
        }

        @Override
        public R5 setCategory(String category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R5 setFocus(List<Focus> focus) {
            super.setFocus(focus);
            return this;
        }

        @Override
        public R5 setResponseRequired(String responseRequired) {
            super.setResponseRequired(responseRequired);
            return this;
        }

        @Override
        public R5 setAllowedResponse(List<AllowedResponse> allowedResponse) {
            super.setAllowedResponse(allowedResponse);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MessageDefinition", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "replaces",
        "status",
        "experimental",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "copyright",
        "copyrightLabel",
        "base",
        "parent",
        "eventCoding",
        "eventUri",
        "category",
        "focus",
        "responseRequired",
        "allowedResponse"
    })
    public static class R6 extends MessageDefinition {
        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String copyrightLabel;

        @Override
        public R6 setUrl(String url) {
            super.setUrl(url);
            return this;
        }

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setVersion(String version) {
            super.setVersion(version);
            return this;
        }

        @Override
        public R6 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R6 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R6 setReplaces(List<String> replaces) {
            super.setReplaces(replaces);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setExperimental(Boolean experimental) {
            super.setExperimental(experimental);
            return this;
        }

        @Override
        public R6 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R6 setPublisher(String publisher) {
            super.setPublisher(publisher);
            return this;
        }

        @Override
        public R6 setContact(List<ContactDetail> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R6 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R6 setUseContext(List<UsageContext> useContext) {
            super.setUseContext(useContext);
            return this;
        }

        @Override
        public R6 setJurisdiction(List<CodeableConcept> jurisdiction) {
            super.setJurisdiction(jurisdiction);
            return this;
        }

        @Override
        public R6 setPurpose(String purpose) {
            super.setPurpose(purpose);
            return this;
        }

        @Override
        public R6 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R6 setBase(String base) {
            super.setBase(base);
            return this;
        }

        @Override
        public R6 setParent(List<String> parent) {
            super.setParent(parent);
            return this;
        }

        @Override
        public R6 setEventCoding(Coding eventCoding) {
            super.setEventCoding(eventCoding);
            return this;
        }

        @Override
        public R6 setEventUri(String eventUri) {
            super.setEventUri(eventUri);
            return this;
        }

        @Override
        public R6 setCategory(String category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R6 setFocus(List<Focus> focus) {
            super.setFocus(focus);
            return this;
        }

        @Override
        public R6 setResponseRequired(String responseRequired) {
            super.setResponseRequired(responseRequired);
            return this;
        }

        @Override
        public R6 setAllowedResponse(List<AllowedResponse> allowedResponse) {
            super.setAllowedResponse(allowedResponse);
            return this;
        }
    }
}
