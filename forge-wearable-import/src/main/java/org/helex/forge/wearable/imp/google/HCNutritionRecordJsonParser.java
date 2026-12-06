package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.decimal;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInterval;
import static org.helex.forge.wearable.imp.google.HCDecoders.text;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCNutritionRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code nutrition} section — a single
 * nutrition record (typically one meal) bounds an interval and carries the
 * macronutrient breakdown. Energy is kcal, protein/carbs/sugar/fat/fiber are
 * grams, sodium/cholesterol are milligrams.
 *
 * <pre>
 *   {
 *     "nutrition": [
 *       { "startTime": "2024-01-15T07:00:00.000",
 *         "endTime":   "2024-01-15T07:30:00.000",
 *         "startZoneOffset": "+02:00",
 *         "endZoneOffset":   "+02:00",
 *         "name":     "Oatmeal with banana",
 *         "mealType": "breakfast",
 *         "energy": 312, "protein": 11.2, "carbohydrate": 56.0,
 *         "sugar": 18.4, "dietaryFiber": 7.5, "totalFat": 5.6,
 *         "saturatedFat": 1.1, "sodium": 120, "cholesterol": 0,
 *         "metadata": { … } }
 *     ]
 *   }
 * </pre>
 */
public final class HCNutritionRecordJsonParser implements WearableParser<HCNutritionRecord> {

    @Override
    public Stream<HCNutritionRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCNutritionRecordJsonParser::decode, "nutrition");
    }

    static HCNutritionRecord decode(JsonNode n) {
        HCNutritionRecord r = fillInterval(new HCNutritionRecord(), n);
        r.setName(text(n, "name"));
        r.setMealType(text(n, "mealType"));
        r.setEnergy(decimal(n, "energy"));
        r.setProtein(decimal(n, "protein"));
        r.setCarbohydrate(decimal(n, "carbohydrate"));
        r.setSugar(decimal(n, "sugar"));
        r.setDietaryFiber(decimal(n, "dietaryFiber"));
        r.setTotalFat(decimal(n, "totalFat"));
        r.setSaturatedFat(decimal(n, "saturatedFat"));
        r.setSodium(decimal(n, "sodium"));
        r.setCholesterol(decimal(n, "cholesterol"));
        return r;
    }
}
