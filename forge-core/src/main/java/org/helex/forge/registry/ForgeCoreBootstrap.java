package org.helex.forge.registry;

import java.util.ServiceLoader;
import org.helex.forge.datatype.Address;
import org.helex.forge.datatype.Age;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.Availability;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.ContactPoint;
import org.helex.forge.datatype.Contributor;
import org.helex.forge.datatype.Count;
import org.helex.forge.datatype.DataRequirement;
import org.helex.forge.datatype.Distance;
import org.helex.forge.datatype.Dosage;
import org.helex.forge.datatype.DosageCondition;
import org.helex.forge.datatype.DosageDetails;
import org.helex.forge.datatype.DosageSafety;
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Element;
import org.helex.forge.datatype.ElementDefinition;
import org.helex.forge.datatype.Expression;
import org.helex.forge.datatype.ExtendedContactDetail;
import org.helex.forge.datatype.Extension;
import org.helex.forge.datatype.HumanName;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.LocalizedName;
import org.helex.forge.datatype.MarketingStatus;
import org.helex.forge.datatype.Meta;
import org.helex.forge.datatype.MonetaryComponent;
import org.helex.forge.datatype.Money;
import org.helex.forge.datatype.MoneyQuantity;
import org.helex.forge.datatype.Narrative;
import org.helex.forge.datatype.ParameterDefinition;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Population;
import org.helex.forge.datatype.ProdCharacteristic;
import org.helex.forge.datatype.ProductShelfLife;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Ratio;
import org.helex.forge.datatype.RatioRange;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.ReferenceRange;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.datatype.RelativeTime;
import org.helex.forge.datatype.SampledData;
import org.helex.forge.datatype.Signature;
import org.helex.forge.datatype.SimpleQuantity;
import org.helex.forge.datatype.SubstanceAmount;
import org.helex.forge.datatype.Timing;
import org.helex.forge.datatype.TriggerDefinition;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.datatype.VirtualServiceDetail;
import org.helex.forge.extension.helex.AnonymousServiceCategoryExtension;
import org.helex.forge.extension.helex.MotherGivenNameExtension;
import org.helex.forge.extension.helex.PatientDataFreshnessExtension;
import org.helex.forge.extension.helex.PatientGpStatusExtension;
import org.helex.forge.extension.helex.PatientIdentificationExtension;
import org.helex.forge.extension.helex.PatientInsuranceExtension;
import org.helex.forge.extension.helex.PatientNoteExtension;
import org.helex.forge.extension.helex.PatientPropertyExtension;
import org.helex.forge.extension.helex.PatientRegistrationCommentExtension;
import org.helex.forge.extension.helex.PatientResidencyExtension;
import org.helex.forge.extension.helex.PatientTypeExtension;
import org.helex.forge.extension.helex.PatronymicNameExtension;
import org.helex.forge.extension.helex.QuestionnaireDatePrecisionExtension;
import org.helex.forge.extension.helex.QuestionnaireItemControlHelexExtension;
import org.helex.forge.extension.helex.QuestionnaireItemInitialComponentExtension;
import org.helex.forge.resource.ActivityDefinition;
import org.helex.forge.resource.ArtifactAssessment;
import org.helex.forge.resource.AuditEvent;
import org.helex.forge.resource.Bundle;
import org.helex.forge.resource.CapabilityStatement;
import org.helex.forge.resource.Citation;
import org.helex.forge.resource.CodeSystem;
import org.helex.forge.resource.CompartmentDefinition;
import org.helex.forge.resource.Composition;
import org.helex.forge.resource.ConceptMap;
import org.helex.forge.resource.Consent;
import org.helex.forge.resource.DocumentReference;
import org.helex.forge.resource.Encounter;
import org.helex.forge.resource.EpisodeOfCare;
import org.helex.forge.resource.Evidence;
import org.helex.forge.resource.EvidenceVariable;
import org.helex.forge.resource.GraphDefinition;
import org.helex.forge.resource.Group;
import org.helex.forge.resource.HealthcareService;
import org.helex.forge.resource.ImplementationGuide;
import org.helex.forge.resource.Library;
import org.helex.forge.resource.Location;
import org.helex.forge.resource.MessageDefinition;
import org.helex.forge.resource.NamingSystem;
import org.helex.forge.resource.Observation;
import org.helex.forge.resource.OperationDefinition;
import org.helex.forge.resource.OperationOutcome;
import org.helex.forge.resource.Organization;
import org.helex.forge.resource.Parameters;
import org.helex.forge.resource.Patient;
import org.helex.forge.resource.Permission;
import org.helex.forge.resource.PlanDefinition;
import org.helex.forge.resource.Practitioner;
import org.helex.forge.resource.PractitionerRole;
import org.helex.forge.resource.Provenance;
import org.helex.forge.resource.Questionnaire;
import org.helex.forge.resource.RelatedPerson;
import org.helex.forge.resource.SearchParameter;
import org.helex.forge.resource.SlotType;
import org.helex.forge.resource.Space;
import org.helex.forge.resource.StructureDefinition;
import org.helex.forge.resource.StructureMap;
import org.helex.forge.resource.TerminologyCapabilities;
import org.helex.forge.resource.ValueSet;

