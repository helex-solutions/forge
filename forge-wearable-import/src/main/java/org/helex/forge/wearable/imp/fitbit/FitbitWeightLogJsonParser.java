package org.helex.forge.wearable.imp.fitbit;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.stream.Stream;
import org.helex.forge.wearable.fitbit.FitbitWeightLog;
import org.helex.forge.wearable.imp.JsonStreamingHelpers;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for Fitbit's {@code GET /1/user/-/body/log/weight/date/{date}.json}
 * response — a JSON object with a {@code weight} array of log entries.
 *
 * <pre>
 *   {
 *     "weight": [
 *       { "logId": 1707..., "date": "2024-01-15", "time": "07:30:00",
 *         "weight": 78.5, "bmi": 24.0, "fat": 22.5, "source": "API" }
 *     ]
 *   }
 * </pre>
 */
public final class FitbitWeightLogJsonParser implements WearableParser<FitbitWeightLog> {

    @Override
    public Stream<FitbitWeightLog> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, FitbitWeightLogJsonParser::decode, "weight");
    }

    static FitbitWeightLog decode(JsonNode n) {
        FitbitWeightLog w = new FitbitWeightLog();
        if (n.hasNonNull("logId")) w.setLogId(n.get("logId").asString(""));
        w.setDate(JsonStreamingHelpers.parseDate(text(n, "date")));
        w.setTime(JsonStreamingHelpers.parseTime(text(n, "time")));
        if (n.hasNonNull("weight")) w.setWeight(toDecimal(n.get("weight")));
        if (n.hasNonNull("bmi")) w.setBmi(toDecimal(n.get("bmi")));
        if (n.hasNonNull("fat")) w.setFat(toDecimal(n.get("fat")));
        w.setSource(text(n, "source"));
        return w;
    }

    private static String text(JsonNode n, String f) {
        JsonNode v = n.get(f);
        return v == null || v.isNull() ? null : v.asString("");
    }

    private static BigDecimal toDecimal(JsonNode v) {
        if (v.isBigDecimal()) return v.decimalValue();
        return new BigDecimal(v.asString(""));
    }
}
