package org.helex.forge.validation;

import java.util.ArrayList;
import java.util.List;

/**
 * External validation descriptor for a Forge type.
 *
 * <p>Rules are declared without modifying the (usually generated) type classes. A descriptor is
 * registered with a {@code ForgeRegistry} and consulted by {@code ForgeValidator} at runtime.
 *
 * <p>This is a bootstrap skeleton — the rule evaluation logic is intentionally minimal. Follow-up
 * work will add reflective field lookup, nested descriptor traversal, and binding strength-aware
 * error codes.
 *
 * @param <T> the Forge type this descriptor validates
 */
public class ForgeDescriptor<T> {

    private final Class<T> type;
    private final List<FieldRule> rules = new ArrayList<>();

    public ForgeDescriptor(Class<T> type) {
        this.type = type;
    }

    public Class<T> getType() {
        return type;
    }

    public ForgeDescriptor<T> required(String field) {
        rules.add(new FieldRule(field, RuleKind.REQUIRED, null, null, null));
        return this;
    }

    public ForgeDescriptor<T> binding(String field, String valueSetUrl, BindingStrength strength) {
        rules.add(new FieldRule(field, RuleKind.BINDING, valueSetUrl, strength, null));
        return this;
    }

    public ForgeDescriptor<T> pattern(String field, String regex) {
        rules.add(new FieldRule(field, RuleKind.PATTERN, null, null, regex));
        return this;
    }

    public List<FieldRule> rules() {
        return List.copyOf(rules);
    }

    public enum RuleKind {
        REQUIRED,
        BINDING,
        PATTERN
    }

    public record FieldRule(String field, RuleKind kind, String valueSetUrl, BindingStrength strength, String regex) {}
}
