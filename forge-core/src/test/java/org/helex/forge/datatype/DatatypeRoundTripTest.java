package org.helex.forge.datatype;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.resource.Location;
import org.helex.forge.resource.Organization;
import org.helex.forge.resource.Patient;
import org.helex.forge.resource.Practitioner;
import org.helex.forge.resource.PractitionerRole;
import org.helex.forge.resource.SlotType;
import org.helex.forge.resource.Space;
import org.junit.jupiter.api.Test;

/**
 * Jackson round-trip tests for every hand-written datatype and resource. The goal is to catch
 * regressions in field names, types, or annotations — not to enforce FHIR semantics.
 */
class DatatypeRoundTripTest {

    @Test
    void identifierRoundTrip() {
        Identifier id = new Identifier()
                .setUse("official")
                .setSystem("http://example.org/ni")
                .setValue("39001010001")
                .setType(new CodeableConcept().setText("National ID"));
        assertRoundTrip(id, Identifier.class);
    }

    @Test
    void humanNameRoundTrip() {
        HumanName name = new HumanName()
                .setUse("official")
                .setFamily("Doe")
                .addGiven("John")
                .addGiven("Quincy")
                .addPrefix("Dr.")
                .addSuffix("PhD");
        assertRoundTrip(name, HumanName.class);
    }

    @Test
    void addressRoundTrip() {
        Address addr = new Address()
                .setUse("home")
                .setType("both")
                .addLine("123 Main St")
                .addLine("Apt 4B")
                .setCity("Tallinn")
                .setPostalCode("10111")
                .setCountry("EE");
        assertRoundTrip(addr, Address.class);
    }

    @Test
    void contactPointRoundTrip() {
        ContactPoint cp = new ContactPoint()
                .setSystem("phone")
                .setValue("+372 5555 1234")
                .setUse("mobile")
                .setRank(1);
        assertRoundTrip(cp, ContactPoint.class);
    }

    @Test
    void codingAndCodeableConceptRoundTrip() {
        Coding loinc = new Coding()
                .setSystem("http://loinc.org")
                .setCode("718-7")
                .setDisplay("Hemoglobin [Mass/volume] in Blood");
        CodeableConcept cc = new CodeableConcept().addCoding(loinc).setText("Hemoglobin");
        assertRoundTrip(cc, CodeableConcept.class);
    }

    @Test
    void periodRoundTrip() {
        Period p = new Period()
                .setStart(OffsetDateTime.of(2025, 1, 1, 0, 0, 0, 0, ZoneOffset.UTC))
                .setEnd(OffsetDateTime.of(2025, 12, 31, 23, 59, 59, 0, ZoneOffset.UTC));
        assertRoundTrip(p, Period.class);
    }

    @Test
    void referenceRoundTrip() {
        Reference ref =
                new Reference().setReference("Patient/123").setType("Patient").setDisplay("John Doe");
        assertRoundTrip(ref, Reference.class);
    }

    @Test
    void referenceWithRoleContextRoundTrip() {
        Reference ref = new Reference()
                .setReference("PractitionerRole/7")
                .setType("PractitionerRole")
                .setContained(new RoleContext()
                        .setPractitioner(new Reference("Practitioner", "42"))
                        .setOrganization(new Reference("Organization", "9"))
                        .addRole(new CodeableConcept().setText("Cardiologist"))
                        .addSpecialty(new CodeableConcept().setText("Cardiology")));
        assertRoundTrip(ref, Reference.class);
    }

    @Test
    void referenceWithoutRoleContextOmitsTheField() {
        // NON_EMPTY include — a plain reference carries no contained key (zero cost for the 99% case).
        assertThat(ForgeMapper.toJson(new Reference().setReference("Patient/1")))
                .doesNotContain("contained");
    }

    @Test
    void quantityRoundTrip() {
        Quantity q = new Quantity()
                .setValue(new BigDecimal("12.5"))
                .setUnit("mg/dL")
                .setSystem("http://unitsofmeasure.org")
                .setCode("mg/dL");
        assertRoundTrip(q, Quantity.class);
    }

