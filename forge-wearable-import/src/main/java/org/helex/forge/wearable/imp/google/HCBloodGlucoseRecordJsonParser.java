package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.decodeQuantity;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInstant;
import static org.helex.forge.wearable.imp.google.HCDecoders.text;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCBloodGlucoseRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code bloodGlucose} section. HC's
 * {@code BloodGlucose} type is {@code mmol/L} natively; some exporters emit
 * {@code mg/dL} — units are explicit on the typed quantity.
 *
 * <pre>
 *   {
 *     "bloodGlucose": [
 *       { "time": "2024-01-15T07:00:00.000",
 *         "zoneOffset": "+02:00",
 *         "level": { "value": 5.4, "unit": "mmol/L" },
 *         "specimenSource":   "capillary-blood",
 *         "mealType":         "breakfast",
 *         "relationToMeal":   "fasting",
 *         "metadata": { … } }
 *     ]
 *   }
 * </pre>
 */
public final class HCBloodGlucoseRecordJsonParser implements WearableParser<HCBloodGlucoseRecord> {

    @Override
    public Stream<HCBloodGlucoseRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCBloodGlucoseRecordJsonParser::decode, "bloodGlucose");
    }

    static HCBloodGlucoseRecord decode(JsonNode n) {
        HCBloodGlucoseRecord r = fillInstant(new HCBloodGlucoseRecord(), n);
        r.setLevel(decodeQuantity(n.get("level"), "mmol/L"));
        r.setSpecimenSource(text(n, "specimenSource"));
        r.setMealType(text(n, "mealType"));
        r.setRelationToMeal(text(n, "relationToMeal"));
        return r;
    }
}
