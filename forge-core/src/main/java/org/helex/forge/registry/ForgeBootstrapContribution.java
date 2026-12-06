package org.helex.forge.registry;

/**
 * Registrations a jar adds to {@link ForgeCoreBootstrap#init()}.
 *
 * <p>{@code forge-core} is country-neutral: it registers the HL7 R5 model and the HelexEMR
 * extensions, and nothing that belongs to one national implementation guide. A jar that ships more
 * — {@code forge-hl7-extensions} with the HL7 standard extensions, {@code forge-ee} with its
 * national IGs' extensions and profile URLs — implements this interface and declares the
 * implementation in
 * {@code META-INF/services/org.helex.forge.registry.ForgeBootstrapContribution}. Putting the jar
 * on the classpath is then all a consumer does: {@link ForgeCoreBootstrap#init()} finds the
 * contribution with {@link java.util.ServiceLoader} and runs it.
 *
 * <p>The contract:
 *
 * <ul>
 *   <li>{@link #register()} runs once per {@link ForgeCoreBootstrap#init()} that does work — after
 *       every registration of {@code forge-core} itself, so a contribution may map a profile URL
 *       onto a core class, and under the bootstrap's lock, so it needs no synchronisation of its
 *       own. After {@link ForgeCoreBootstrap#reset()} the next {@code init()} runs it again;
 *       registering the same URL twice is harmless.
 *   <li>Contributions run in the order {@link java.util.ServiceLoader} yields them, which is
 *       classpath order. Two contributions must therefore not register the same URL to different
 *       classes.
 *   <li>An implementation is a public class with a public no-argument constructor, and
 *       {@code register()} does not call {@link ForgeCoreBootstrap#init()} (it would be a no-op).
 *   <li>An exception thrown here propagates out of {@code init()}, which then stays
 *       uninitialised so the next call tries again. A missing registration is a bug to surface, not
 *       a state to run in.
 * </ul>
 */
public interface ForgeBootstrapContribution {

    /** Register this jar's types, typically with {@link ForgeUrls#register(String, Class)}. */
    void register();
}