    @Test
    void metaRoundTrip() {
        Meta meta = new Meta()
                .setVersionId("1")
                .setLastUpdated(OffsetDateTime.of(2025, 3, 15, 12, 0, 0, 0, ZoneOffset.UTC))
                .setProfile(List.of("https://helex.org/fhir/emr/StructureDefinition/patient-helex"));
        assertRoundTrip(meta, Meta.class);
    }

    @Test
    void attachmentRoundTrip() {
        Attachment att = new Attachment()
                .setContentType("application/pdf")
                .setUrl("https://example.org/doc.pdf")
                .setSize(4096L)
                .setTitle("Discharge summary");
        assertRoundTrip(att, Attachment.class);
    }

    @Test
    void narrativeRoundTrip() {
        Narrative n = new Narrative()
                .setStatus("generated")
                .setDiv("<div xmlns=\"http://www.w3.org/1999/xhtml\">Patient John Doe</div>");
        assertRoundTrip(n, Narrative.class);
    }

    @Test
    void patientRoundTripWithNestedDatatypes() {
        Patient.R5 p = new Patient.R5().setActive(true).setGender("male").setBirthDate(FhirDate.parse("1980-01-15"));
        p.setIdentifier(List.of(new Identifier().setSystem("ni").setValue("39001010001")));
        p.setName(List.of(new HumanName().setFamily("Doe").addGiven("John")));
        p.setAddress(List.of(new Address().setCity("Tallinn")));
        p.setTelecom(List.of(new ContactPoint().setSystem("phone").setValue("+3725551234")));
        p.setMaritalStatus(new CodeableConcept()
                .addCoding(new Coding()
                        .setSystem("http://terminology.hl7.org/CodeSystem/v3-MaritalStatus")
                        .setCode("M")));
        p.setId("123");
        p.setMeta(new Meta().setVersionId("1"));
        assertRoundTrip(p, Patient.class);
    }

    @Test
    void practitionerRoundTripWithQualification() {
        Practitioner.R5 p =
                new Practitioner.R5().setActive(true).setGender("female").setBirthDate(FhirDate.parse("1975-06-20"));
        p.setName(List.of(new HumanName().setFamily("Smith").addGiven("Jane").addPrefix("Dr.")));
        Practitioner.R5.Qualification q = new Practitioner.R5.Qualification();
        q.setCode(new CodeableConcept().setText("MD"))
                .setPeriod(new Period().setStart(OffsetDateTime.parse("2000-05-01T00:00:00Z")));
        p.setQualification(List.of(q));
        assertRoundTrip(p, Practitioner.class);
    }

    @Test
    void practitionerRoleRoundTrip() {
        PractitionerRole.R5 pr = new PractitionerRole.R5()
                .setActive(true)
                .setPractitioner(new Reference().setReference("Practitioner/42"))
                .setOrganization(new Reference().setReference("Organization/7"));
        pr.setCode(List.of(new CodeableConcept().setText("doctor")));
        pr.setSpecialty(List.of(new CodeableConcept().setText("cardiology")));
        // R5 holds a role's telecoms in contact (R4's PractitionerRole.telecom is R4's class's).
        pr.setContact(List.of(new ExtendedContactDetail()
                .setTelecom(List.of(new ContactPoint().setSystem("email").setValue("jane@example.org")))));
        assertRoundTrip(pr, PractitionerRole.class);
    }

    @Test
    void organizationRoundTrip() {
        Organization.R5 o = new Organization.R5()
                .setActive(true)
                .setName("Helex Clinic")
                .setAlias(List.of("HC"))
                .setDescription("Primary care clinic");
        o.setIdentifier(List.of(new Identifier().setSystem("ee-reg").setValue("12345678")));
        o.setType(List.of(new CodeableConcept().setText("Clinic")));
        assertRoundTrip(o, Organization.class);
    }

