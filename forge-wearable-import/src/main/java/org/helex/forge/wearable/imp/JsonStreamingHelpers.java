package org.helex.forge.wearable.imp;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.stream.Stream;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.core.JsonToken;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

/**
 * Streaming JSON utilities used by the Fitbit / Health Connect / Samsung
 * Health parsers.
 *
 * <p>All three vendors expose JSON-shaped exports as either a top-level
 * array (e.g. Fitbit's {@code GET /devices.json}) or a single-key envelope
 * around an array ({@code {"sleep":[...]}}, {@code {"stepCount":[...]}}, …).
 * This helper walks the stream with {@link JsonParser} (Jackson's pull-style
 * API), seeks to the right array, and emits one decoded record at a time —
 * never reading the whole document into a tree.
 *
 * <p>The API mirrors {@link WearableParser}'s contract: returns a lazy
 * {@link Stream} that closes the underlying parser + input on stream close.
 */
public final class JsonStreamingHelpers {

    /**
     * Shared mapper the parsers read with: Jackson 3 on Jackson 2's defaults, which is what this
     * mapper was before (java.time is built into Jackson 3).
     */
    public static final JsonMapper MAPPER =
            JsonMapper.builderWithJackson2Defaults().build();

    /** Fitbit time-of-day format ({@code HH:mm:ss}). */
    public static final DateTimeFormatter FITBIT_TIME = DateTimeFormatter.ofPattern("HH:mm:ss");

    /** Fitbit local-instant format ({@code yyyy-MM-dd'T'HH:mm:ss.SSS}, no zone). */
    public static final DateTimeFormatter FITBIT_LOCAL_DATETIME =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS");

    private JsonStreamingHelpers() {}

    /**
     * Stream items from a top-level JSON array, decoding each element with
     * {@code decoder}. The parser is positioned at the start of the document;
     * the helper advances to the array's first element, then yields one
     * decoded item per {@link Iterator#next()} call.
     *
     * @param input    JSON bytes — closed when the returned stream closes
     * @param decoder  function turning one element {@link JsonNode} into a POJO
     */
    public static <T> Stream<T> streamTopLevelArray(InputStream input, Function<JsonNode, T> decoder)
            throws IOException {
        return streamArrayAtPath(input, decoder, /* path */ (String[]) null);
    }

    /**
     * Stream items from an array nested at a given JSON path.
     *
     * <p>Example: for {@code {"sleep": [{...}, {...}]}}, call with
     * {@code streamArrayAtPath(in, decode, "sleep")}.
     *
     * <p>For multi-segment paths (e.g. {@code "activities-heart-intraday"} →
     * {@code "dataset"}) pass each segment as a separate vararg.
     *
     * @param input    JSON bytes
     * @param decoder  per-element decoder
     * @param path     the field-name chain leading to the array; {@code null}
     *                 or empty array means "top-level array"
     */
    public static <T> Stream<T> streamArrayAtPath(InputStream input, Function<JsonNode, T> decoder, String... path)
            throws IOException {
        JsonParser parser;
        try {
            parser = MAPPER.createParser(input);
        } catch (JacksonException e) {
            input.close();
            throw ioException(e);
        }

        // Advance to the start of the desired array.
        try {
            JsonToken first = parser.nextToken();
            if (path == null || path.length == 0) {
                if (first != JsonToken.START_ARRAY) {
                    throw new IOException("Expected top-level JSON array, got " + first);
                }
            } else {
                seekIntoArray(parser, path);
            }
        } catch (IOException | JacksonException e) {
            parser.close();
            throw e instanceof JacksonException jackson ? ioException(jackson) : (IOException) e;
        }

        Iterator<T> iter = new Iterator<>() {
            private T peeked;
            private boolean done;

            @Override
            public boolean hasNext() {
                if (done) return false;
                if (peeked != null) return true;
                try {
                    JsonToken tok = parser.nextToken();
                    if (tok == JsonToken.END_ARRAY || tok == null) {
                        done = true;
                        return false;
                    }
                    JsonNode node = MAPPER.readTree(parser);
                    peeked = decoder.apply(node);
                    return peeked != null;
                } catch (JacksonException e) {
                    done = true;
                    throw new java.io.UncheckedIOException(ioException(e));
                }
            }

            @Override
            public T next() {
                if (!hasNext()) throw new NoSuchElementException();
                T out = peeked;
                peeked = null;
                return out;
            }
        };

        return StreamingSpliterators.stream(iter, () -> {
            parser.close();
            try {
                input.close();
            } catch (IOException ignore) {
            }
        });
    }

