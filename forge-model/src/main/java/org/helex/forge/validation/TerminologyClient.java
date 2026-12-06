package org.helex.forge.validation;

/**
 * Terminology validation port.
 *
 * <p>Implementations typically delegate to a terminology server's FHIR {@code $validate-code}
 * operation. Keeping this interface inside Forge ({@code forge-model}) avoids pulling an HTTP client into
 * the library — consumers provide their own implementation, usually with a per-process cache.
 */
public interface TerminologyClient {

    /**
     * Return {@code true} if {@code code} is a member of the ValueSet identified by {@code
     * valueSetUrl}.
     */
    boolean validateCode(String valueSetUrl, String system, String code);

    /** No-op client used by tests and by validators that should not call terminology services. */
    TerminologyClient NOOP = (valueSetUrl, system, code) -> true;
}
