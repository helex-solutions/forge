package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR CompartmentDefinition — describes which resources participate in a compartment and
 * how. Used by HelexEMR for patient-compartment access control.
 *
 * <p>See https://hl7.org/fhir/compartmentdefinition.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CompartmentDefinition")
public abstract class CompartmentDefinition extends DomainResource {

    private String url;
    private String version;
    private String name;
    private String status;
    private Boolean experimental;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime date;

    private String publisher;
    private List<ContactDetail> contact;
    private String description;
    private List<UsageContext> useContext;

    private String purpose;

    private String code; // Patient | Encounter | RelatedPerson | Practitioner | Device
    private Boolean search;

    public abstract List<? extends Resource> getResource();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Resource extends BackboneElement {
        private String code;
        private List<String> param;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CompartmentDefinition", fhirVersion = "4.0.1")
    @ElementOrder({
        "url",
        "version",
        "name",
        "status",
        "experimental",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "purpose",
        "code",
        "search",
        "resource"
    })
    public static class R4 extends CompartmentDefinition {
        private List<Resource> resource;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"code", "param", "documentation"})
        public static class Resource extends CompartmentDefinition.Resource {
            private String documentation;

            @Override
            public Resource setCode(String code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Resource setParam(List<String> param) {
                super.setParam(param);
                return this;
            }
        }

        @Override
        public R4 setUrl(String url) {
            super.setUrl(url);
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
        public R4 setPurpose(String purpose) {
            super.setPurpose(purpose);
            return this;
        }

        @Override
        public R4 setCode(String code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R4 setSearch(Boolean search) {
            super.setSearch(search);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CompartmentDefinition", fhirVersion = "5.0.0")
    @ElementOrder({
        "url",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "status",
        "experimental",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "purpose",
        "code",
        "search",
        "resource"
    })
    public static class R5 extends CompartmentDefinition {
        private String versionAlgorithmString;
        private Coding versionAlgorithmCoding;
        private String title;
        private List<Resource> resource;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"code", "param", "documentation", "startParam", "endParam"})
        public static class Resource extends CompartmentDefinition.Resource {
            private String documentation;
            private String startParam;
            private String endParam;

            @Override
            public Resource setCode(String code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Resource setParam(List<String> param) {
                super.setParam(param);
                return this;
            }
        }

        @Override
        public R5 setUrl(String url) {
            super.setUrl(url);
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
        public R5 setPurpose(String purpose) {
            super.setPurpose(purpose);
            return this;
        }

        @Override
        public R5 setCode(String code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R5 setSearch(Boolean search) {
            super.setSearch(search);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CompartmentDefinition", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "url",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "status",
        "experimental",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "purpose",
        "code",
        "search",
        "resource"
    })
    public static class R6 extends CompartmentDefinition {
        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String title;

        private List<Resource> resource;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"code", "param", "startParam", "endParam"})
        public static class Resource extends CompartmentDefinition.Resource {
            private String startParam;

            private String endParam;

            @Override
            public Resource setCode(String code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Resource setParam(List<String> param) {
                super.setParam(param);
                return this;
            }
        }

        @Override
        public R6 setUrl(String url) {
            super.setUrl(url);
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
        public R6 setPurpose(String purpose) {
            super.setPurpose(purpose);
            return this;
        }

        @Override
        public R6 setCode(String code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R6 setSearch(Boolean search) {
            super.setSearch(search);
            return this;
        }
    }
}