    @Test
    void locationRoundTripWithPosition() {
        Location.R5 loc =
                new Location.R5().setStatus("active").setName("Ward 3").setMode("instance");
        Location.Position pos = new Location.Position()
                .setLongitude(new BigDecimal("24.7536"))
                .setLatitude(new BigDecimal("59.4370"))
                .setAltitude(new BigDecimal("32.1"));
        loc.setPosition(pos);
        loc.setAddress(new Address().setCity("Tallinn"));
        assertRoundTrip(loc, Location.class);
    }

    @Test
    void slotTypeRoundTripWithNestedDatatypes() {
        SlotType st = new SlotType()
                .setCode("gp-visit")
                .setPurpose("patient-booking")
                .setName(new LocalizedName().add("et", "Perearsti vastuvõtt").add("en", "GP visit"))
                .setValidFrom(LocalDate.of(2026, 1, 1))
                .setServiceCategory(new CodeableConcept().setText("Ambulatoorne"))
                .setDefaultDurationMin(20)
                .setDefaultCapacity(1)
                .setVisibleOnPatientPortal(true)
                .setOrdering(10);
        st.setId("123");
        st.setEncounterClass(List.of(new Coding()
                .setSystem("http://terminology.hl7.org/CodeSystem/v3-ActCode")
                .setCode("AMB")));
        st.setAppointmentType(List.of(new Coding().setCode("ROUTINE")));
        st.setVisibleForLocations(List.of(new Reference().setReference("Location/7")));
        st.setReminderEmailTemplate(new Reference().setReference("ntf.template/42"));
        assertRoundTrip(st, SlotType.class);
    }

    @Test
    void extensionValueCodingRoundTrip() {
        Extension ext = new Extension("https://helex.org/fhir/StructureDefinition/demo")
                .setValueCoding(new Coding()
                        .setSystem("http://example.org/CodeSystem/region")
                        .setCode("0784")
                        .setDisplay("Capital"));
        assertRoundTrip(ext, Extension.class);
    }

    @Test
    void extensionValueAgeRoundTrip() {
        Age age = new Age(new BigDecimal("42"), "a");
        age.setSystem("http://unitsofmeasure.org").setCode("a");
        Extension ext = new Extension("https://helex.org/fhir/StructureDefinition/demo-age").setValueAge(age);
        assertRoundTrip(ext, Extension.class);
    }

    @Test
    void extensionValueCodeableReferenceRoundTrip() {
        Extension ext = new Extension("https://helex.org/fhir/StructureDefinition/demo")
                .setValueCodeableReference(new CodeableReference()
                        .setConcept(new CodeableConcept().setText("passport"))
                        .setReference(new Reference().setReference("DocumentReference/d1")));
        assertRoundTrip(ext, Extension.class);
        assertThat(ForgeMapper.toJson(ext)).contains("\"valueCodeableReference\":{\"concept\"");
    }

    @Test
    void extensionValuePositiveIntRoundTrip() {
        Extension ext = new Extension("https://helex.org/fhir/StructureDefinition/demo").setValuePositiveInt(3);
        assertRoundTrip(ext, Extension.class);
        assertThat(ForgeMapper.toJson(ext)).contains("\"valuePositiveInt\":3");
        assertThat(ext.validate(null)).isEmpty();
        assertThat(ext.setValueInteger(3).validate(null))
                .as("two values are one too many")
                .extracting(e -> e.code())
                .contains("ext-1");
    }

    @Test
    void elementDefinitionBindingRoundTrip() {
        ElementDefinition ed = new ElementDefinition()
                .setPath("CodeSystem.concept.property")
                .setSliceName("status")
                .setMin(0)
                .setMax("*")
                .setShort_("Lifecycle status")
                .setBinding(new ElementDefinition.Binding()
                        .setStrength("required")
                        .setValueSet("http://example.org/ValueSet/status")
                        .addAdditional(new ElementDefinition.Additional()
                                .setPurpose("ui")
                                .setValueSet("http://example.org/ValueSet/status-ui")
                                .setShortDoco("Pick-list subset")
                                .setAny(false)
                                .addUsage(new UsageContext()
                                        .setCode(new Coding()
                                                .setSystem("http://terminology.hl7.org/CodeSystem/usage-context-type")
                                                .setCode("workflow")))));
        assertRoundTrip(ed, ElementDefinition.class);
    }

