package org.helex.forge.validator;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Element;
import org.helex.forge.datatype.LocalizedName;
import org.helex.forge.registry.ForgeRegistry;
import org.helex.forge.validation.BindingStrength;
import org.helex.forge.validation.ForgeBinding;
import org.helex.forge.validation.ForgeDescriptor;
import org.helex.forge.validation.ForgePattern;
import org.helex.forge.validation.ForgeRequired;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.Validatable;
import org.helex.forge.validation.ValidationError;

/**
 * Phase-1 validator for Forge objects.
 *
 * <p>Walks the object graph reflectively and applies three kinds of rules:
 *
 * <ul>
 *   <li><b>Field annotations</b> — {@link ForgeRequired}, {@link ForgeBinding}, {@link
 *       ForgePattern} declared on individual fields.
 *   <li><b>Type descriptors</b> — rules registered in {@link ForgeRegistry} against the runtime
 *       class of the object being validated.
 *   <li><b>Entity descriptors</b> — rules registered against an entity path (e.g.
 *       {@code "mpi.patient"}) that compose with the type-level rules above.
 * </ul>
 *
 * <p>Terminology bindings delegate to a {@link TerminologyClient}. Recursion through lists and
 * nested Forge elements is automatic. A visited-set prevents cycles.
 *
 * <p>Out of scope: FHIRPath invariants, slicing, cross-field constraints. Those belong to
 * phase-2 validation which lives outside {@code forge-core}.
 */
public class ForgeValidator {

    private static final String CODE_REQUIRED = "required";
    private static final String CODE_PATTERN = "pattern";
    private static final String CODE_BINDING = "binding";

    private final ForgeRegistry registry;
    private final TerminologyClient terminologyClient;

    public ForgeValidator(ForgeRegistry registry, TerminologyClient terminologyClient) {
        this.registry = registry;
        this.terminologyClient = terminologyClient == null ? TerminologyClient.NOOP : terminologyClient;
    }

    public ForgeRegistry getRegistry() {
        return registry;
    }

    public TerminologyClient getTerminologyClient() {
        return terminologyClient;
    }

    /**
     * Validate {@code value} against all descriptors registered for its type and the optional
     * entity path.
     */
    public List<ValidationError> validate(Object value, String entityPath) {
        List<ValidationError> errors = new ArrayList<>();
        if (value == null) {
            return errors;
        }

        Set<Object> visited = new HashSet<>();
        String rootPath = entityPath != null ? entityPath : "";
        walk(value, rootPath, errors, visited);

        // Entity-level descriptor rules (keyed by entity path, not by class).
        if (entityPath != null) {
            registry.getEntityDescriptor(entityPath)
                    .ifPresent(desc -> applyDescriptor(desc, value, entityPath, errors));
        }

        return errors;
    }

    // ------------------------------------------------------------------------------------------
    // Recursive walker
    // ------------------------------------------------------------------------------------------

    private void walk(Object value, String path, List<ValidationError> errors, Set<Object> visited) {
        if (value == null) {
            return;
        }
        if (!visited.add(identity(value))) {
            return;
        }

        // Apply a type-level descriptor if registered.
        registry.getTypeDescriptor(value.getClass()).ifPresent(desc -> applyDescriptor(desc, value, path, errors));

        // If the value implements Validatable, call its validate() method and merge the errors
        // with the walker's current path prefix.
        if (value instanceof Validatable v) {
            List<ValidationError> classErrors = v.validate(terminologyClient);
            if (classErrors != null) {
                for (ValidationError err : classErrors) {
                    String prefixedPath = path.isEmpty()
                            ? err.path()
                            : (err.path() == null || err.path().isEmpty() ? path : path + "." + err.path());
                    errors.add(new ValidationError(prefixedPath, err.code(), err.message()));
                }
            }
        }

        // LocalizedName extends HashMap — descriptors still apply, but we must not reflect into
        // its fields (java.util is not open to unnamed modules on JDK 17+).
        if (value instanceof LocalizedName) {
            return;
        }

        // Walk declared fields of this class and its Forge-level superclasses. Stop at the first
        // class that is not a Forge-managed type (Element / Resource subclass or @TypeForged).
        // This prevents reflection into java.util.* and other JDK internals.
        for (Class<?> c = value.getClass();
                c != null && c != Object.class && isForgeManagedClass(c);
                c = c.getSuperclass()) {
            for (Field field : c.getDeclaredFields()) {
                if (field.isSynthetic() || java.lang.reflect.Modifier.isStatic(field.getModifiers())) {
                    continue;
                }
                Object fieldValue = readField(field, value);
                String fieldPath = path.isEmpty() ? field.getName() : path + "." + field.getName();

                applyFieldAnnotations(field, fieldValue, fieldPath, errors);

                // Recurse into Forge-typed children and collections.
                recurseInto(fieldValue, fieldPath, errors, visited);
            }
        }
    }