/**
 * One-shot registration of the types shipped with {@code forge-core}: every hand-written
 * datatype (from {@code forge-model}) and resource, the HelexEMR extensions, and the few generated
 * resources IG profiles map onto ({@code Encounter}, {@code EpisodeOfCare},
 * {@code HealthcareService}, {@code Observation}, {@code RelatedPerson}).
 *
 * <p>{@code forge-core} registers neither the HL7 standard extensions nor anything of a national
 * implementation guide. Other jars add their registrations through
 * {@link ForgeBootstrapContribution}: after its own, {@link #init()} loads every implementation
 * declared in {@code META-INF/services/org.helex.forge.registry.ForgeBootstrapContribution} with
 * {@link ServiceLoader} (from the class loader that loaded this class) and calls
 * {@link ForgeBootstrapContribution#register()} on each. {@code forge-hl7-extensions} contributes
 * the HL7 extensions ({@code org.helex.forge.extension.hl7.HL7ExtensionsBootstrap}) and
 * {@code forge-ee} its extensions and profile URLs that way, so putting a jar on the classpath is
 * enough. Without {@code forge-hl7-extensions}, an HL7 extension URL resolves to no class, like
 * any other unregistered extension: a resource keeps it as a generic {@code Extension}.
 *
 * <p>The registrations are written by hand. {@code forge-gen} emits resource classes only, never
 * registration code, so a newly generated resource is absent from {@link ForgeUrls} until it is
 * added here.
 *
 * <p>The bootstrap is idempotent — calling {@link #init()} more than once is a no-op beyond
 * the first call, contributions included. Consumers call it once at application startup
 * (typically from a Spring {@code @PostConstruct}). Tests call it explicitly when they need
 * {@link ForgeUrls} populated.
 */
public final class ForgeCoreBootstrap {

    private static volatile boolean initialized = false;

    /** Set while {@link #init()} runs, so a contribution that calls it back does not recurse. */
    private static boolean initializing = false;

    private ForgeCoreBootstrap() {}

    /**
     * Initialize {@link ForgeUrls} and {@link ForgeVersionRegistry} with all built-in types, then
     * run every {@link ForgeBootstrapContribution} on the classpath.
     *
     * <p>Synchronized and idempotent: concurrent callers wait for the first, and later calls
     * return at once. A contribution that throws leaves the bootstrap uninitialised, so the
     * exception reaches the caller and the next call starts over.
     */
    public static synchronized void init() {
        if (initialized || initializing) {
            return;
        }
        initializing = true;
        try {
            registerDatatypes();
            registerResources();
            registerHelexExtensions();
            registerContributions();
            initialized = true;
        } finally {
            initializing = false;
        }
    }

    /** Reset the bootstrap flag. Intended for tests only — not thread-safe against concurrent init. */
    public static synchronized void reset() {
        initialized = false;
    }