    @Test
    void elementDefinitionChoiceValuesRoundTrip() {
        ElementDefinition ed = new ElementDefinition()
                .setPath("Observation.valueString")
                .setFixedUri("http://example.org/fixed")
                .setExample(List.of(
                        new ElementDefinition.Example().setLabel("General").setValueCode("final")))
                .setMinValueInteger64(-9007199254740993L)
                .setMaxLength(64);
        assertRoundTrip(ed, ElementDefinition.class);
        String json = ForgeMapper.toJson(ed);
        assertThat(json)
                .contains("\"fixedUri\":\"http://example.org/fixed\"")
                .contains("\"valueCode\":\"final\"")
                .contains("\"minValueInteger64\"")
                .contains("\"maxLength\":64");
        ElementDefinition back = ForgeMapper.fromJson(json, ElementDefinition.class);
        assertThat(back.getFixedUri()).isEqualTo("http://example.org/fixed");
        assertThat(back.getExample().getFirst().getValueCode()).isEqualTo("final");
        assertThat(back.getMinValueInteger64()).isEqualTo(-9007199254740993L);
        assertThat(back.getMaxLength()).isEqualTo(64);
    }

    @Test
    void elementDefinitionShortUsesTheFhirWireName() {
        String json = ForgeMapper.toJson(new ElementDefinition().setShort_("Display name"));
        assertThat(json).contains("\"short\"").doesNotContain("short_");
        // JSON persisted under the accidental short_ spelling stays readable.
        ElementDefinition legacy = ForgeMapper.fromJson("{\"short_\":\"Old spelling\"}", ElementDefinition.class);
        assertThat(legacy.getShort_()).isEqualTo("Old spelling");
    }

    @Test
    void spaceRoundTripWithLocalizedNamesAndServerList() {
        Space space = new Space()
                .setCode("ee-cls")
                .setNames(
                        new LocalizedName().add("et", "Eesti klassifikaatorid").add("en", "Estonian classifications"))
                .setDescription(new LocalizedName().add("en", "National classification systems"))
                .setActive(true)
                .setShared(false)
                .setGlobalSearch(true)
                .setServers(List.of("tx-primary", "tx-secondary"));
        space.setId("123");
        assertRoundTrip(space, Space.class);
    }

    @Test
    void triggerDefinitionRoundTrip() {
        TriggerDefinition named = TriggerDefinition.namedEvent("Admission")
                .setCode(new CodeableConcept().setText("patient admitted"))
                .setSubscriptionTopic("http://example.org/SubscriptionTopic/admission");
        assertRoundTrip(named, TriggerDefinition.class);

        TriggerDefinition periodic = new TriggerDefinition("periodic")
                .setTimingTiming(new Timing()
                        .setRepeat(new Timing.Repeat().setFrequency(1).setPeriodUnit("d")));
        assertRoundTrip(periodic, TriggerDefinition.class);

        TriggerDefinition data = new TriggerDefinition("data-changed")
                .addData(new DataRequirement()
                        .setType("Observation")
                        .setCodeFilter(List.of(new DataRequirement.CodeFilter()
                                .setPath("code")
                                .setValueSet("http://example.org/ValueSet/bp"))))
                .setCondition(new Expression().setLanguage("text/fhirpath").setExpression("%current.value > 140"));
        String json = ForgeMapper.toJson(data);
        assertThat(json).contains("\"data\"").contains("\"condition\"").doesNotContain("timing");
        assertRoundTrip(data, TriggerDefinition.class);
    }

    @Test
    void attachmentR5MediaFieldsRoundTrip() {
        Attachment photo = Attachment.url("http://example.org/scan.png", "image/png")
                .setHeight(1080)
                .setWidth(1920)
                .setFrames(2)
                .setDuration(new BigDecimal("12.5"))
                .setPages(3);
        String json = ForgeMapper.toJson(photo);
        assertThat(json)
                .contains("\"height\":1080")
                .contains("\"duration\":12.5")
                .contains("\"pages\":3");
        assertRoundTrip(photo, Attachment.class);
    }

