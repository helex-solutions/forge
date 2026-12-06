package org.helex.forge.convert;

import static org.helex.forge.convert.Conversions.R4_IN_R5;
import static org.helex.forge.convert.Conversions.R5_IN_R4;
import static org.helex.forge.convert.Conversions.add;
import static org.helex.forge.convert.Conversions.base;
import static org.helex.forge.convert.Conversions.carried;
import static org.helex.forge.convert.Conversions.codeableReference;
import static org.helex.forge.convert.Conversions.empty;
import static org.helex.forge.convert.Conversions.extension;
import static org.helex.forge.convert.Conversions.orNull;
import static org.helex.forge.convert.Conversions.plain;
import static org.helex.forge.convert.Conversions.primitive;
import static org.helex.forge.convert.Conversions.stands;
import static org.helex.forge.convert.Conversions.sub;
import static org.helex.forge.convert.Conversions.take;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Element;
import org.helex.forge.datatype.Extension;
import org.helex.forge.datatype.Reference;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.registry.FhirVersion;
import org.helex.forge.resource.Encounter;

/**
 * Encounter between R4 and R5.
 *
 * <p>Of the 23 elements R4 gives an Encounter, 12 are in R5 unchanged and go across as they are.
 * The rest, as HL7's element map between the two releases has them:
 *
 * <table>
 *   <caption>What is not the same in both</caption>
 *   <tr><th>R4</th><th>R5</th><th>How</th></tr>
 *   <tr><td>{@code period}</td><td>{@code actualPeriod}</td><td>renamed</td></tr>
 *   <tr><td>{@code participant.individual}</td><td>{@code participant.actor}</td><td>renamed</td></tr>
 *   <tr><td>{@code location.physicalType}</td><td>{@code location.form}</td><td>renamed</td></tr>
 *   <tr><td>{@code hospitalization}</td><td>{@code admission}, and {@code dietPreference}, {@code
 *       specialCourtesy}, {@code specialArrangement} beside it</td><td>renamed, three elements moved up</td></tr>
 *   <tr><td>{@code reasonCode}, {@code reasonReference}</td><td>{@code reason.value}</td><td>one
 *       {@code reason} per code, then one per reference</td></tr>
 *   <tr><td>{@code class}: one Coding</td><td>{@code class}: CodeableConcepts</td><td>the coding of
 *       one concept</td></tr>
 *   <tr><td>{@code serviceType}: one CodeableConcept</td><td>{@code serviceType}:
 *       CodeableReferences</td><td>the concept of one</td></tr>
 *   <tr><td>{@code diagnosis.condition}: one Reference</td><td>CodeableReferences</td><td>the
 *       reference of one</td></tr>
 *   <tr><td>{@code diagnosis.use}: one</td><td>many</td><td>the first</td></tr>
 *   <tr><td>{@code status}</td><td>{@code status}</td><td>the code HL7's map gives</td></tr>
 *   <tr><td>{@code statusHistory}, {@code classHistory}, {@code diagnosis.rank}</td><td>—</td><td>R4
 *       only: an extension in R5</td></tr>
 *   <tr><td>—</td><td>{@code subjectStatus}, {@code careTeam}, {@code plannedStartDate}, {@code
 *       plannedEndDate}</td><td>R5 only: an extension in R4</td></tr>
 * </table>
 *
 * <p>Where the R5 value is more than the R4 element holds — a class with a text, two service
 * types, a condition given as a concept, a reason with a use — the R4 element takes what fits and
 * an extension on it carries the R5 value. HL7's cross-version package defines that extension for
 * one value: a {@code Reference} beside {@code serviceType}, a {@code CodeableConcept} beside
 * {@code diagnosis.condition}, a {@code CodeableConcept} on {@code class}. For several values, for
 * a whole {@code reason} and for a second {@code diagnosis.use} it defines none; there the
 * converter follows its URL pattern and its way of writing a datatype a release lacks, and the
 * report says so. HL7's map has no R4 code for the status {@code discontinued}; {@code unknown} is
 * this converter's choice.
 *
 * <p><b>There and back.</b> A resource converted to the other release and back is the resource
 * that was sent, when it did not already carry cross-version extensions of its own; that is what
 * {@code RoundTripCorpus} measures. The way back takes only an extension in the form the way out
 * writes. One in another form — with an id, a second where the element holds one, a value of
 * another type — stays an extension: it is not lost, and it is not read as the element. A resource
 * that came with such extensions may come back with its extensions in another order.
 *
 * <p><b>Not carried yet:</b> {@code virtualService} (R5) is reported as dropped, though HL7 defines
 * an extension for it.
 */
public final class EncounterR4R5 {

