package org.helex.forge.gen;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

/**
 * Reads StructureDefinitions out of a FHIR spec bundle.
 *
 * <p>Supported input shapes:
 *
 * <ul>
 *   <li>{@code definitions.json.zip} — the official HL7 FHIR spec bundle. Entries are either
 *       individual StructureDefinition JSON files (rare) or Bundle JSON files whose
 *       {@code entry[].resource} members are the definitions. Both are handled.
 *   <li>A raw {@code *.json} file containing a single StructureDefinition or a Bundle.
 * </ul>
 *
 * <p>Unhandled (for now): IG {@code .tgz} packages. Follow-up work.
 */
final class SdBundleReader {

    private final ObjectMapper mapper = new ObjectMapper();

    List<SdDocument> read(Path input) throws IOException {
        List<Entry> entries = readEntries(input);
        List<SdDocument> out = new ArrayList<>(entries.size());
        for (Entry e : entries) {
            out.add(e.document());
        }
        return out;
    }

    /**
     * Read the bundle as {@link Entry} records that keep both the projected {@link SdDocument}
     * and the raw JsonNode available. Used by the extension pipeline, which needs fields
     * ({@code description}, {@code sliceName}, …) that are not modelled on SdDocument.
     */
    List<Entry> readEntries(Path input) throws IOException {
        if (!Files.exists(input)) {
            throw new IOException("input not found: " + input);
        }
        String name = input.getFileName().toString().toLowerCase();
        if (name.endsWith(".zip")) {
            return readZipEntries(input);
        }
        if (name.endsWith(".json")) {
            try (InputStream in = Files.newInputStream(input)) {
                return readJsonEntries(mapper.readTree(in));
            }
        }
        if (Files.isDirectory(input)) {
            return readDirectoryEntries(input);
        }
        throw new IOException("unsupported input (expected .zip, .json, or a directory): " + input);
    }

    /** Pair of a projected SdDocument and its originating raw JsonNode. */
    record Entry(SdDocument document, JsonNode raw) {}

    private List<Entry> readZipEntries(Path zip) throws IOException {
        List<Entry> out = new ArrayList<>();
        try (InputStream fis = Files.newInputStream(zip);
                ZipInputStream zis = new ZipInputStream(fis)) {
            ZipEntry entry;
            byte[] scratch = new byte[8192];
            while ((entry = zis.getNextEntry()) != null) {
                if (entry.isDirectory() || !entry.getName().endsWith(".json")) {
                    continue;
                }
                // Jackson's readTree(InputStream) closes the underlying ZipInputStream, which
                // prevents reading any subsequent entries. Buffer the entry fully first.
                java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
                int n;
                while ((n = zis.read(scratch)) > 0) {
                    baos.write(scratch, 0, n);
                }
                JsonNode node;
                try {
                    node = mapper.readTree(baos.toByteArray());
                } catch (Exception e) {
                    // Some bundle entries are not JSON (e.g. schemas, XSDs).
                    continue;
                }
                out.addAll(readJsonEntries(node));
            }
        }
        return out;
    }

    private List<Entry> readDirectoryEntries(Path dir) throws IOException {
        List<Entry> out = new ArrayList<>();
        try (var stream = Files.list(dir)) {
            for (Path file : (Iterable<Path>) stream::iterator) {
                if (!Files.isRegularFile(file) || !file.getFileName().toString().endsWith(".json")) {
                    continue;
                }
                try (InputStream in = Files.newInputStream(file)) {
                    JsonNode node = mapper.readTree(in);
                    out.addAll(readJsonEntries(node));
                } catch (Exception e) {
                    // Skip unreadable files; the generator already logs per-input summaries.
                }
            }
        }
        return out;
    }

    private List<Entry> readJsonEntries(JsonNode root) {
        List<Entry> out = new ArrayList<>();
        if (root == null || root.isNull()) {
            return out;
        }
        String rtype = root.path("resourceType").asString("");
        if ("StructureDefinition".equals(rtype)) {
            out.add(new Entry(SdDocument.from(root), root));
            return out;
        }
        if ("Bundle".equals(rtype)) {
            JsonNode entries = root.path("entry");
            if (entries.isArray()) {
                for (JsonNode entry : entries) {
                    JsonNode res = entry.path("resource");
                    if ("StructureDefinition".equals(res.path("resourceType").asString(""))) {
                        out.add(new Entry(SdDocument.from(res), res));
                    }
                }
            }
        }
        return out;
    }
}