    @Test
    void dataRequirementSubjectReferenceIsAReference() {
        DataRequirement dr =
                new DataRequirement().setType("Observation").setSubjectReference(new Reference("Group/adults"));
        String json = ForgeMapper.toJson(dr);
        assertThat(json).contains("\"subjectReference\":{\"reference\":\"Group/adults\"}");
        assertRoundTrip(dr, DataRequirement.class);
    }

    @Test
    void marketingStatusRoundTrip() {
        MarketingStatus status = new MarketingStatus()
                .setCountry(new CodeableConcept()
                        .addCoding(
                                new Coding().setSystem("urn:iso:std:iso:3166").setCode("EE")))
                .setStatus(new CodeableConcept().setText("active"))
                .setDateRange(new Period().setStart(OffsetDateTime.of(2024, 1, 1, 0, 0, 0, 0, ZoneOffset.UTC)))
                .setRestoreDate(OffsetDateTime.of(2025, 6, 1, 0, 0, 0, 0, ZoneOffset.UTC));
        assertRoundTrip(status, MarketingStatus.class);
    }

    @Test
    void productShelfLifeRoundTripHoldsTheR5ChoiceAndTheR4Period() {
        ProductShelfLife r5 = new ProductShelfLife()
                .setType(new CodeableConcept().setText("after first opening"))
                .setPeriodDuration(new Duration(new BigDecimal("28"), "d"))
                .addSpecialPrecautionsForStorage(new CodeableConcept().setText("store below 25 C"));
        assertRoundTrip(r5, ProductShelfLife.class);

        ProductShelfLife r4 = ForgeMapper.fromJson(
                "{\"identifier\":{\"value\":\"psl-1\"},\"type\":{\"text\":\"unopened\"},"
                        + "\"period\":{\"value\":24,\"unit\":\"mo\"}}",
                ProductShelfLife.class);
        assertThat(r4.getIdentifier().getValue()).isEqualTo("psl-1");
        assertThat(r4.getPeriod().getUnit()).isEqualTo("mo");
        assertRoundTrip(r4, ProductShelfLife.class);
    }

    @Test
    void contributorRoundTripAlsoAsAnExtensionValue() {
        Contributor author =
                new Contributor().setType("author").setName("Tamm").addContact(new ContactDetail().setName("Tamm"));
        assertRoundTrip(author, Contributor.class);

        Extension ext = new Extension("http://example.org/by").setValueContributor(author);
        assertThat(ForgeMapper.toJson(ext)).contains("\"valueContributor\"");
        assertRoundTrip(ext, Extension.class);
    }

    @Test
    void prodCharacteristicRoundTrip() {
        ProdCharacteristic pc = new ProdCharacteristic()
                .setHeight(new Quantity().setValue(new BigDecimal("12")).setUnit("mm"))
                .setShape("round")
                .addColor("white")
                .addImprint("A1")
                .addImage(Attachment.url("http://example.org/tablet.png"))
                .setScoring(new CodeableConcept().setText("none"));
        assertRoundTrip(pc, ProdCharacteristic.class);
    }

    @Test
    void substanceAmountRoundTripWithItsReferenceRange() {
        SubstanceAmount amount = new SubstanceAmount()
                .setAmountQuantity(new Quantity().setValue(new BigDecimal("5")).setUnit("mg"))
                .setAmountType(new CodeableConcept().setText("average"))
                .setAmountText("approximately")
                .setReferenceRange(new SubstanceAmount.ReferenceRange()
                        .setLowLimit(
                                new Quantity().setValue(new BigDecimal("4")).setUnit("mg"))
                        .setHighLimit(
                                new Quantity().setValue(new BigDecimal("6")).setUnit("mg")));
        assertRoundTrip(amount, SubstanceAmount.class);
    }