    private static final String STATUS = "Encounter.status";
    private static final String STATUS_HISTORY = "Encounter.statusHistory";
    private static final String CLASS = "Encounter.class";
    private static final String CLASS_HISTORY = "Encounter.classHistory";
    private static final String SERVICE_TYPE = "Encounter.serviceType";
    private static final String REASON = "Encounter.reason";
    private static final String CONDITION = "Encounter.diagnosis.condition";
    private static final String USE = "Encounter.diagnosis.use";
    private static final String RANK = "Encounter.diagnosis.rank";
    private static final String SUBJECT_STATUS = "Encounter.subjectStatus";
    private static final String CARE_TEAM = "Encounter.careTeam";
    private static final String PLANNED_START = "Encounter.plannedStartDate";
    private static final String PLANNED_END = "Encounter.plannedEndDate";

    /** R4's codes that R5 writes otherwise. A code not here is the same in both. */
    private static final Map<String, String> STATUS_TO_R5 =
            Map.of("arrived", "planned", "triaged", "in-progress", "onleave", "on-hold", "finished", "completed");

    /** R5's codes that R4 writes otherwise; {@code discontinued} has no counterpart in HL7's map. */
    private static final Map<String, String> STATUS_TO_R4 =
            Map.of("on-hold", "onleave", "completed", "finished", "discharged", "finished", "discontinued", "unknown");

    private EncounterR4R5() {}

    // =======================================================================================
    // R4 → R5
    // =======================================================================================

    public static Encounter.R5 toR5(Encounter.R4 source, ConversionReport report) {
        Encounter.R4 from = Conversions.copy(source);
        Encounter.R5 to = new Encounter.R5();
        base(from, to, FhirVersion.R4, FhirVersion.R5, report);

        to.setIdentifier(from.getIdentifier());
        statusToR5(from, to, report);
        to.setClass_(classToR5(from.getClass_()));
        to.setPriority(from.getPriority());
        to.setType(from.getType());
        to.setServiceType(serviceTypeToR5(from.getServiceType()));
        to.setSubject(from.getSubject());
        to.setEpisodeOfCare(from.getEpisodeOfCare());
        to.setBasedOn(from.getBasedOn());
        to.setPartOf(from.getPartOf());
        to.setServiceProvider(from.getServiceProvider());
        to.setAppointment(from.getAppointment());
        to.setActualPeriod(from.getPeriod());
        to.setLength(from.getLength());
        to.setAccount(from.getAccount());

        if (from.getParticipant() != null) {
            for (Encounter.R4.Participant participant : from.getParticipant()) {
                to.setParticipant(add(
                        to.getParticipant(),
                        base(participant, new Encounter.R5.Participant())
                                .setType(participant.getType())
                                .setPeriod(participant.getPeriod())
                                .setActor(participant.getIndividual())));
            }
        }
        reasonToR5(from, to);
        if (from.getDiagnosis() != null) {
            for (Encounter.R4.Diagnosis diagnosis : from.getDiagnosis()) {
                to.setDiagnosis(add(to.getDiagnosis(), diagnosisToR5(diagnosis, report)));
            }
        }
        Encounter.R4.Hospitalization stay = from.getHospitalization();
        if (stay != null) {
            to.setDietPreference(stay.getDietPreference());
            to.setSpecialCourtesy(stay.getSpecialCourtesy());
            to.setSpecialArrangement(stay.getSpecialArrangement());
            Encounter.R5.Admission admission = base(stay, new Encounter.R5.Admission())
                    .setPreAdmissionIdentifier(stay.getPreAdmissionIdentifier())
                    .setOrigin(stay.getOrigin())
                    .setAdmitSource(stay.getAdmitSource())
                    .setReAdmission(stay.getReAdmission())
                    .setDestination(stay.getDestination())
                    .setDischargeDisposition(stay.getDischargeDisposition());
            // A hospitalization that held only the three elements R5 moved up leaves no admission.
            if (!(plain(admission)
                    && admission.getModifierExtension() == null
                    && admission.getPreAdmissionIdentifier() == null
                    && admission.getOrigin() == null
                    && admission.getAdmitSource() == null
                    && admission.getReAdmission() == null
                    && admission.getDestination() == null
                    && admission.getDischargeDisposition() == null)) {
                to.setAdmission(admission);
            }
        }
        if (from.getLocation() != null) {
            for (Encounter.R4.Location location : from.getLocation()) {
                Encounter.R5.Location there = base(location, new Encounter.R5.Location())
                        .setLocation(location.getLocation())
                        .setStatus(location.getStatus())
                        .setForm(location.getPhysicalType())
                        .setPeriod(location.getPeriod());
                primitive(location, "status", there, "status", location.getStatus());
                to.setLocation(add(to.getLocation(), there));
            }
        }

        // What R4 has and R5 has not: an extension, in R4's order.
        List<Extension> extensions = to.getExtension();
        if (from.getStatusHistory() != null) {
            for (Encounter.R4.StatusHistory history : from.getStatusHistory()) {
                Extension carried = extension(R4_IN_R5 + STATUS_HISTORY);
                carried.setId(history.getId());
                if (history.getStatus() != null || history.getPrimitiveElement("status") != null) {
                    Extension status = extension("status").setValueCode(history.getStatus());
                    primitive(history, "status", status, "valueCode", history.getStatus());
                    carried.addExtension(status);
                }
                if (history.getPeriod() != null) {
                    carried.addExtension(extension("period").setValuePeriod(history.getPeriod()));
                }
                rest(history.getExtension(), history.getModifierExtension(), carried, STATUS_HISTORY, report);
                extensions = add(extensions, carried);
                report.carried(STATUS_HISTORY, carried.getUrl());
            }
        }
        if (from.getClassHistory() != null) {
            for (Encounter.R4.ClassHistory history : from.getClassHistory()) {
                Extension carried = extension(R4_IN_R5 + CLASS_HISTORY);
                carried.setId(history.getId());
                if (history.getClass_() != null) {
                    carried.addExtension(extension("class").setValueCoding(history.getClass_()));
                }
                if (history.getPeriod() != null) {
                    carried.addExtension(extension("period").setValuePeriod(history.getPeriod()));
                }
                rest(history.getExtension(), history.getModifierExtension(), carried, CLASS_HISTORY, report);
                extensions = add(extensions, carried);
                report.carried(CLASS_HISTORY, carried.getUrl());
            }
        }

        // What an earlier conversion from R5 left as extensions: back where it came from. Only an
        // extension in the form that conversion writes is taken; any other stays an extension.
        for (Extension carried : take(
                extensions,
                R5_IN_R4 + SUBJECT_STATUS,
                1,
                extension -> valueOnly(extension, extension.getValueCodeableConcept()))) {
            to.setSubjectStatus(carried.getValueCodeableConcept());
        }
        for (Extension carried : take(
                extensions,
                R5_IN_R4 + CARE_TEAM,
                Integer.MAX_VALUE,
                extension -> valueOnly(extension, extension.getValueReference()))) {
            to.setCareTeam(add(to.getCareTeam(), carried.getValueReference()));
        }
        for (Extension carried : take(extensions, R5_IN_R4 + PLANNED_START, 1, EncounterR4R5::dateTimeOnly)) {
            to.setPlannedStartDate(carried.getValueDateTime());
            primitive(carried, "valueDateTime", to, "plannedStartDate", carried.getValueDateTime());
        }
        for (Extension carried : take(extensions, R5_IN_R4 + PLANNED_END, 1, EncounterR4R5::dateTimeOnly)) {
            to.setPlannedEndDate(carried.getValueDateTime());
            primitive(carried, "valueDateTime", to, "plannedEndDate", carried.getValueDateTime());
        }
        to.setExtension(orNull(extensions));

        Conversions.valuesToR5(to);
        return to;
    }

