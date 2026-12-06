package org.helex.forge.resource;

import java.math.BigDecimal;
import java.util.List;
import org.helex.forge.datatype.Coding;

/**
 * Idiomatic factory helpers for {@link Questionnaire.R5.Item}.
 *
 * <p>Every FHIR R5 {@code item.type} gets a named builder so callers don't have to remember the
 * {@code type} / {@code answerConstraint} / {@code repeats} combinations each data shape needs.
 * Returned items are ready to drop into {@code Questionnaire.item} (or any nested {@code
 * Item.item}) — callers can chain {@code setText}, {@code setRequired}, etc. to finish.
 *
 * <h2>Mapping table — FHIR R5 item types vs HelexEMR-native authoring types</h2>
 *
 * <table>
 *   <caption>Native type → factory method</caption>
 *   <tr><th>HelexEMR native type</th><th>Factory</th><th>Emitted {@code item.type}</th><th>Constraint / repeats</th></tr>
 *   <tr><td>Group</td><td>{@link #group}</td><td>group</td><td>—</td></tr>
 *   <tr><td>Display (read-only text)</td><td>{@link #display}</td><td>display</td><td>—</td></tr>
 *   <tr><td>Boolean</td><td>{@link #booleanItem}</td><td>boolean</td><td>—</td></tr>
 *   <tr><td>Integer</td><td>{@link #integer}</td><td>integer</td><td>—</td></tr>
 *   <tr><td>Decimal</td><td>{@link #decimal}</td><td>decimal</td><td>—</td></tr>
 *   <tr><td>Text / LongText</td><td>{@link #text}</td><td>string / text</td><td>—</td></tr>
 *   <tr><td>Date</td><td>{@link #date}</td><td>date</td><td>—</td></tr>
 *   <tr><td>DateTime</td><td>{@link #dateTime}</td><td>dateTime</td><td>—</td></tr>
 *   <tr><td>Time</td><td>{@link #time}</td><td>time</td><td>—</td></tr>
 *   <tr><td>Url</td><td>{@link #url}</td><td>url</td><td>—</td></tr>
 *   <tr><td>Attachment</td><td>{@link #attachment}</td><td>attachment</td><td>—</td></tr>
 *   <tr><td>Quantity</td><td>{@link #quantity}</td><td>quantity</td><td>—</td></tr>
 *   <tr><td>Coding (AppTxSingle)</td><td>{@link #coding}</td><td>coding</td><td>{@code answerConstraint=optionsOnly}</td></tr>
 *   <tr><td>CodingList (AppTxMulti)</td><td>{@link #codingList}</td><td>coding</td><td>{@code optionsOnly} + {@code repeats=true}</td></tr>
 *   <tr><td>OpenCoding (AppTxOpen)</td><td>{@link #openCoding}</td><td>coding</td><td>{@code optionsOrType}</td></tr>
 *   <tr><td>FhirPatient / FhirPractitioner / FhirOrganization / …</td><td>{@link #reference}</td><td>reference</td><td>—</td></tr>
 * </table>
 */
public final class QuestionnaireItems {

    private QuestionnaireItems() {}

    public static Questionnaire.R5.Item group(String linkId) {
        return new Questionnaire.R5.Item().setLinkId(linkId).setType("group");
    }

    public static Questionnaire.R5.Item group(String linkId, List<Questionnaire.R5.Item> children) {
        return group(linkId).setItem(children);
    }

    public static Questionnaire.R5.Item display(String linkId, String text) {
        return new Questionnaire.R5.Item().setLinkId(linkId).setType("display").setText(text);
    }

    public static Questionnaire.R5.Item booleanItem(String linkId) {
        return new Questionnaire.R5.Item().setLinkId(linkId).setType("boolean");
    }

    public static Questionnaire.R5.Item integer(String linkId) {
        return new Questionnaire.R5.Item().setLinkId(linkId).setType("integer");
    }

    public static Questionnaire.R5.Item decimal(String linkId) {
        return new Questionnaire.R5.Item().setLinkId(linkId).setType("decimal");
    }

    /** Plain single-line string. */
    public static Questionnaire.R5.Item text(String linkId) {
        return new Questionnaire.R5.Item().setLinkId(linkId).setType("string");
    }

    /** Multi-line free-text ({@code item.type = text}). */
    public static Questionnaire.R5.Item longText(String linkId) {
        return new Questionnaire.R5.Item().setLinkId(linkId).setType("text");
    }

    public static Questionnaire.R5.Item date(String linkId) {
        return new Questionnaire.R5.Item().setLinkId(linkId).setType("date");
    }

    public static Questionnaire.R5.Item dateTime(String linkId) {
        return new Questionnaire.R5.Item().setLinkId(linkId).setType("dateTime");
    }

    public static Questionnaire.R5.Item time(String linkId) {
        return new Questionnaire.R5.Item().setLinkId(linkId).setType("time");
    }

    public static Questionnaire.R5.Item url(String linkId) {
        return new Questionnaire.R5.Item().setLinkId(linkId).setType("url");
    }

