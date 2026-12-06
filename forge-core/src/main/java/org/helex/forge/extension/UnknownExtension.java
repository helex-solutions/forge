package org.helex.forge.extension;

import tools.jackson.databind.JsonNode;

/**
 * Fallback container for FHIR extensions whose URL is not registered in {@code ForgeUrls}.
 *
 * <p>Preserves the original FHIR JSON without interpretation so external resources can round-trip
 * through Forge without data loss. Not validated by {@code ForgeValidator}.
 */
public class UnknownExtension extends ExtensionModel {

    private String url;
    private JsonNode rawJson;

    @Override
    public String getUrl() {
        return url;
    }

    public UnknownExtension setUrl(String url) {
        this.url = url;
        return this;
    }

    public JsonNode getRawJson() {
        return rawJson;
    }

    public UnknownExtension setRawJson(JsonNode rawJson) {
        this.rawJson = rawJson;
        return this;
    }
}