    private static void statusToR5(Encounter.R4 from, Encounter.R5 to, ConversionReport report) {
        String code = from.getStatus();
        Element companion = from.getPrimitiveElement("status");
        // The R5 code an earlier conversion could not write in R4 — while the status is still the
        // one that conversion wrote. A status changed since says more than the extension does.
        List<Extension> kept = companion == null
                ? List.of()
                : take(
                        companion.getExtension(),
                        R5_IN_R4 + STATUS,
                        1,
                        kept5 -> valueOnly(kept5, kept5.getValueCode())
                                && STATUS_TO_R4
                                        .getOrDefault(kept5.getValueCode(), kept5.getValueCode())
                                        .equals(code));
        if (!kept.isEmpty()) {
            to.setStatus(kept.get(0).getValueCode());
        } else {
            to.setStatus(code == null ? null : STATUS_TO_R5.getOrDefault(code, code));
            if ("arrived".equals(code) || "triaged".equals(code)) {
                // planned and in-progress come back as themselves, so these two say what they were.
                companion = companion == null ? new Element() : companion;
                companion.addExtension(extension(R4_IN_R5 + STATUS).setValueCode(code));
                report.approximated(STATUS, code + " written as " + to.getStatus());
            }
        }
        companion(to, "status", companion);
    }

    /** Sets a primitive's companion unless nothing is left in it. */
    private static void companion(org.helex.forge.datatype.Any owner, String field, Element companion) {
        if (companion == null) {
            return;
        }
        companion.setExtension(orNull(companion.getExtension()));
        if (companion.getId() != null || companion.getExtension() != null) {
            owner.setPrimitiveElement(field, companion);
        }
    }