    public static Questionnaire.R5.Item attachment(String linkId) {
        return new Questionnaire.R5.Item().setLinkId(linkId).setType("attachment");
    }

    public static Questionnaire.R5.Item quantity(String linkId) {
        return new Questionnaire.R5.Item().setLinkId(linkId).setType("quantity");
    }

    /**
     * Single-pick coding bound to a ValueSet — HelexEMR native {@code Coding} /
     * {@code AppTxSingle}. Caller can append an item-control extension via
     * {@code addExtension} to switch the runtime widget.
     */
    public static Questionnaire.R5.Item coding(String linkId, String answerValueSet) {
        return new Questionnaire.R5.Item()
                .setLinkId(linkId)
                .setType("coding")
                .setAnswerConstraint("optionsOnly")
                .setAnswerValueSet(answerValueSet);
    }

    /** Multi-pick coding — HelexEMR native {@code CodingList} / {@code AppTxMulti}. */
    public static Questionnaire.R5.Item codingList(String linkId, String answerValueSet) {
        Questionnaire.R5.Item it = coding(linkId, answerValueSet);
        it.setRepeats(Boolean.TRUE);
        return it;
    }

    /** Single-pick coding with free-text fallback — HelexEMR native {@code OpenCoding} / {@code AppTxOpen}. */
    public static Questionnaire.R5.Item openCoding(String linkId, String answerValueSet) {
        return new Questionnaire.R5.Item()
                .setLinkId(linkId)
                .setType("coding")
                .setAnswerConstraint("optionsOrType")
                .setAnswerValueSet(answerValueSet);
    }

    /** FHIR Reference picker — HelexEMR native {@code FhirPatient / FhirPractitioner / …}. */
    public static Questionnaire.R5.Item reference(String linkId) {
        return new Questionnaire.R5.Item().setLinkId(linkId).setType("reference");
    }

    // ---- answerOption / enableWhen / initial ------------------------------------------------

    /** Coded answer option; the option's weight goes on it as an {@code ordinalValue} extension. */
    public static Questionnaire.R5.Item.AnswerOption answerOption(Coding coding) {
        return new Questionnaire.R5.Item.AnswerOption().setValueCoding(coding);
    }

    public static Questionnaire.R5.Item.AnswerOption answerOption(String value) {
        return new Questionnaire.R5.Item.AnswerOption().setValueString(value);
    }

    public static Questionnaire.R5.Item.AnswerOption answerOption(Integer value) {
        return new Questionnaire.R5.Item.AnswerOption().setValueInteger(value);
    }

    /** {@code enableWhen} on a coded answer ({@code =} / {@code !=}). */
    public static Questionnaire.R5.Item.EnableWhen enableWhen(String question, String operator, Coding answer) {
        return new Questionnaire.R5.Item.EnableWhen()
                .setQuestion(question)
                .setOperator(operator)
                .setAnswerCoding(answer);
    }

    public static Questionnaire.R5.Item.EnableWhen enableWhen(String question, String operator, Boolean answer) {
        return new Questionnaire.R5.Item.EnableWhen()
                .setQuestion(question)
                .setOperator(operator)
                .setAnswerBoolean(answer);
    }

    public static Questionnaire.R5.Item.EnableWhen enableWhen(String question, String operator, Integer answer) {
        return new Questionnaire.R5.Item.EnableWhen()
                .setQuestion(question)
                .setOperator(operator)
                .setAnswerInteger(answer);
    }

    public static Questionnaire.R5.Item.EnableWhen enableWhen(String question, String operator, BigDecimal answer) {
        return new Questionnaire.R5.Item.EnableWhen()
                .setQuestion(question)
                .setOperator(operator)
                .setAnswerDecimal(answer);
    }

    public static Questionnaire.R5.Item.EnableWhen enableWhen(String question, String operator, String answer) {
        return new Questionnaire.R5.Item.EnableWhen()
                .setQuestion(question)
                .setOperator(operator)
                .setAnswerString(answer);
    }

    /** {@code enableWhen} with the {@code exists} operator. */
    public static Questionnaire.R5.Item.EnableWhen enableWhenExists(String question, boolean exists) {
        return new Questionnaire.R5.Item.EnableWhen()
                .setQuestion(question)
                .setOperator("exists")
                .setAnswerBoolean(exists);
    }

    public static Questionnaire.R5.Item.Initial initial(Coding value) {
        return new Questionnaire.R5.Item.Initial().setValueCoding(value);
    }

    public static Questionnaire.R5.Item.Initial initial(String value) {
        return new Questionnaire.R5.Item.Initial().setValueString(value);
    }

    public static Questionnaire.R5.Item.Initial initial(Boolean value) {
        return new Questionnaire.R5.Item.Initial().setValueBoolean(value);
    }

    public static Questionnaire.R5.Item.Initial initial(Integer value) {
        return new Questionnaire.R5.Item.Initial().setValueInteger(value);
    }

    public static Questionnaire.R5.Item.Initial initial(BigDecimal value) {
        return new Questionnaire.R5.Item.Initial().setValueDecimal(value);
    }
}