    private static void registerDatatypes() {
        // Base types
        register("http://hl7.org/fhir/StructureDefinition/Element", Element.class);
        register("http://hl7.org/fhir/StructureDefinition/BackboneElement", BackboneElement.class);
        register("http://hl7.org/fhir/StructureDefinition/Extension", Extension.class);

        // Core general-purpose datatypes
        register("http://hl7.org/fhir/StructureDefinition/Identifier", Identifier.class);
        register("http://hl7.org/fhir/StructureDefinition/HumanName", HumanName.class);
        register("http://hl7.org/fhir/StructureDefinition/Address", Address.class);
        register("http://hl7.org/fhir/StructureDefinition/ContactPoint", ContactPoint.class);
        register("http://hl7.org/fhir/StructureDefinition/CodeableConcept", CodeableConcept.class);
        register("http://hl7.org/fhir/StructureDefinition/Coding", Coding.class);
        register("http://hl7.org/fhir/StructureDefinition/Period", Period.class);
        register("http://hl7.org/fhir/StructureDefinition/Reference", Reference.class);
        register("http://hl7.org/fhir/StructureDefinition/Quantity", Quantity.class);
        register("http://hl7.org/fhir/StructureDefinition/Age", Age.class);
        register("http://hl7.org/fhir/StructureDefinition/Count", Count.class);
        register("http://hl7.org/fhir/StructureDefinition/Distance", Distance.class);
        register("http://hl7.org/fhir/StructureDefinition/Duration", Duration.class);
        register("http://hl7.org/fhir/StructureDefinition/SimpleQuantity", SimpleQuantity.class);
        register("http://hl7.org/fhir/StructureDefinition/MoneyQuantity", MoneyQuantity.class);
        register("http://hl7.org/fhir/StructureDefinition/Money", Money.class);
        register("http://hl7.org/fhir/StructureDefinition/Range", Range.class);
        register("http://hl7.org/fhir/StructureDefinition/Ratio", Ratio.class);
        register("http://hl7.org/fhir/StructureDefinition/RatioRange", RatioRange.class);
        register("https://helex.org/fhir/StructureDefinition/ReferenceRange", ReferenceRange.class);
        register("http://hl7.org/fhir/StructureDefinition/SampledData", SampledData.class);
        register("http://hl7.org/fhir/StructureDefinition/ElementDefinition", ElementDefinition.class);
        register("http://hl7.org/fhir/StructureDefinition/Meta", Meta.class);
        register("http://hl7.org/fhir/StructureDefinition/Attachment", Attachment.class);
        register("http://hl7.org/fhir/StructureDefinition/Narrative", Narrative.class);
        register("http://hl7.org/fhir/StructureDefinition/Annotation", Annotation.class);
        register("http://hl7.org/fhir/StructureDefinition/CodeableReference", CodeableReference.class);
        register("http://hl7.org/fhir/StructureDefinition/Timing", Timing.class);
        register("http://hl7.org/fhir/StructureDefinition/Dosage", Dosage.class);
        // R6 datatypes: no class for them in R4 or R5.
        register("http://hl7.org/fhir/StructureDefinition/DosageCondition", DosageCondition.class);
        register("http://hl7.org/fhir/StructureDefinition/DosageDetails", DosageDetails.class);
        register("http://hl7.org/fhir/StructureDefinition/DosageSafety", DosageSafety.class);
        register("http://hl7.org/fhir/StructureDefinition/RelativeTime", RelativeTime.class);
        // Metadata types
        register("http://hl7.org/fhir/StructureDefinition/ContactDetail", ContactDetail.class);
        register("http://hl7.org/fhir/StructureDefinition/DataRequirement", DataRequirement.class);
        register("http://hl7.org/fhir/StructureDefinition/Expression", Expression.class);
        register("http://hl7.org/fhir/StructureDefinition/ParameterDefinition", ParameterDefinition.class);
        register("http://hl7.org/fhir/StructureDefinition/RelatedArtifact", RelatedArtifact.class);
        register("http://hl7.org/fhir/StructureDefinition/UsageContext", UsageContext.class);
        register("http://hl7.org/fhir/StructureDefinition/TriggerDefinition", TriggerDefinition.class);
        register("http://hl7.org/fhir/StructureDefinition/Availability", Availability.class);
        register("http://hl7.org/fhir/StructureDefinition/ExtendedContactDetail", ExtendedContactDetail.class);
        register("http://hl7.org/fhir/StructureDefinition/VirtualServiceDetail", VirtualServiceDetail.class);
        register("http://hl7.org/fhir/StructureDefinition/MonetaryComponent", MonetaryComponent.class);
        // Signature
        register("http://hl7.org/fhir/StructureDefinition/Signature", Signature.class);
        // Medicinal product types: MarketingStatus and ProductShelfLife in both releases, the rest
        // R4 only (Contributor is an R4 value[x] type)
        register("http://hl7.org/fhir/StructureDefinition/MarketingStatus", MarketingStatus.class);
        register("http://hl7.org/fhir/StructureDefinition/ProductShelfLife", ProductShelfLife.class);
        register("http://hl7.org/fhir/StructureDefinition/Contributor", Contributor.class);
        register("http://hl7.org/fhir/StructureDefinition/ProdCharacteristic", ProdCharacteristic.class);
        register("http://hl7.org/fhir/StructureDefinition/SubstanceAmount", SubstanceAmount.class);
        register("http://hl7.org/fhir/StructureDefinition/Population", Population.class);

        // HelexEMR-specific
        ForgeUrls.register("https://helex.org/fhir/StructureDefinition/LocalizedName", LocalizedName.class);
        // LocalizedName does not belong to any FHIR version bucket — it is HelexEMR-specific.
    }