    private static List<CodeableConcept> classToR5(Coding coding) {
        if (coding == null) {
            return null;
        }
        List<Extension> carried = take(
                coding.getExtension(),
                R5_IN_R4 + CLASS,
                Integer.MAX_VALUE,
                extension -> valueOnly(extension, extension.getValueCodeableConcept()));
        coding.setExtension(orNull(coding.getExtension()));
        List<CodeableConcept> concepts = new ArrayList<>();
        carried.forEach(extension -> concepts.add(extension.getValueCodeableConcept()));
        // The coding is what R4 could show of the first concept. When it says something else, or
        // nothing was carried, it is a concept of its own.
        boolean shown = !concepts.isEmpty()
                && (nothingIn(coding)
                        || (concepts.get(0).getCoding() != null
                                && !concepts.get(0).getCoding().isEmpty()
                                && same(coding, concepts.get(0).getCoding().get(0))));
        if (!shown) {
            concepts.add(0, new CodeableConcept().setCoding(add(null, coding)));
        }
        return concepts;
    }

    private static List<CodeableReference> serviceTypeToR5(CodeableConcept serviceType) {
        if (serviceType == null) {
            return null;
        }
        List<Extension> whole = take(
                serviceType.getExtension(), R5_IN_R4 + SERVICE_TYPE, Integer.MAX_VALUE, EncounterR4R5::standsForOne);
        List<Extension> references = take(
                serviceType.getExtension(),
                R5_IN_R4 + SERVICE_TYPE,
                Integer.MAX_VALUE,
                extension -> valueOnly(extension, extension.getValueReference()));
        serviceType.setExtension(orNull(serviceType.getExtension()));
        List<CodeableReference> all = new ArrayList<>();
        if (!whole.isEmpty()) {
            whole.forEach(extension -> all.add(whole(extension)));
            // The concept is what R4 could show of the first value; one that says something else
            // is a value of its own.
            if (!empty(serviceType) && !same(serviceType, all.get(0).getConcept())) {
                all.add(0, new CodeableReference().setConcept(serviceType));
            }
        } else {
            // HL7's form: the concept in the element, the reference beside it.
            CodeableReference first = new CodeableReference().setConcept(serviceType);
            if (!references.isEmpty()) {
                first.setConcept(empty(serviceType) ? null : serviceType)
                        .setReference(references.remove(0).getValueReference());
            }
            all.add(first);
        }
        references.forEach(extension -> all.add(new CodeableReference().setReference(extension.getValueReference())));
        return all;
    }

    private static void reasonToR5(Encounter.R4 from, Encounter.R5 to) {
        List<Encounter.R5.Reason> reasons = new ArrayList<>();
        List<Extension> extensions = to.getExtension();
        for (Extension carried :
                take(extensions, R5_IN_R4 + REASON, Integer.MAX_VALUE, extension -> extension.getExtension() != null)) {
            Encounter.R5.Reason reason = new Encounter.R5.Reason();
            reason.setId(carried.getId());
            List<Extension> rest = new ArrayList<>();
            for (Extension part : carried.getExtension() == null ? List.<Extension>of() : carried.getExtension()) {
                if ("use".equals(part.getUrl()) && valueOnly(part, part.getValueCodeableConcept())) {
                    reason.setUse(add(reason.getUse(), part.getValueCodeableConcept()));
                } else if ("value".equals(part.getUrl()) && standsForOne(part)) {
                    reason.setValue(add(reason.getValue(), whole(part)));
                } else {
                    rest.add(part);
                }
            }
            reason.setExtension(orNull(rest));
            reasons.add(reason);
        }
        to.setExtension(orNull(extensions));
        if (from.getReasonCode() != null) {
            for (CodeableConcept code : from.getReasonCode()) {
                reasons.add(new Encounter.R5.Reason().setValue(add(null, new CodeableReference().setConcept(code))));
            }
        }
        if (from.getReasonReference() != null) {
            for (Reference reference : from.getReasonReference()) {
                reasons.add(
                        new Encounter.R5.Reason().setValue(add(null, new CodeableReference().setReference(reference))));
            }
        }
        to.setReason(orNull(reasons));
    }

