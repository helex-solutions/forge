package org.helex.forge.wearable.imp.fitbit;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.helex.forge.wearable.fitbit.FitbitHeartRateIntraday;
import org.helex.forge.wearable.fitbit.FitbitHeartRateZone;
import org.helex.forge.wearable.fitbit.FitbitIntradayPoint;
import org.helex.forge.wearable.imp.JsonStreamingHelpers;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.core.JsonToken;
import tools.jackson.databind.JsonNode;

/**
 * Parser for Fitbit's {@code GET /1/user/-/activities/heart/date/{date}/1d/{detail}.json}
 * response — a composite document with two top-level sections:
 *
 * <pre>
 *   {
 *     "activities-heart": [{
 *       "dateTime": "2024-01-15",
 *       "value": {
 *         "heartRateZones": [...],
 *         "restingHeartRate": 70
 *       }
 *     }],
 *     "activities-heart-intraday": {
 *       "dataset":         [ {"time":"00:00:00","value":70}, ... ],
 *       "datasetInterval": 1,
 *       "datasetType":     "minute"
 *     }
 *   }
 * </pre>
 *
 * <p>The {@code dataset} array is the streaming hot-path: at 1-second
 * granularity for a full day it can hold 86,400 elements. This parser uses
 * Jackson's {@link JsonParser} to stream the array element-by-element rather
 * than materialising it into a tree, while still building one
 * {@link FitbitHeartRateIntraday} record holding the small, bounded
 * {@code zones} list and the streamed-then-attached {@code points} list.
 *
 * <p>The result is a single-element {@link Stream} (consistent with the rest
 * of the parser API). If you want to consume points without holding the full
 * day in memory at once, use the {@link #parsePoints(InputStream)} convenience
 * which yields a per-point stream and skips materialising the parent record.
 */
public final class FitbitHeartRateIntradayJsonParser implements WearableParser<FitbitHeartRateIntraday> {

    @Override
    public Stream<FitbitHeartRateIntraday> parse(InputStream input) throws IOException {
        JsonNode root = JsonStreamingHelpers.readWhole(input);
        FitbitHeartRateIntraday rec = decode(root);
        return rec == null ? Stream.empty() : Stream.of(rec);
    }

    /**
     * Stream the per-minute-or-per-second points without building the
     * parent {@link FitbitHeartRateIntraday}. Suitable for "I just want the
     * bpm timeline" use cases where holding 86k points in a list would be
     * wasteful.
     */
    public Stream<FitbitIntradayPoint> parsePoints(InputStream input) throws IOException {
        // Use the streaming JsonParser directly: walk to the dataset array,
        // then yield one decoded point at a time.
        JsonParser parser;
        try {
            parser = JsonStreamingHelpers.MAPPER.createParser(input);
        } catch (JacksonException e) {
            input.close();
            throw JsonStreamingHelpers.ioException(e);
        }
        try {
            seekToDataset(parser);
        } catch (IOException | JacksonException e) {
            parser.close();
            throw e instanceof JacksonException jackson ? JsonStreamingHelpers.ioException(jackson) : (IOException) e;
        }

        java.util.Iterator<FitbitIntradayPoint> iter = new java.util.Iterator<>() {
            private FitbitIntradayPoint peeked;
            private boolean done;

            @Override
            public boolean hasNext() {
                if (done) return false;
                if (peeked != null) return true;
                try {
                    JsonToken t = parser.nextToken();
                    if (t == JsonToken.END_ARRAY || t == null) {
                        done = true;
                        return false;
                    }
                    JsonNode pt = JsonStreamingHelpers.MAPPER.readTree(parser);
                    peeked = decodePoint(pt);
                    return peeked != null;
                } catch (JacksonException e) {
                    done = true;
                    throw new java.io.UncheckedIOException(JsonStreamingHelpers.ioException(e));
                }
            }

            @Override
            public FitbitIntradayPoint next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                FitbitIntradayPoint out = peeked;
                peeked = null;
                return out;
            }
        };