    private static void registerResources() {
        // Clinical
        register("http://hl7.org/fhir/StructureDefinition/Patient", Patient.class);
        register("http://hl7.org/fhir/StructureDefinition/Practitioner", Practitioner.class);
        register("http://hl7.org/fhir/StructureDefinition/PractitionerRole", PractitionerRole.class);
        register("http://hl7.org/fhir/StructureDefinition/Organization", Organization.class);
        register("http://hl7.org/fhir/StructureDefinition/Location", Location.class);
        // Generated clinical resources that ship in forge-core as base classes for IG profiles
        // (a national IG's contribution maps its profile URLs onto them). Source files carry @Generated("forge-gen")
        // but the classes are
        // still part of the registered surface — profile URLs resolve to these.
        register("http://hl7.org/fhir/StructureDefinition/Encounter", Encounter.class);
        register("http://hl7.org/fhir/StructureDefinition/EpisodeOfCare", EpisodeOfCare.class);
        register("http://hl7.org/fhir/StructureDefinition/HealthcareService", HealthcareService.class);
        register("http://hl7.org/fhir/StructureDefinition/Observation", Observation.class);
        register("http://hl7.org/fhir/StructureDefinition/RelatedPerson", RelatedPerson.class);
        // Terminology
        register("http://hl7.org/fhir/StructureDefinition/CodeSystem", CodeSystem.class);
        register("http://hl7.org/fhir/StructureDefinition/ValueSet", ValueSet.class);
        register("http://hl7.org/fhir/StructureDefinition/ConceptMap", ConceptMap.class);
        register("http://hl7.org/fhir/StructureDefinition/NamingSystem", NamingSystem.class);
        register("http://hl7.org/fhir/StructureDefinition/TerminologyCapabilities", TerminologyCapabilities.class);
        // Security / audit
        register("http://hl7.org/fhir/StructureDefinition/Provenance", Provenance.class);
        register("http://hl7.org/fhir/StructureDefinition/Consent", Consent.class);
        register("http://hl7.org/fhir/StructureDefinition/AuditEvent", AuditEvent.class);
        register("http://hl7.org/fhir/StructureDefinition/Permission", Permission.class);
        // Structural / conformance
        register("http://hl7.org/fhir/StructureDefinition/StructureDefinition", StructureDefinition.class);
        register("http://hl7.org/fhir/StructureDefinition/CapabilityStatement", CapabilityStatement.class);
        register("http://hl7.org/fhir/StructureDefinition/ImplementationGuide", ImplementationGuide.class);
        register("http://hl7.org/fhir/StructureDefinition/SearchParameter", SearchParameter.class);
        register("http://hl7.org/fhir/StructureDefinition/MessageDefinition", MessageDefinition.class);
        register("http://hl7.org/fhir/StructureDefinition/OperationDefinition", OperationDefinition.class);
        register("http://hl7.org/fhir/StructureDefinition/CompartmentDefinition", CompartmentDefinition.class);
        register("http://hl7.org/fhir/StructureDefinition/StructureMap", StructureMap.class);
        register("http://hl7.org/fhir/StructureDefinition/GraphDefinition", GraphDefinition.class);
        // Knowledge artifacts — hand-written in R5 shape (CPG guideline surface) plus the
        // Questionnaire whose typed Item tree has been hand-maintained since 0.24.0.
        register("http://hl7.org/fhir/StructureDefinition/PlanDefinition", PlanDefinition.class);
        register("http://hl7.org/fhir/StructureDefinition/ActivityDefinition", ActivityDefinition.class);
        register("http://hl7.org/fhir/StructureDefinition/Library", Library.class);
        register("http://hl7.org/fhir/StructureDefinition/Questionnaire", Questionnaire.class);
        // The R5 evidence family — hand-written in R5 shape (Guidelynx evidence surface).
        register("http://hl7.org/fhir/StructureDefinition/Evidence", Evidence.class);
        register("http://hl7.org/fhir/StructureDefinition/EvidenceVariable", EvidenceVariable.class);
        register("http://hl7.org/fhir/StructureDefinition/Citation", Citation.class);
        register("http://hl7.org/fhir/StructureDefinition/ArtifactAssessment", ArtifactAssessment.class);
        // Document and population resources — hand-written in R5 shape (guideline documents,
        // Evidence populations).
        register("http://hl7.org/fhir/StructureDefinition/Composition", Composition.class);
        register("http://hl7.org/fhir/StructureDefinition/DocumentReference", DocumentReference.class);
        register("http://hl7.org/fhir/StructureDefinition/Group", Group.class);
        // Wire-format containers — hand-written in R5 shape so entry / issue / parameter are typed
        // and the resources nested in them can be read (see ForgeModule).
        register("http://hl7.org/fhir/StructureDefinition/Bundle", Bundle.class);
        register("http://hl7.org/fhir/StructureDefinition/OperationOutcome", OperationOutcome.class);
        register("http://hl7.org/fhir/StructureDefinition/Parameters", Parameters.class);

        // Helex-original resources (SlotType: CAL.10; Space: the terminology suite's authoring
        // workspace, projected from tedy.space). Like LocalizedName, they belong to no HL7 FHIR
        // version bucket — register URL-only so ForgeVersionRegistry stays HL7-shaped.
        ForgeUrls.register("https://helex.org/fhir/StructureDefinition/SlotType", SlotType.class);
        ForgeUrls.register("https://helex.org/fhir/StructureDefinition/Space", Space.class);
    }

