package org.helex.forge.wearable.imp;

import java.io.IOException;
import java.io.InputStream;
import java.util.function.Consumer;
import java.util.stream.Stream;

/**
 * Streaming parser that turns a vendor wearable export into a sequence of
 * {@code forge-wearable} LogicalModel POJOs.
 *
 * <p><b>Streaming contract.</b> Implementations parse the input lazily and
 * keep only one item (or a small bounded buffer) in memory at a time —
 * regardless of how large the underlying file is. This is the key reason the
 * API returns {@link Stream} rather than {@code List}: a vendor export can be
 * many gigabytes (Apple Health exports for long-term users routinely exceed
 * 1&nbsp;GB), and materialising the whole thing would defeat the point.
 *
 * <p><b>Resource management.</b> The returned stream owns the parsing state
 * and the {@link InputStream}. Callers MUST close the stream (try-with-resources
 * is the idiomatic form) to release the underlying parser and input handles.
 * The convenience overload {@link #parse(InputStream, Consumer)} does that
 * automatically.
 *
 * <p><b>Errors.</b> Parser construction errors (e.g. malformed XML preamble)
 * surface as {@link IOException} from {@link #parse(InputStream)}. Per-item
 * errors during stream iteration are wrapped in
 * {@link java.io.UncheckedIOException} or {@link RuntimeException} subclasses
 * — Java's {@code Stream} contract doesn't allow checked exceptions on
 * pipeline operations.
 *
 * @param <T> the produced POJO type (an {@code org.helex.forge.wearable.*}
 *            class for typed parsers, or {@code Object} for vendor-mixed
 *            parsers like the Apple Health export which yields heterogeneous
 *            samples).
 */
public interface WearableParser<T> {

    /**
     * Parse the input as a lazy stream of items.
     *
     * <p>The returned stream takes ownership of {@code input}: the input
     * stream is closed when the returned stream is closed. Callers should
     * use try-with-resources or {@link Stream#close()}.
     *
     * <p>Stream operations on the returned stream are lazy — no parsing
     * happens until a terminal operation (forEach, collect, count, …)
     * pulls items.
     */
    Stream<T> parse(InputStream input) throws IOException;

    /**
     * Drive parsing into a {@link Consumer}, automatically closing the
     * underlying stream when iteration completes (or fails). Convenient for
     * callback-driven pipelines (e.g. when each parsed item is immediately
     * persisted to a database).
     *
     * @param input the bytes to parse — closed by this method on completion
     * @param sink  invoked once per parsed item, in document order
     */
    default void parse(InputStream input, Consumer<? super T> sink) throws IOException {
        try (Stream<T> stream = parse(input)) {
            stream.forEach(sink);
        }
    }
}