    @Test
    void populationRoundTrip() {
        Population population = new Population()
                .setAgeRange(new Range()
                        .setLow(new Quantity().setValue(new BigDecimal("18")).setUnit("a"))
                        .setHigh(new Quantity().setValue(new BigDecimal("65")).setUnit("a")))
                .setGender(new CodeableConcept().setText("female"))
                .setPhysiologicalCondition(new CodeableConcept().setText("pregnant"));
        assertRoundTrip(population, Population.class);
    }

    private static <T> void assertRoundTrip(T value, Class<T> type) {
        String json = ForgeMapper.toJson(value);
        T back = ForgeMapper.fromJson(json, type);
        String json2 = ForgeMapper.toJson(back);
        assertThat(json2).isEqualTo(json);
    }

    @Test
    void theDatatypesR6AddsRoundTrip() {
        RelativeTime start = new RelativeTime()
                .setContextCode(new CodeableConcept().setText("surgery"))
                .setOffsetDuration(duration("2", "d"));
        assertRoundTrip(start, RelativeTime.class);

        DosageSafety safety = new DosageSafety()
                .setDoseLimit(List.of(new DosageSafety.DoseLimit()
                        .setValueQuantity(new Quantity()
                                .setValue(new java.math.BigDecimal("4"))
                                .setUnit("g"))
                        .setScope("period")
                        .setPeriod(duration("1", "d"))))
                .setIfExceeded("stop");
        assertRoundTrip(safety, DosageSafety.class);

        DosageCondition condition = new DosageCondition()
                .setCode(new CodeableConcept().setText("weight"))
                .setOperation("gt")
                .setValueQuantity(
                        new Quantity().setValue(new java.math.BigDecimal("50")).setUnit("kg"));
        assertRoundTrip(condition, DosageCondition.class);

        DosageDetails details = new DosageDetails()
                .setRenderedInstruction("one tablet daily")
                .setStep(List.of(new DosageDetails.Step()
                        .setStart(start)
                        .setComponent(List.of(new Dosage.R6().setText("one tablet")))
                        .setSafety(safety)));
        assertRoundTrip(details, DosageDetails.class);
    }

    @Test
    void anR6DosageIsOfTheR6ClassWhereItsSiteIsACodeableReference() {
        String json = "{\"resourceType\":\"MedicationRequest\",\"status\":\"active\",\"intent\":\"order\","
                + "\"medication\":{\"concept\":{\"text\":\"x\"}},\"subject\":{\"reference\":\"Patient/1\"},"
                + "\"dosageInstruction\":{\"renderedInstruction\":\"daily\",\"step\":[{\"component\":[{"
                + "\"condition\":[{\"code\":{\"text\":\"pain\"}}],\"text\":\"one\","
                + "\"site\":{\"concept\":{\"text\":\"arm\"}},"
                + "\"doseAndRate\":[{\"doseExpression\":{\"language\":\"text/cql\",\"expression\":\"1\"}}]}]}]}}";

        org.helex.forge.resource.Resource read =
                ForgeMapper.readResource(json, org.helex.forge.registry.FhirVersion.R6);

        assertThat(read).isExactlyInstanceOf(org.helex.forge.resource.MedicationRequest.R6.class);
        Dosage.R6 dosage = ((org.helex.forge.resource.MedicationRequest.R6) read)
                .getDosageInstruction()
                .getStep()
                .get(0)
                .getComponent()
                .get(0);
        assertThat(dosage.getSite().getConcept().getText()).isEqualTo("arm");
        assertThat(dosage.getDoseAndRate().get(0).getDoseExpression().getExpression())
                .isEqualTo("1");
        tools.jackson.databind.ObjectMapper plain = new tools.jackson.databind.ObjectMapper();
        assertThat(plain.readTree(ForgeMapper.writeResource(read))).isEqualTo(plain.readTree(json));
    }

    private static Duration duration(String value, String unit) {
        Duration d = new Duration();
        d.setValue(new java.math.BigDecimal(value)).setUnit(unit);
        return d;
    }
}
