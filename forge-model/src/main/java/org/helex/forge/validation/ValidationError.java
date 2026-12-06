package org.helex.forge.validation;

/**
 * A single validation failure produced by {@code ForgeValidator}.
 *
 * <p>Non-throwing — callers collect {@code ValidationError} instances and decide how to present
 * them. In HelexEMR services this is typically wrapped into an {@code ApiException} whose body
 * follows the {@code { errors: [...] }} envelope described in the API design convention.
 */
public record ValidationError(String path, String code, String message) {

    public static ValidationError of(String path, String code, String message) {
        return new ValidationError(path, code, message);
    }
}
