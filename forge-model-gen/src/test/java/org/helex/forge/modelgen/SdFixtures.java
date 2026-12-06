package org.helex.forge.modelgen;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Minimal logical {@code StructureDefinition} JSONs, written by hand so the emitter's tests do not
 * depend on an IG working copy being on the machine.
 */
final class SdFixtures {

    static final String URL_BASE = "https://helex.test/fhir/StructureDefinition/";
    static final String URL_PATTERN = "^https://helex\\.test/fhir/StructureDefinition/([a-z][a-z0-9_-]*)/(.+)$";

    private final List<String> elements = new ArrayList<>();
    private final List<String> extensions = new ArrayList<>();
    private final String subPackage;
    private final String name;
    private String kind = "logical";
    private String rootPath;
    private String baseDefinition;
    private String title;
    private String description;

    private SdFixtures(String subPackage, String name) {
        this.subPackage = subPackage;
        this.name = name;
    }

    static SdFixtures logical(String subPackage, String name) {
        return new SdFixtures(subPackage, name);
    }

    static String url(String subPackage, String name) {
        return URL_BASE + subPackage + "/" + name;
    }

    /**
     * Root the element paths at something other than the model's {@code name} — which is what SUSHI
     * does for a logical model, rooting them at its kebab-case {@code id}.
     */
    SdFixtures rootedAt(String v) {
        this.rootPath = v;
        return this;
    }

    private String root() {
        return rootPath == null ? name : rootPath;
    }

    /** An element at an absolute path, not prefixed with this model's root. */
    SdFixtures rawElement(String absolutePath, String typeCode) {
        elements.add("{\"path\":\"" + absolutePath + "\",\"min\":0,\"max\":\"1\"" + ",\"type\":[{\"code\":\"" + typeCode
                + "\"}]}");
        return this;
    }

    SdFixtures kind(String v) {
        this.kind = v;
        return this;
    }

    SdFixtures baseDefinition(String v) {
        this.baseDefinition = v;
        return this;
    }

    SdFixtures title(String v) {
        this.title = v;
        return this;
    }

    SdFixtures description(String v) {
        this.description = v;
        return this;
    }

    /** An element carrying the two prose fields an IG author writes. */
    SdFixtures documented(String path, String typeCode, String shortText, String definition) {
        return element(path, typeCode, "1", null, shortText, definition);
    }

    /** A single-valued element. */
    SdFixtures element(String path, String typeCode) {
        return element(path, typeCode, "1", null);
    }

    /** A repeating element. */
    SdFixtures list(String path, String typeCode) {
        return element(path, typeCode, "*", null);
    }

    /** An element with a {@code wire-name} override. */
    SdFixtures element(String path, String typeCode, String max, String wireName) {
        return element(path, typeCode, max, wireName, null, null);
    }

    SdFixtures element(String path, String typeCode, String max, String wireName, String shortText, String definition) {
        StringBuilder el = new StringBuilder();
        el.append("{\"path\":\"").append(root()).append('.').append(path).append('"');
        el.append(",\"min\":0,\"max\":\"").append(max).append('"');
        el.append(",\"type\":[{\"code\":\"").append(typeCode).append("\"}]");
        if (shortText != null) {
            el.append(",\"short\":").append(quote(shortText));
        }
        if (definition != null) {
            el.append(",\"definition\":").append(quote(definition));
        }
        if (wireName != null) {
            el.append(",\"extension\":[{\"url\":\"")
                    .append(WireExtensions.WIRE_NAME)
                    .append("\",\"valueString\":\"")
                    .append(wireName)
                    .append("\"}]");
        }
        elements.add(el.append('}').toString());
        return this;
    }

    /** An element that travels as an XML attribute or as its parent's text ({@code wire-form}). */
    SdFixtures formed(String path, String typeCode, String form) {
        elements.add("{\"path\":\"" + root() + "." + path + "\",\"min\":0,\"max\":\"1\""
                + ",\"type\":[{\"code\":\"" + typeCode + "\"}]"
                + ",\"extension\":[{\"url\":\"" + WireExtensions.FORM + "\",\"valueCode\":\"" + form + "\"}]}");
        return this;
    }