    private static boolean isForgeManagedClass(Class<?> type) {
        if (type == null) {
            return false;
        }
        if (Element.class.isAssignableFrom(type)) {
            return true;
        }
        // Walk up to detect Forge resource base classes without a hard dependency on
        // forge-core's own resource package (they live in a sibling package).
        String packageName = type.getPackageName();
        if (packageName.startsWith("org.helex.forge.resource")) {
            return true;
        }
        if (packageName.startsWith("org.helex.forge.datatype")) {
            return true;
        }
        if (packageName.startsWith("org.helex.forge.extension")) {
            return true;
        }
        return type.isAnnotationPresent(org.helex.forge.validation.TypeForged.class);
    }

    private void recurseInto(Object value, String path, List<ValidationError> errors, Set<Object> visited) {
        if (value == null) {
            return;
        }
        if (value instanceof Collection<?> coll) {
            int i = 0;
            for (Object item : coll) {
                if (shouldRecurse(item)) {
                    walk(item, path + "[" + i + "]", errors, visited);
                }
                i++;
            }
        } else if (value instanceof Map<?, ?> map) {
            for (Map.Entry<?, ?> e : map.entrySet()) {
                if (shouldRecurse(e.getValue())) {
                    walk(e.getValue(), path + "[" + e.getKey() + "]", errors, visited);
                }
            }
        } else if (shouldRecurse(value)) {
            walk(value, path, errors, visited);
        }
    }

    private static boolean shouldRecurse(Object value) {
        if (value == null) {
            return false;
        }
        // Never descend into LocalizedName (it is a Map subclass and would explode the walker
        // without adding signal). Its own @TypeForged rule set, if any, is applied at the
        // outer field level.
        if (value instanceof LocalizedName) {
            return false;
        }
        Class<?> type = value.getClass();
        if (Element.class.isAssignableFrom(type)) {
            return true;
        }
        return type.isAnnotationPresent(org.helex.forge.validation.TypeForged.class);
    }

    // ------------------------------------------------------------------------------------------
    // Annotation-driven rules
    // ------------------------------------------------------------------------------------------

    private void applyFieldAnnotations(Field field, Object value, String path, List<ValidationError> errors) {
        ForgeRequired required = field.getAnnotation(ForgeRequired.class);
        if (required != null && isEmpty(value)) {
            errors.add(new ValidationError(path, CODE_REQUIRED, required.message()));
        }

        ForgePattern pattern = field.getAnnotation(ForgePattern.class);
        if (pattern != null && value instanceof String s && !s.isEmpty()) {
            if (!Pattern.compile(pattern.value()).matcher(s).matches()) {
                errors.add(new ValidationError(path, CODE_PATTERN, pattern.message()));
            }
        }

        ForgeBinding binding = field.getAnnotation(ForgeBinding.class);
        if (binding != null && value != null) {
            applyBinding(binding, value, path, errors);
        }
    }