    private static Encounter.R5.Diagnosis diagnosisToR5(Encounter.R4.Diagnosis diagnosis, ConversionReport report) {
        Encounter.R5.Diagnosis to = base(diagnosis, new Encounter.R5.Diagnosis());
        List<Extension> extensions = to.getExtension();

        Reference condition = diagnosis.getCondition();
        if (condition != null) {
            List<Extension> whole = take(
                    condition.getExtension(), R5_IN_R4 + CONDITION, Integer.MAX_VALUE, EncounterR4R5::standsForOne);
            List<Extension> concepts = take(
                    condition.getExtension(),
                    R5_IN_R4 + CONDITION,
                    Integer.MAX_VALUE,
                    extension -> valueOnly(extension, extension.getValueCodeableConcept()));
            condition.setExtension(orNull(condition.getExtension()));
            List<CodeableReference> all = new ArrayList<>();
            if (!whole.isEmpty()) {
                whole.forEach(extension -> all.add(whole(extension)));
                // The reference is what R4 could show of the first value; one that says something
                // else is a value of its own.
                if (!empty(condition) && !same(condition, all.get(0).getReference())) {
                    all.add(0, new CodeableReference().setReference(condition));
                }
            } else {
                // HL7's form: the reference in the element, the concept beside it.
                CodeableReference first = new CodeableReference().setReference(condition);
                if (!concepts.isEmpty()) {
                    first.setReference(empty(condition) ? null : condition)
                            .setConcept(concepts.remove(0).getValueCodeableConcept());
                }
                all.add(first);
            }
            concepts.forEach(
                    extension -> all.add(new CodeableReference().setConcept(extension.getValueCodeableConcept())));
            to.setCondition(all);
        }
        if (diagnosis.getUse() != null) {
            to.setUse(add(null, diagnosis.getUse()));
        }
        for (Extension more : take(
                extensions,
                R5_IN_R4 + USE,
                Integer.MAX_VALUE,
                extension -> valueOnly(extension, extension.getValueCodeableConcept()))) {
            to.setUse(add(to.getUse(), more.getValueCodeableConcept()));
        }
        // A rank that has only a companion — a reason why it is absent — is carried too.
        if (diagnosis.getRank() != null || diagnosis.getPrimitiveElement("rank") != null) {
            Extension rank = extension(R4_IN_R5 + RANK).setValuePositiveInt(diagnosis.getRank());
            primitive(diagnosis, "rank", rank, "valuePositiveInt", diagnosis.getRank());
            extensions = add(extensions, rank);
            report.carried(RANK, rank.getUrl());
        }
        to.setExtension(orNull(extensions));
        return to;
    }

    // =======================================================================================
    // R5 → R4
    // =======================================================================================