    SdFixtures extensionCode(String url, String code) {
        extensions.add("{\"url\":\"" + url + "\",\"valueCode\":\"" + code + "\"}");
        return this;
    }

    SdFixtures extensionString(String url, String value) {
        extensions.add("{\"url\":\"" + url + "\",\"valueString\":\"" + value + "\"}");
        return this;
    }

    SdFixtures extensionUri(String url, String value) {
        extensions.add("{\"url\":\"" + url + "\",\"valueUri\":\"" + value + "\"}");
        return this;
    }

    /**
     * Declare this model a wire type with a direction but no root element name: a type a message is
     * built from rather than a message.
     */
    SdFixtures wireType(String direction) {
        return extensionCode(WireExtensions.DIRECTION, direction);
    }

    /** Declare this model a wire request with the given XML root element name. */
    SdFixtures wireRequest(String rootName) {
        return extensionCode(WireExtensions.DIRECTION, "request").extensionString(WireExtensions.WIRE_NAME, rootName);
    }

    /** Declare this model a wire response with the given XML root element name. */
    SdFixtures wireResponse(String rootName) {
        return extensionCode(WireExtensions.DIRECTION, "response").extensionString(WireExtensions.WIRE_NAME, rootName);
    }

    String json() {
        StringBuilder sb = new StringBuilder("{\"resourceType\":\"StructureDefinition\"");
        sb.append(",\"name\":\"").append(name).append('"');
        sb.append(",\"url\":\"").append(url(subPackage, name)).append('"');
        sb.append(",\"kind\":\"").append(kind).append('"');
        if (baseDefinition != null) {
            sb.append(",\"baseDefinition\":\"").append(baseDefinition).append('"');
        }
        if (title != null) {
            sb.append(",\"title\":").append(quote(title));
        }
        if (description != null) {
            sb.append(",\"description\":").append(quote(description));
        }
        if (!extensions.isEmpty()) {
            sb.append(",\"extension\":[").append(String.join(",", extensions)).append(']');
        }
        sb.append(",\"differential\":{\"element\":[{\"path\":\"").append(root()).append("\"}");
        for (String el : elements) {
            sb.append(',').append(el);
        }
        return sb.append("]}}").toString();
    }

    /** Write this SD into {@code dir} under the name the emitter looks for. */
    Path writeTo(Path dir) throws IOException {
        Files.createDirectories(dir);
        Path file = dir.resolve("StructureDefinition-" + subPackage + "-" + name + ".json");
        Files.writeString(file, json(), StandardCharsets.UTF_8);
        return file;
    }

    /**
     * A JSON string literal. The prose fixtures carry quotes, backslashes and newlines on purpose —
     * that is the input the escaping exists for — so they cannot be concatenated in raw.
     */
    private static String quote(String text) {
        StringBuilder sb = new StringBuilder("\"");
        for (char c : text.toCharArray()) {
            switch (c) {
                case '"' -> sb.append("\\\"");
                case '\\' -> sb.append("\\\\");
                case '\n' -> sb.append("\\n");
                case '\r' -> sb.append("\\r");
                case '\t' -> sb.append("\\t");
                default -> {
                    if (c < 0x20) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
                }
            }
        }
        return sb.append('"').toString();
    }

    /** A spec over {@code input}/{@code output} for the fixture URL convention. */
    static LogicalModelSpec.Builder spec(Path input, Path output) {
        return LogicalModelSpec.builder()
                .generatorName("forge-test-gen")
                .basePackage("org.helex.forge.modelgen.probe")
                .urlPattern(URL_PATTERN)
                .typeNaming(TypeNaming.fromGroups(1, 2))
                .inputDir(input)
                .outputDir(output);
    }
}