    /**
     * Read a whole top-level JSON document into a {@link JsonNode}. Used for
     * single-record endpoints (daily SpO₂, daily HRV, daily breathing rate)
     * where the payload is small (a few KB) and the streaming gain is
     * negligible.
     */
    public static JsonNode readWhole(InputStream input) throws IOException {
        try {
            return MAPPER.readTree(input);
        } catch (JacksonException e) {
            throw ioException(e);
        } finally {
            input.close();
        }
    }

    /**
     * A Jackson 3 read error as the {@link IOException} the {@link WearableParser} contract promises.
     * Jackson 2's errors were {@code IOException}s; Jackson 3's are unchecked.
     */
    public static IOException ioException(JacksonException e) {
        return new IOException(e.getMessage(), e);
    }

    private static void seekIntoArray(JsonParser p, String[] path) throws IOException {
        // We're at the top of the document; navigate path[0]…path[n-1].
        JsonToken t = p.currentToken();
        if (t == null) t = p.nextToken();
        if (t != JsonToken.START_OBJECT) {
            throw new IOException("Expected JSON object at top level for path navigation; got " + t);
        }
        for (int i = 0; i < path.length; i++) {
            String want = path[i];
            boolean found = false;
            while ((t = p.nextToken()) != null && t != JsonToken.END_OBJECT) {
                if (t == JsonToken.PROPERTY_NAME) {
                    String name = p.currentName();
                    if (want.equals(name)) {
                        JsonToken next = p.nextToken();
                        if (i == path.length - 1) {
                            if (next != JsonToken.START_ARRAY) {
                                throw new IOException("Path " + java.util.Arrays.toString(path)
                                        + " did not lead to an array; got " + next);
                            }
                            return;
                        }
                        if (next != JsonToken.START_OBJECT) {
                            throw new IOException(
                                    "Path segment '" + want + "' is not an object — cannot descend further");
                        }
                        found = true;
                        break;
                    } else {
                        p.nextToken();
                        p.skipChildren();
                    }
                }
            }
            if (!found) {
                throw new IOException("Path segment '" + want + "' not present in JSON");
            }
        }
    }

    /** Parse a Fitbit ISO-local datetime ({@code yyyy-MM-dd'T'HH:mm:ss.SSS}). Returns null on null/blank. */
    public static OffsetDateTime parseLocalDateTime(String raw) {
        if (raw == null || raw.isBlank()) return null;
        // Fitbit emits local datetimes without a zone. Treat as UTC for now;
        // callers that know the user's locale can adjust.
        LocalDateTime ldt = LocalDateTime.parse(raw, FITBIT_LOCAL_DATETIME);
        return ldt.atOffset(java.time.ZoneOffset.UTC);
    }

    /**
     * Parse an ISO-8601 offset datetime ({@code yyyy-MM-dd'T'HH:mm:ss[.SSS]±HH:MM}).
     * Used by the Samsung Health export, which always emits a zone offset on
     * timestamp fields. Returns null on null/blank.
     *
     * <p>Falls back to {@link #parseLocalDateTime} (UTC-assumed) if the input
     * lacks an offset — some Samsung records on edge cases drop the trailing
     * zone, and the local form is the only sensible salvage.
     */
    public static OffsetDateTime parseOffsetDateTime(String raw) {
        if (raw == null || raw.isBlank()) return null;
        try {
            return OffsetDateTime.parse(raw);
        } catch (java.time.format.DateTimeParseException e) {
            return parseLocalDateTime(raw);
        }
    }

    /** Parse a Fitbit calendar date ({@code yyyy-MM-dd}). Returns null on null/blank. */
    public static LocalDate parseDate(String raw) {
        return raw == null || raw.isBlank() ? null : LocalDate.parse(raw);
    }

    /** Parse a Fitbit time-of-day ({@code HH:mm:ss}). Returns null on null/blank. */
    public static LocalTime parseTime(String raw) {
        return raw == null || raw.isBlank() ? null : LocalTime.parse(raw, FITBIT_TIME);
    }
}