    private void applyBinding(ForgeBinding binding, Object value, String path, List<ValidationError> errors) {
        if (binding.strength() == BindingStrength.EXAMPLE) {
            return; // illustrative only — never blocks.
        }

        String system = null;
        String code = null;

        if (value instanceof String s) {
            code = s;
        } else if (value instanceof Coding c) {
            system = c.getSystem();
            code = c.getCode();
        } else if (value instanceof org.helex.forge.datatype.CodeableConcept cc && cc.getCoding() != null) {
            // Validate any coding in the CodeableConcept. For REQUIRED strength all must pass;
            // for softer strengths at least one hit is enough.
            boolean anyOk = false;
            boolean allOk = !cc.getCoding().isEmpty();
            for (Coding coding : cc.getCoding()) {
                boolean ok = terminologyClient.validateCode(binding.valueSet(), coding.getSystem(), coding.getCode());
                anyOk = anyOk || ok;
                allOk = allOk && ok;
            }
            boolean good = binding.strength() == BindingStrength.REQUIRED ? allOk : anyOk;
            if (!good) {
                errors.add(new ValidationError(
                        path, CODE_BINDING, "value is not a member of ValueSet " + binding.valueSet()));
            }
            return;
        } else {
            return; // unsupported shape — quietly skip rather than reject.
        }

        if (code == null || code.isEmpty()) {
            return;
        }
        if (!terminologyClient.validateCode(binding.valueSet(), system, code)) {
            errors.add(
                    new ValidationError(path, CODE_BINDING, "value is not a member of ValueSet " + binding.valueSet()));
        }
    }

    // ------------------------------------------------------------------------------------------
    // Descriptor-driven rules
    // ------------------------------------------------------------------------------------------

    private void applyDescriptor(
            ForgeDescriptor<?> descriptor, Object value, String basePath, List<ValidationError> errors) {
        for (ForgeDescriptor.FieldRule rule : descriptor.rules()) {
            Object fieldValue = readByName(value, rule.field());
            String path = basePath.isEmpty() ? rule.field() : basePath + "." + rule.field();

            switch (rule.kind()) {
                case REQUIRED -> {
                    if (isEmpty(fieldValue)) {
                        errors.add(new ValidationError(path, CODE_REQUIRED, "Field is required"));
                    }
                }
                case PATTERN -> {
                    if (fieldValue instanceof String s
                            && !s.isEmpty()
                            && !Pattern.compile(rule.regex()).matcher(s).matches()) {
                        errors.add(new ValidationError(path, CODE_PATTERN, "Value does not match expected pattern"));
                    }
                }
                case BINDING -> {
                    if (fieldValue != null) {
                        ForgeBinding synthetic = syntheticBinding(rule.valueSetUrl(), rule.strength());
                        applyBinding(synthetic, fieldValue, path, errors);
                    }
                }
            }
        }
    }

    private static ForgeBinding syntheticBinding(String valueSet, BindingStrength strength) {
        return new ForgeBinding() {
            @Override
            public Class<? extends java.lang.annotation.Annotation> annotationType() {
                return ForgeBinding.class;
            }

            @Override
            public String valueSet() {
                return valueSet;
            }

            @Override
            public BindingStrength strength() {
                return strength;
            }
        };
    }

    // ------------------------------------------------------------------------------------------
    // Reflection helpers
    // ------------------------------------------------------------------------------------------

    private static Object readField(Field field, Object target) {
        try {
            field.setAccessible(true);
            return field.get(target);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Cannot read field " + field, e);
        }
    }

    private static Object readByName(Object target, String fieldName) {
        if (target == null || fieldName == null) {
            return null;
        }
        for (Class<?> c = target.getClass(); c != null && c != Object.class; c = c.getSuperclass()) {
            try {
                Field f = c.getDeclaredField(fieldName);
                return readField(f, target);
            } catch (NoSuchFieldException ignored) {
                // continue walking up the hierarchy
            }
        }
        return null;
    }

    private static boolean isEmpty(Object value) {
        if (value == null) {
            return true;
        }
        if (value instanceof String s) {
            return s.isEmpty();
        }
        if (value instanceof Collection<?> c) {
            return c.isEmpty();
        }
        if (value instanceof Map<?, ?> m) {
            return m.isEmpty();
        }
        return false;
    }

    private static IdentityKey identity(Object value) {
        return new IdentityKey(value);
    }

    /** Identity-based set key so {@code equals}/{@code hashCode} on Forge types don't confuse the walker. */
    private record IdentityKey(Object value) {
        @Override
        public boolean equals(Object o) {
            return o instanceof IdentityKey other && other.value == value;
        }

        @Override
        public int hashCode() {
            return System.identityHashCode(value);
        }
    }
}
