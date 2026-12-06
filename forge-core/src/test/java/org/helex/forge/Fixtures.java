package org.helex.forge;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.resource.Resource;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.node.ObjectNode;

/**
 * Test helper for the FHIR example JSON under {@code src/test/resources/fixtures/}.
 *
 * <p>Two kinds of fixture, two comparisons:
 *
 * <ul>
 *   <li>The files directly under {@code fixtures/} are trimmed copies of the HL7 R5 spec examples
 *       (narrative and {@code contained} removed, date-precision {@code dateTime}s widened to full
 *       timestamps). {@link #assertRoundTrip} reads one into the class the test names and compares
 *       what {@code ForgeMapper.toJson} writes back with the fixture minus {@code resourceType} —
 *       the <em>stored</em> form, which carries none.
 *   <li>Whole examples, narrative, {@code contained} resources and day-only {@code dateTime}s
 *       included (a national IG's examples live with that IG's module, as {@code forge-ee}'s do).
 *       {@link #assertWireRoundTrip} reads one with {@code ForgeMapper.readResource} and compares
 *       what {@code ForgeMapper.writeResource} writes back with the whole fixture — the
 *       <em>wire</em> form.
 * </ul>
 *
 * <p>Either way every element in the example must survive read → write untouched. Where Forge does
 * not model an element, {@link #assertWireRoundTrip} takes its path <em>by name</em>; there is no way
 * to ignore unknown content wholesale, and a path that matches nothing fails the test, so the list
 * cannot go stale.
 */
public final class Fixtures {

    private Fixtures() {}

    public static String read(String name) {
        try (InputStream in = Fixtures.class.getResourceAsStream("/fixtures/" + name)) {
            if (in == null) {
                throw new IllegalArgumentException("no fixture " + name);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public static <T> T load(String name, Class<T> type) {
        return ForgeMapper.fromJson(read(name), type);
    }

    /**
     * Read the fixture into {@code type}, write it, read it again, and assert that (a) the second
     * write is byte-identical to the first and (b) the written JSON equals the fixture minus
     * {@code resourceType}. Returns the re-read instance for typed assertions.
     */
    public static <T> T assertRoundTrip(String name, Class<T> type) {
        String source = read(name);
        T first = ForgeMapper.fromJson(source, type);
        String json = ForgeMapper.toJson(first);
        T second = ForgeMapper.fromJson(json, type);
        assertThat(ForgeMapper.toJson(second))
                .as("write→read→write of %s is stable", name)
                .isEqualTo(json);

        JsonNode expected = tree(source);
        ((ObjectNode) expected).remove("resourceType");
        assertThat(tree(json)).as("Forge writes back every element of %s", name).isEqualTo(expected);
        return second;
    }

    /**
     * Read the fixture by its {@code resourceType}, write it in wire form, read that again, and
     * assert that (a) the second write is byte-identical to the first, (b) {@code resourceType} is
     * the first element written and (c) the written JSON equals the fixture minus {@code
     * unmodelled}. Returns the re-read resource for typed assertions.
     *
     * @param unmodelled the elements of this fixture Forge has no field for, as dotted paths from
     *     the root ({@code communication}, {@code entry.resource.communication}); a path through an
     *     array applies to each of its items. Each must be present in the fixture.
     */
    public static Resource assertWireRoundTrip(String name, String... unmodelled) {
        return assertWireRoundTripOf(name, read(name), unmodelled);
    }

    /** {@link #assertWireRoundTrip} for JSON the test assembled itself; {@code name} labels the failures. */
    public static Resource assertWireRoundTripOf(String name, String source, String... unmodelled) {
        Resource first = ForgeMapper.readResource(source);
        String json = ForgeMapper.writeResource(first);
        Resource second = ForgeMapper.readResource(json);
        assertThat(ForgeMapper.writeResource(second))
                .as("write→read→write of %s is stable", name)
                .isEqualTo(json);
        assertThat(json).as("%s is written with resourceType first", name).startsWith("{\"resourceType\":\"");

        JsonNode expected = tree(source);
        for (String path : unmodelled) {
            assertThat(remove(expected, path.split("\\."), 0))
                    .as("unmodelled element %s is present in %s", path, name)
                    .isPositive();
        }
        assertThat(tree(json)).as("Forge writes back every element of %s", name).isEqualTo(expected);
        return second;
    }

    /** Removes the element at {@code path} below {@code node}; returns how many were removed. */
    private static int remove(JsonNode node, String[] path, int at) {
        if (node.isArray()) {
            int removed = 0;
            for (JsonNode item : node) {
                removed += remove(item, path, at);
            }
            return removed;
        }
        if (!node.isObject() || !node.has(path[at])) {
            return 0;
        }
        if (at == path.length - 1) {
            ((ObjectNode) node).remove(path[at]);
            return 1;
        }
        return remove(node.get(path[at]), path, at + 1);
    }

    public static JsonNode tree(String json) {
        return ForgeMapper.instance().readTree(json);
    }
}