    public static Encounter.R4 toR4(Encounter.R5 source, ConversionReport report) {
        Encounter.R5 from = Conversions.copy(source);
        Conversions.valuesToR4(from, report);
        Encounter.R4 to = new Encounter.R4();
        base(from, to, FhirVersion.R5, FhirVersion.R4, report);
        List<Extension> extensions = to.getExtension();

        to.setIdentifier(from.getIdentifier());
        statusToR4(from, to, report);
        to.setClass_(classToR4(from.getClass_(), report));
        to.setType(from.getType());
        to.setServiceType(serviceTypeToR4(from.getServiceType(), report));
        to.setPriority(from.getPriority());
        to.setSubject(from.getSubject());
        to.setEpisodeOfCare(from.getEpisodeOfCare());
        to.setBasedOn(from.getBasedOn());
        to.setAppointment(from.getAppointment());
        to.setPeriod(from.getActualPeriod());
        to.setLength(from.getLength());
        to.setAccount(from.getAccount());
        to.setServiceProvider(from.getServiceProvider());
        to.setPartOf(from.getPartOf());

        if (from.getParticipant() != null) {
            for (Encounter.R5.Participant participant : from.getParticipant()) {
                to.setParticipant(add(
                        to.getParticipant(),
                        base(participant, new Encounter.R4.Participant())
                                .setType(participant.getType())
                                .setPeriod(participant.getPeriod())
                                .setIndividual(participant.getActor())));
            }
        }
        extensions = reasonToR4(from, to, extensions, report);
        if (from.getDiagnosis() != null) {
            for (Encounter.R5.Diagnosis diagnosis : from.getDiagnosis()) {
                to.setDiagnosis(add(to.getDiagnosis(), diagnosisToR4(diagnosis, report)));
            }
        }
        Encounter.R5.Admission admission = from.getAdmission();
        if (admission != null
                || from.getDietPreference() != null
                || from.getSpecialCourtesy() != null
                || from.getSpecialArrangement() != null) {
            Encounter.R4.Hospitalization stay = admission == null
                    ? new Encounter.R4.Hospitalization()
                    : base(admission, new Encounter.R4.Hospitalization())
                            .setPreAdmissionIdentifier(admission.getPreAdmissionIdentifier())
                            .setOrigin(admission.getOrigin())
                            .setAdmitSource(admission.getAdmitSource())
                            .setReAdmission(admission.getReAdmission())
                            .setDestination(admission.getDestination())
                            .setDischargeDisposition(admission.getDischargeDisposition());
            stay.setDietPreference(from.getDietPreference());
            stay.setSpecialCourtesy(from.getSpecialCourtesy());
            stay.setSpecialArrangement(from.getSpecialArrangement());
            to.setHospitalization(stay);
        }
        if (from.getLocation() != null) {
            for (Encounter.R5.Location location : from.getLocation()) {
                Encounter.R4.Location there = base(location, new Encounter.R4.Location())
                        .setLocation(location.getLocation())
                        .setStatus(location.getStatus())
                        .setPhysicalType(location.getForm())
                        .setPeriod(location.getPeriod());
                primitive(location, "status", there, "status", location.getStatus());
                to.setLocation(add(to.getLocation(), there));
            }
        }

        // What an earlier conversion from R4 left as extensions: back where it came from.
        for (Extension carried : take(
                extensions,
                R4_IN_R5 + STATUS_HISTORY,
                Integer.MAX_VALUE,
                extension -> extension.getExtension() != null)) {
            Encounter.R4.StatusHistory history = new Encounter.R4.StatusHistory();
            history.setId(carried.getId());
            Extension status = sub(carried, "status");
            Extension period = sub(carried, "period");
            if (status != null) {
                history.setStatus(status.getValueCode());
                primitive(status, "valueCode", history, "status", status.getValueCode());
            }
            if (period != null) {
                history.setPeriod(period.getValuePeriod());
            }
            history.setExtension(others(carried, status, period));
            to.setStatusHistory(add(to.getStatusHistory(), history));
        }
        for (Extension carried : take(
                extensions,
                R4_IN_R5 + CLASS_HISTORY,
                Integer.MAX_VALUE,
                extension -> extension.getExtension() != null)) {
            Encounter.R4.ClassHistory history = new Encounter.R4.ClassHistory();
            history.setId(carried.getId());
            Extension coding = sub(carried, "class");
            Extension period = sub(carried, "period");
            if (coding != null) {
                history.setClass_(coding.getValueCoding());
            }
            if (period != null) {
                history.setPeriod(period.getValuePeriod());
            }
            history.setExtension(others(carried, coding, period));
            to.setClassHistory(add(to.getClassHistory(), history));
        }

        // What R5 has and R4 has not: an extension, in R5's order.
        if (from.getSubjectStatus() != null) {
            extensions = add(
                    extensions, extension(R5_IN_R4 + SUBJECT_STATUS).setValueCodeableConcept(from.getSubjectStatus()));
            report.carried(SUBJECT_STATUS, R5_IN_R4 + SUBJECT_STATUS);
        }
        if (from.getCareTeam() != null) {
            for (Reference team : from.getCareTeam()) {
                extensions = add(extensions, extension(R5_IN_R4 + CARE_TEAM).setValueReference(team));
                report.carried(CARE_TEAM, R5_IN_R4 + CARE_TEAM);
            }
        }
        if (from.getPlannedStartDate() != null || from.getPrimitiveElement("plannedStartDate") != null) {
            Extension planned = extension(R5_IN_R4 + PLANNED_START).setValueDateTime(from.getPlannedStartDate());
            primitive(from, "plannedStartDate", planned, "valueDateTime", from.getPlannedStartDate());
            extensions = add(extensions, planned);
            report.carried(PLANNED_START, planned.getUrl());
        }
        if (from.getPlannedEndDate() != null || from.getPrimitiveElement("plannedEndDate") != null) {
            Extension planned = extension(R5_IN_R4 + PLANNED_END).setValueDateTime(from.getPlannedEndDate());
            primitive(from, "plannedEndDate", planned, "valueDateTime", from.getPlannedEndDate());
            extensions = add(extensions, planned);
            report.carried(PLANNED_END, planned.getUrl());
        }
        if (from.getVirtualService() != null && !from.getVirtualService().isEmpty()) {
            report.dropped("Encounter.virtualService", "this converter does not carry a VirtualServiceDetail yet");
        }
        to.setExtension(orNull(extensions));
        return to;
    }

    private static void statusToR4(Encounter.R5 from, Encounter.R4 to, ConversionReport report) {
        String code = from.getStatus();
        Element companion = from.getPrimitiveElement("status");
        // The R4 code an earlier conversion could not write in R5 — while the status is still the
        // one that conversion wrote.
        List<Extension> kept = companion == null
                ? List.of()
                : take(
                        companion.getExtension(),
                        R4_IN_R5 + STATUS,
                        1,
                        kept4 -> valueOnly(kept4, kept4.getValueCode())
                                && STATUS_TO_R5
                                        .getOrDefault(kept4.getValueCode(), kept4.getValueCode())
                                        .equals(code));
        if (!kept.isEmpty()) {
            to.setStatus(kept.get(0).getValueCode());
        } else {
            to.setStatus(code == null ? null : STATUS_TO_R4.getOrDefault(code, code));
            if ("discharged".equals(code) || "discontinued".equals(code)) {
                // finished and unknown come back as completed and unknown, so these two say what they
                // were. HL7's map has no R4 code for discontinued; unknown is this converter's choice.
                companion = companion == null ? new Element() : companion;
                companion.addExtension(extension(R5_IN_R4 + STATUS).setValueCode(code));
                report.approximated(STATUS, code + " written as " + to.getStatus());
            }
        }
        companion(to, "status", companion);
    }

