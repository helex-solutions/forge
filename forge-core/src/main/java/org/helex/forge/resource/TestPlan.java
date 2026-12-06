package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/TestPlan")
public abstract class TestPlan extends DomainResource {
    private String url;

    private List<Identifier> identifier;

    private String version;

    private String versionAlgorithmString;

    private Coding versionAlgorithmCoding;

    private String name;

    private String title;

    private String status;

    private Boolean experimental;

    private OffsetDateTime date;

    private String publisher;

    private List<ContactDetail> contact;

    private String description;

    private List<UsageContext> useContext;

    private List<CodeableConcept> jurisdiction;

    private String purpose;

    private String copyright;

    private String copyrightLabel;

    private List<CodeableConcept> category;

    private List<Reference> scope;

    private String testTools;

    private List<Dependency> dependency;

    private String exitCriteria;

    private List<TestCase> testCase;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Dependency extends BackboneElement {
        private String description;

        private Reference predecessor;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class TestCase extends BackboneElement {
        private Integer sequence;

        private List<Reference> scope;

        private List<Dependency> dependency;

        private List<TestRun> testRun;

        private List<TestData> testData;

        private List<Assertion> assertion;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Dependency extends BackboneElement {
            private String description;

            private Reference predecessor;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class TestRun extends BackboneElement {
            private String narrative;

            private Script script;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Script extends BackboneElement {
                private CodeableConcept language;

                private String sourceString;

                private Reference sourceReference;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class TestData extends BackboneElement {
            private Coding type;

            private Reference content;

            private String sourceString;

            private Reference sourceReference;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Assertion extends BackboneElement {
            private List<CodeableConcept> type;

            private List<CodeableReference> object;

            private List<CodeableReference> result;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/TestPlan", fhirVersion = "5.0.0")
    @ElementOrder({
        "url",
        "identifier",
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
        "jurisdiction",
        "purpose",
        "copyright",
        "copyrightLabel",
        "category",
        "scope",
        "testTools",
        "dependency",
        "exitCriteria",
        "testCase"
    })
    public static class R5 extends TestPlan {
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
        public R5 setVersionAlgorithmString(String versionAlgorithmString) {
            super.setVersionAlgorithmString(versionAlgorithmString);
            return this;
        }

        @Override
        public R5 setVersionAlgorithmCoding(Coding versionAlgorithmCoding) {
            super.setVersionAlgorithmCoding(versionAlgorithmCoding);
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
        public R5 setCopyrightLabel(String copyrightLabel) {
            super.setCopyrightLabel(copyrightLabel);
            return this;
        }

        @Override
        public R5 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R5 setScope(List<Reference> scope) {
            super.setScope(scope);
            return this;
        }

        @Override
        public R5 setTestTools(String testTools) {
            super.setTestTools(testTools);
            return this;
        }

        @Override
        public R5 setDependency(List<Dependency> dependency) {
            super.setDependency(dependency);
            return this;
        }

        @Override
        public R5 setExitCriteria(String exitCriteria) {
            super.setExitCriteria(exitCriteria);
            return this;
        }

        @Override
        public R5 setTestCase(List<TestCase> testCase) {
            super.setTestCase(testCase);
            return this;
        }
    }
}