    /**
     * Register the HelexEMR IG extensions. Extensions with an authoritative HL7-UV definition come
     * from {@code forge-hl7-extensions}, and those of a national IG from another jar, each through
     * its {@link ForgeBootstrapContribution}.
     */
    private static void registerHelexExtensions() {
        // ---- HelexEMR IG extensions -----------------------------------------
        // patient-animal intentionally omitted: use the authoritative
        // hl7.PatientAnimalExtension (http://hl7.org/fhir/StructureDefinition/patient-animal)
        // registered by forge-hl7-extensions' HL7ExtensionsBootstrap.
        registerExtension("https://helex.org/fhir/StructureDefinition/patient-type", PatientTypeExtension.class);
        registerExtension(
                "https://helex.org/fhir/StructureDefinition/patient-anonymous-service-category",
                AnonymousServiceCategoryExtension.class);
        // Distinct from hl7.PatientMothersMaidenName (maiden FAMILY name): this carries the
        // mother's GIVEN name (IL "X ben/bat Y" identification).
        registerExtension(
                "https://helex.org/fhir/StructureDefinition/patient-mother-given-name", MotherGivenNameExtension.class);
        // UZ/RU/BY/UA/KZ patronymic middle name — applied to HumanName, not Patient directly.
        registerExtension(
                "https://helex.org/fhir/StructureDefinition/human-name-patronymic", PatronymicNameExtension.class);

        // MPI registration card + caches. These ride on Patient alongside patient-type; an
        // unregistered model resolves as UnknownExtension, so patient-data-freshness / -note /
        // -property are registered here too — the classes have existed since MPI.00 without ever
        // being wired into the registry.
        registerExtension(
                "https://helex.org/fhir/StructureDefinition/patient-residency", PatientResidencyExtension.class);
        registerExtension(
                "https://helex.org/fhir/StructureDefinition/patient-identification",
                PatientIdentificationExtension.class);
        registerExtension(
                "https://helex.org/fhir/StructureDefinition/patient-insurance", PatientInsuranceExtension.class);
        registerExtension(
                "https://helex.org/fhir/StructureDefinition/patient-gp-status", PatientGpStatusExtension.class);
        registerExtension(
                "https://helex.org/fhir/StructureDefinition/patient-registration-comment",
                PatientRegistrationCommentExtension.class);
        registerExtension(
                "https://helex.org/fhir/StructureDefinition/patient-data-freshness",
                PatientDataFreshnessExtension.class);
        registerExtension("https://helex.org/fhir/StructureDefinition/patient-note", PatientNoteExtension.class);
        registerExtension(
                "https://helex.org/fhir/StructureDefinition/patient-property", PatientPropertyExtension.class);

        // ---- DOCQ.06 profile-driven Questionnaire item extensions -----------
        registerExtension(
                "https://helex.org/fhir/StructureDefinition/helex-questionnaire-date-precision",
                QuestionnaireDatePrecisionExtension.class);
        registerExtension(
                "https://helex.org/fhir/StructureDefinition/helex-questionnaire-item-control",
                QuestionnaireItemControlHelexExtension.class);
        registerExtension(
                "https://helex.org/fhir/StructureDefinition/helex-questionnaire-item-initial-component",
                QuestionnaireItemInitialComponentExtension.class);
    }

