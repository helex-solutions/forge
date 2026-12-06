package org.helex.forge.corpus;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * What became of the examples of one resource type, counted as flint's round-trip corpus counts
 * them: an example came back the same ({@code exact}), came back otherwise ({@code changed}), or
 * did not come back ({@code failed}).
 */
final class Tally {

    /** How many kinds of difference a type's line names. */
    private static final int NAMED = 6;

    int examples;
    int exact;
    int changed;
    int failed;

    /** A difference ({@code -Patient.photo.size}) → how many examples have it. */
    final Map<String, Integer> differences = new TreeMap<>();

    /** A kind of failure → how many examples failed so. */
    final Map<String, Integer> failures = new TreeMap<>();

    /** {@code pass}: every example the same. {@code fail}: every one failed. {@code loss}: the rest. */
    String verdict() {
        return exact == examples ? "pass" : failed == examples ? "fail" : "loss";
    }

    /**
     * What changed or failed, most frequent first: {@code -} lost, {@code +} added, {@code ~}
     * changed, {@code #} a list of another length; each with how many examples.
     */
    String detail() {
        Map<String, Integer> all = new LinkedHashMap<>();
        failures.entrySet().stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .forEach(entry -> all.put("failed: " + entry.getKey(), entry.getValue()));
        differences.entrySet().stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .forEach(entry -> all.put(entry.getKey(), entry.getValue()));
        StringBuilder text = new StringBuilder();
        int named = 0;
        for (Map.Entry<String, Integer> entry : all.entrySet()) {
            if (named++ == NAMED) {
                text.append("; and ").append(all.size() - NAMED).append(" more");
                break;
            }
            text.append(named == 1 ? "" : "; ")
                    .append(entry.getKey())
                    .append(" (")
                    .append(entry.getValue())
                    .append(")");
        }
        return text.toString();
    }

    /**
     * The kind of a failure and the element it happened at, without the example's own values: those
     * are not what failed.
     */
    static String reason(Throwable failure) {
        Throwable deepest = failure;
        String where = "";
        for (Throwable cause = failure; cause != null; cause = cause.getCause() == cause ? null : cause.getCause()) {
            deepest = cause;
            if (cause instanceof tools.jackson.databind.DatabindException mapping) {
                String path = mapping.getPath().stream()
                        .map(tools.jackson.core.JacksonException.Reference::getPropertyName)
                        .filter(java.util.Objects::nonNull)
                        .collect(java.util.stream.Collectors.joining("."));
                if (path.length() > where.length()) {
                    where = path;
                }
            }
        }
        String message = deepest instanceof tools.jackson.core.JacksonException json
                ? json.getOriginalMessage()
                : deepest.getMessage();
        if (message == null) {
            message = deepest.getClass().getSimpleName();
        }
        message = message.replaceAll("\\s+", " ")
                .replaceAll("\"[^\"]*\"", "\"…\"")
                .replaceAll("'[^']*'", "'…'")
                .replaceAll("\\(\\d+ known properties:.*", "")
                .trim();
        if (message.length() > 110) {
            message = message.substring(0, 110) + "…";
        }
        return where.isEmpty() ? message : message + " at " + where;
    }
}
