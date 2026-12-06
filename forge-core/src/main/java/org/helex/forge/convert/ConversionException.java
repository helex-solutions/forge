package org.helex.forge.convert;

/**
 * A resource that cannot be converted: Forge has no converter for its type and the releases asked
 * for, or the conversion would leave an element out and the caller asked for that to be refused
 * ({@link ConversionReport#refuseLoss()}).
 */
public class ConversionException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ConversionException(String message) {
        super(message);
    }
}