    /**
     * Every {@link ForgeBootstrapContribution} declared on the classpath, in {@link ServiceLoader}
     * order. Loaded from this class's loader rather than the thread's context loader, so what is
     * registered depends on the classpath alone and not on which thread happens to call
     * {@link #init()} first.
     */
    private static void registerContributions() {
        ServiceLoader<ForgeBootstrapContribution> contributions =
                ServiceLoader.load(ForgeBootstrapContribution.class, ForgeCoreBootstrap.class.getClassLoader());
        for (ForgeBootstrapContribution contribution : contributions) {
            contribution.register();
        }
    }

    /**
     * Extensions live in {@link ForgeUrls} only — {@link ForgeVersionRegistry} slots are reserved
     * for resource + datatype shapes. Extensions are version-agnostic in the HelexEMR IG.
     */
    private static void registerExtension(String url, Class<?> clazz) {
        ForgeUrls.register(url, clazz);
    }

    /**
     * Register a type in {@link ForgeUrls} and in {@link ForgeVersionRegistry} for every FHIR
     * version the hand-written shape is compatible with. The hand-written Forge 0.1 types are
     * deliberately the common subset of R4 and R5; R6 is registered as the same class until
     * divergence shows up.
     */
    private static void register(String url, Class<?> clazz) {
        ForgeUrls.register(url, clazz);
        ForgeVersionRegistry.register(clazz, FhirVersion.R4, in(clazz, FhirVersion.R4));
        ForgeVersionRegistry.register(clazz, FhirVersion.R5, in(clazz, FhirVersion.R5));
        ForgeVersionRegistry.register(clazz, FhirVersion.R6, in(clazz, FhirVersion.R6));
    }

    /**
     * The class of a type in one release: the class nested in it and named after the release
     * ({@code Patient.R4}, {@code Encounter.R4}) where there is one, the class itself otherwise.
     */
    private static Class<?> in(Class<?> clazz, FhirVersion version) {
        Class<?> release = ForgeVersionRegistry.releaseClass(clazz, version);
        return release == null ? clazz : release;
    }
}