    private static Coding classToR4(List<CodeableConcept> concepts, ConversionReport report) {
        if (concepts == null || concepts.isEmpty()) {
            return null;
        }
        CodeableConcept first = concepts.get(0);
        boolean oneCoding = concepts.size() == 1
                && plain(first)
                && first.getText() == null
                && first.getCoding() != null
                && first.getCoding().size() == 1
                && first.getCoding().get(0) != null
                && first.getCoding()
                        .get(0)
                        .getExtensions(R5_IN_R4 + CLASS)
                        .findAny()
                        .isEmpty();
        if (oneCoding) {
            return first.getCoding().get(0);
        }
        // More than a Coding holds: R4 shows the first coding, and the extension keeps all of it.
        Coding shown = first.getCoding() == null || first.getCoding().isEmpty()
                ? new Coding()
                : Conversions.copy(first.getCoding().get(0));
        for (CodeableConcept concept : concepts) {
            shown.addExtension(extension(R5_IN_R4 + CLASS).setValueCodeableConcept(concept));
        }
        report.carried(CLASS, R5_IN_R4 + CLASS + " on the Coding");
        return shown;
    }

    private static CodeableConcept serviceTypeToR4(List<CodeableReference> serviceTypes, ConversionReport report) {
        if (serviceTypes == null || serviceTypes.isEmpty()) {
            return null;
        }
        CodeableReference first = serviceTypes.get(0);
        boolean one = serviceTypes.size() == 1 && plain(first);
        boolean ours = first.getConcept() != null
                && first.getConcept()
                        .getExtensions(R5_IN_R4 + SERVICE_TYPE)
                        .findAny()
                        .isPresent();
        if (one && !ours && first.getReference() == null && first.getConcept() != null) {
            return first.getConcept();
        }
        if (one && !ours && first.getReference() != null) {
            CodeableConcept shown = first.getConcept() == null ? new CodeableConcept() : first.getConcept();
            shown.addExtension(extension(R5_IN_R4 + SERVICE_TYPE).setValueReference(first.getReference()));
            report.carried(SERVICE_TYPE + ".reference", R5_IN_R4 + SERVICE_TYPE + " on the CodeableConcept");
            return shown;
        }
        CodeableConcept shown =
                first.getConcept() == null ? new CodeableConcept() : Conversions.copy(first.getConcept());
        for (CodeableReference serviceType : serviceTypes) {
            shown.addExtension(carried(R5_IN_R4 + SERVICE_TYPE, serviceType));
        }
        report.carried(SERVICE_TYPE, R5_IN_R4 + SERVICE_TYPE + ", every value as a complex extension");
        return shown;
    }

    private static List<Extension> reasonToR4(
            Encounter.R5 from, Encounter.R4 to, List<Extension> extensions, ConversionReport report) {
        List<Encounter.R5.Reason> reasons = from.getReason();
        if (reasons == null || reasons.isEmpty()) {
            return extensions;
        }
        // R4 has a list of codes and a list of references. That holds R5's reasons exactly when
        // each is one bare concept or one bare reference, the concepts first.
        boolean fits = true;
        boolean references = false;
        for (Encounter.R5.Reason reason : reasons) {
            CodeableReference value =
                    reason.getValue() != null && reason.getValue().size() == 1
                            ? reason.getValue().get(0)
                            : null;
            boolean bare = value != null
                    && plain(reason)
                    && reason.getModifierExtension() == null
                    && (reason.getUse() == null || reason.getUse().isEmpty())
                    && plain(value)
                    && (value.getConcept() == null) != (value.getReference() == null);
            if (!bare || (references && value.getConcept() != null)) {
                fits = false;
                break;
            }
            references |= value.getReference() != null;
        }
        if (fits) {
            for (Encounter.R5.Reason reason : reasons) {
                CodeableReference value = reason.getValue().get(0);
                if (value.getConcept() != null) {
                    to.setReasonCode(add(to.getReasonCode(), value.getConcept()));
                } else {
                    to.setReasonReference(add(to.getReasonReference(), value.getReference()));
                }
            }
            return extensions;
        }
        for (Encounter.R5.Reason reason : reasons) {
            Extension carried = extension(R5_IN_R4 + REASON);
            carried.setId(reason.getId());
            if (reason.getUse() != null) {
                reason.getUse()
                        .forEach(use -> carried.addExtension(extension("use").setValueCodeableConcept(use)));
            }
            if (reason.getValue() != null) {
                reason.getValue().forEach(value -> carried.addExtension(carried("value", value)));
            }
            rest(reason.getExtension(), reason.getModifierExtension(), carried, REASON, report);
            extensions = add(extensions, carried);
        }
        report.carried(REASON, R5_IN_R4 + REASON + ": more than reasonCode and reasonReference hold");
        return extensions;
    }