        return org.helex.forge.wearable.imp.StreamingSpliterators.stream(iter, () -> {
            parser.close();
            try {
                input.close();
            } catch (IOException ignored) {
            }
        });
    }

    /** Walk a JsonParser positioned at start-of-document into the {@code dataset} array. */
    private static void seekToDataset(JsonParser p) throws IOException {
        JsonToken t = p.nextToken();
        if (t != JsonToken.START_OBJECT) {
            throw new IOException("Expected JSON object at top level; got " + t);
        }
        // Find activities-heart-intraday → dataset.
        while ((t = p.nextToken()) != null && t != JsonToken.END_OBJECT) {
            if (t == JsonToken.PROPERTY_NAME && "activities-heart-intraday".equals(p.currentName())) {
                if (p.nextToken() != JsonToken.START_OBJECT) {
                    throw new IOException("activities-heart-intraday must be an object");
                }
                while ((t = p.nextToken()) != null && t != JsonToken.END_OBJECT) {
                    if (t == JsonToken.PROPERTY_NAME && "dataset".equals(p.currentName())) {
                        if (p.nextToken() != JsonToken.START_ARRAY) {
                            throw new IOException("dataset must be an array");
                        }
                        return;
                    } else {
                        p.nextToken();
                        p.skipChildren();
                    }
                }
                throw new IOException("activities-heart-intraday.dataset not present");
            } else {
                p.nextToken();
                p.skipChildren();
            }
        }
        throw new IOException("activities-heart-intraday section not present");
    }

    static FitbitHeartRateIntraday decode(JsonNode root) {
        FitbitHeartRateIntraday rec = new FitbitHeartRateIntraday();

        JsonNode aha = root.get("activities-heart");
        if (aha != null && aha.isArray() && aha.size() > 0) {
            JsonNode entry = aha.get(0);
            if (entry.hasNonNull("dateTime")) {
                rec.setDate(LocalDate.parse(entry.get("dateTime").asString("")));
            }
            JsonNode value = entry.get("value");
            if (value != null) {
                if (value.hasNonNull("restingHeartRate")) {
                    rec.setRestingHeartRate(value.get("restingHeartRate").asInt(0));
                }
                JsonNode zones = value.get("heartRateZones");
                if (zones != null && zones.isArray()) {
                    List<FitbitHeartRateZone> zlist = new ArrayList<>(zones.size());
                    for (JsonNode z : zones) {
                        FitbitHeartRateZone fz = new FitbitHeartRateZone();
                        fz.setName(text(z, "name"));
                        if (z.hasNonNull("min")) fz.setMin(z.get("min").asInt(0));
                        if (z.hasNonNull("max")) fz.setMax(z.get("max").asInt(0));
                        if (z.hasNonNull("minutes"))
                            fz.setMinutes(z.get("minutes").asInt(0));
                        if (z.hasNonNull("caloriesOut")) fz.setCaloriesOut(toDecimal(z.get("caloriesOut")));
                        zlist.add(fz);
                    }
                    rec.setZones(zlist);
                }
            }
        }

        JsonNode intra = root.get("activities-heart-intraday");
        if (intra != null) {
            // Map Fitbit's `datasetInterval` + `datasetType` into our
            // `detailLevel` field as the canonical short form (1sec / 1min / …).
            int interval =
                    intra.has("datasetInterval") ? intra.get("datasetInterval").asInt(1) : 1;
            String type = text(intra, "datasetType");
            rec.setDetailLevel(detailLevel(interval, type));

            JsonNode dataset = intra.get("dataset");
            if (dataset != null && dataset.isArray()) {
                List<FitbitIntradayPoint> pts = new ArrayList<>(dataset.size());
                for (JsonNode p : dataset) {
                    FitbitIntradayPoint pt = decodePoint(p);
                    if (pt != null) pts.add(pt);
                }
                rec.setPoints(pts);
            }
        }
        return rec;
    }

    private static FitbitIntradayPoint decodePoint(JsonNode p) {
        FitbitIntradayPoint pt = new FitbitIntradayPoint();
        pt.setTime(JsonStreamingHelpers.parseTime(text(p, "time")));
        if (p.hasNonNull("value")) pt.setValue(toDecimal(p.get("value")));
        return pt;
    }

    private static String detailLevel(int interval, String type) {
        if (type == null) return null;
        return switch (type) {
            case "second" -> interval + "sec";
            case "minute" -> interval + "min";
            default -> interval + (type == null ? "" : type);
        };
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
