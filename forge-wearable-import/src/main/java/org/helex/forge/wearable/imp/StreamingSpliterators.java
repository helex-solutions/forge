package org.helex.forge.wearable.imp;

import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/**
 * Helpers that turn an underlying pull-style parser (StAX event reader,
 * Jackson {@code JsonParser}, ZIP-entry walker) into a lazy {@link Stream}
 * with the right {@code onClose} hook so the parser is released when the
 * stream is closed.
 */
public final class StreamingSpliterators {

    private StreamingSpliterators() {}

    /**
     * Wrap an {@link Iterator} as an ordered, sized-unknown {@link Stream}
     * that calls {@code closer} when the stream is closed (success or
     * failure).
     */
    public static <T> Stream<T> stream(Iterator<T> iterator, Runnable closer) {
        Spliterator<T> spliterator =
                Spliterators.spliteratorUnknownSize(iterator, Spliterator.ORDERED | Spliterator.NONNULL);
        return StreamSupport.stream(spliterator, false).onClose(closer);
    }

    /**
     * Adapter that turns a "produce-next-or-end" function into an
     * {@link Iterator}. Useful when the underlying source does not expose
     * {@code hasNext}/{@code next} directly (StAX and Jackson both fall in
     * this bucket — they have read-and-test-state idioms).
     *
     * <p>The {@code source} is invoked once per {@code next()}; it returns
     * either {@code null} (signalling end-of-input) or the next item.
     */
    public static <T> Iterator<T> pullIterator(java.util.function.Supplier<T> source) {
        return new Iterator<>() {
            private T peeked;
            private boolean exhausted;

            @Override
            public boolean hasNext() {
                if (exhausted) return false;
                if (peeked != null) return true;
                peeked = source.get();
                if (peeked == null) {
                    exhausted = true;
                    return false;
                }
                return true;
            }

            @Override
            public T next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                T out = peeked;
                peeked = null;
                return out;
            }

            @Override
            public void forEachRemaining(Consumer<? super T> action) {
                while (hasNext()) action.accept(next());
            }
        };
    }
}