    private static Encounter.R4.Diagnosis diagnosisToR4(Encounter.R5.Diagnosis diagnosis, ConversionReport report) {
        Encounter.R4.Diagnosis to = base(diagnosis, new Encounter.R4.Diagnosis());
        List<Extension> extensions = to.getExtension();

        List<CodeableReference> conditions = diagnosis.getCondition();
        if (conditions != null && !conditions.isEmpty()) {
            CodeableReference first = conditions.get(0);
            boolean one = conditions.size() == 1 && plain(first);
            boolean ours = first.getReference() != null
                    && first.getReference()
                            .getExtensions(R5_IN_R4 + CONDITION)
                            .findAny()
                            .isPresent();
            if (one && !ours && first.getConcept() == null && first.getReference() != null) {
                to.setCondition(first.getReference());
            } else if (one && !ours && first.getConcept() != null) {
                Reference shown = first.getReference() == null ? new Reference() : first.getReference();
                shown.addExtension(extension(R5_IN_R4 + CONDITION).setValueCodeableConcept(first.getConcept()));
                to.setCondition(shown);
                report.carried(CONDITION + ".concept", R5_IN_R4 + CONDITION + " on the Reference");
            } else {
                Reference shown =
                        first.getReference() == null ? new Reference() : Conversions.copy(first.getReference());
                for (CodeableReference condition : conditions) {
                    shown.addExtension(carried(R5_IN_R4 + CONDITION, condition));
                }
                to.setCondition(shown);
                report.carried(CONDITION, R5_IN_R4 + CONDITION + ", every value as a complex extension");
            }
        }
        List<CodeableConcept> uses = diagnosis.getUse();
        if (uses != null && !uses.isEmpty()) {
            to.setUse(uses.get(0));
            for (CodeableConcept more : uses.subList(1, uses.size())) {
                extensions = add(extensions, extension(R5_IN_R4 + USE).setValueCodeableConcept(more));
                report.carried(USE, R5_IN_R4 + USE + ": R4 has one use");
            }
        }
        for (Extension rank : take(
                extensions,
                R4_IN_R5 + RANK,
                1,
                extension -> plain(extension)
                        && (extension.getValuePositiveInt() != null
                                || extension.getPrimitiveElement("valuePositiveInt") != null))) {
            to.setRank(rank.getValuePositiveInt());
            primitive(rank, "valuePositiveInt", to, "rank", rank.getValuePositiveInt());
        }
        to.setExtension(orNull(extensions));
        return to;
    }

    // =======================================================================================
    // Shared
    // =======================================================================================

    /** Whether a complex extension stands for one {@code CodeableReference}, as {@link Conversions#carried} writes it. */
    private static boolean standsForOne(Extension extension) {
        return extension.getExtension() != null && stands(extension, "CodeableReference");
    }

    /** The {@code CodeableReference} an extension {@link #standsForOne stands for}, its id and own extensions with it. */
    private static CodeableReference whole(Extension extension) {
        CodeableReference value = codeableReference(extension);
        value.setId(extension.getId());
        value.setExtension(extension.getExtension());
        return value;
    }

    /** An extension that is a value and nothing else: no id, no extensions of its own. */
    private static boolean valueOnly(Extension extension, Object value) {
        return value != null && plain(extension);
    }

    /** A {@code dateTime} extension as this converter writes it: the value, or what stands beside an absent one. */
    private static boolean dateTimeOnly(Extension extension) {
        return plain(extension)
                && (extension.getValueDateTime() != null || extension.getPrimitiveElement("valueDateTime") != null);
    }

    /** Two values that say the same: written alike. */
    private static boolean same(Object a, Object b) {
        return a != null && b != null && ForgeMapper.toJson(a).equals(ForgeMapper.toJson(b));
    }

    private static boolean nothingIn(Coding coding) {
        return plain(coding)
                && coding.getSystem() == null
                && coding.getVersion() == null
                && coding.getCode() == null
                && coding.getDisplay() == null
                && coding.getUserSelected() == null;
    }

    /** A backbone element's own extensions go into the extension that carries it; a modifier one cannot. */
    private static void rest(
            List<Extension> own,
            List<Extension> modifiers,
            Extension carried,
            String element,
            ConversionReport report) {
        if (own != null) {
            own.forEach(carried::addExtension);
        }
        if (modifiers != null && !modifiers.isEmpty()) {
            report.dropped(element + ".modifierExtension", "an extension cannot hold a modifier extension");
        }
    }

    /** The sub-extensions of {@code carried} that are not the named parts: the backbone element's own. */
    private static List<Extension> others(Extension carried, Extension... parts) {
        List<Extension> rest = new ArrayList<>();
        if (carried.getExtension() != null) {
            outer:
            for (Extension extension : carried.getExtension()) {
                for (Extension part : parts) {
                    if (extension == part) {
                        continue outer;
                    }
                }
                rest.add(extension);
            }
        }
        return orNull(rest);
    }
}
