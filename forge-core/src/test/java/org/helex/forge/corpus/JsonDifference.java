package org.helex.forge.corpus;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.cfg.JsonNodeFeature;
import tools.jackson.databind.json.JsonMapper;

/**
 * Whether two JSON trees hold the same resource: the same elements with the same values, whatever
 * the order of an object's members. It tells whether a resource came through a model whole — a
 * tolerant reader passes over what it does not know without a word.
 *
 * <p>The rule is the one flint-server, a separate Helex FHIR server project, decides the same
 * question by (its {@code ResourceJson.difference}), ported so that Forge's tables and flint's are
 * held to one measure. A model writes some things its own way without changing what they say, and those are
 * not differences:
 *
 * <ul>
 *   <li>a narrative ({@code div}) with its XHTML laid out otherwise;
 *   <li>base64 without the line breaks it came with;
 *   <li>a list without the {@code null}s at its end, which only kept a list of primitives as long
 *       as the list of their extensions.
 * </ul>
 *
 * <p>Everything else is one. In particular a number is compared as it is written: {@code 1.0} and
 * {@code 1.00} differ, because FHIR gives the precision of a decimal meaning.
 */
final class JsonDifference {

    private static final JsonMapper JSON = JsonMapper.builder()
            .enable(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS)
            .enable(DeserializationFeature.USE_BIG_INTEGER_FOR_INTS)
            .enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS)
            .enable(DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY)
            .disable(JsonNodeFeature.STRIP_TRAILING_BIGDECIMAL_ZEROES)
            .build();

    private JsonDifference() {}

    /** A resource as a tree that keeps every digit of its numbers. */
    static JsonNode tree(byte[] json) {
        return JSON.readTree(json);
    }

    /** As {@link #tree(byte[])}. */
    static JsonNode tree(String json) {
        return JSON.readTree(json);
    }

    /**
     * Where two trees first differ, as a path with positions ({@code Patient.name[0].nonsense});
     * {@code null} when they hold the same.
     *
     * @param path what the trees are, to start the path with: the resource type
     */
    static String first(JsonNode before, JsonNode after, String path) {
        List<String> found = new ArrayList<>(1);
        walk(before, after, path, true, found);
        return found.isEmpty() ? null : found.get(0);
    }

    /**
     * Every place two trees differ, as paths without positions ({@code Patient.contact.name}), each
     * with what became of it: {@code -} in the first tree only, {@code +} in the second only,
     * {@code ~} another value, {@code #} a list of another length. Empty exactly when {@link #first}
     * is {@code null}. A path is named once however many times it differs.
     */
    static List<String> all(JsonNode before, JsonNode after, String path) {
        List<String> found = new ArrayList<>();
        walk(before, after, path, false, found);
        return found.stream().distinct().toList();
    }

    /**
     * @param positions {@code true} for the one path of {@link #first}: positions in it, no sign,
     *     and the walk stops at the first difference
     */
    private static void walk(JsonNode before, JsonNode after, String path, boolean positions, List<String> found) {
        if (before.isObject() && after.isObject()) {
            for (Iterator<Map.Entry<String, JsonNode>> members =
                            before.properties().iterator();
                    members.hasNext(); ) {
                Map.Entry<String, JsonNode> member = members.next();
                JsonNode other = after.get(member.getKey());
                String at = path + "." + member.getKey();
                if (other == null) {
                    found.add(positions ? at : "-" + at);
                } else if (member.getKey().equals("div") && member.getValue().isString() && other.isString()) {
                    if (!sameNarrative(member.getValue().asString(), other.asString())) {
                        found.add(positions ? at : "~" + at);
                    }
                } else {
                    walk(member.getValue(), other, at, positions, found);
                }
                if (positions && !found.isEmpty()) {
                    return;
                }
            }
            for (Iterator<String> names = after.propertyNames().iterator(); names.hasNext(); ) {
                String name = names.next();
                if (!before.has(name)) {
                    found.add(positions ? path + "." + name : "+" + path + "." + name);
                    if (positions) {
                        return;
                    }
                }
            }
            return;
        }
        if (before.isArray() && after.isArray()) {
            int length = Math.max(withoutNullsAtTheEnd(before), withoutNullsAtTheEnd(after));
            if (length > Math.min(before.size(), after.size())) {
                found.add(positions ? path : "#" + path);
                return;
            }
            for (int i = 0; i < length; i++) {
                walk(before.get(i), after.get(i), positions ? path + "[" + i + "]" : path, positions, found);
                if (positions && !found.isEmpty()) {
                    return;
                }
            }
            return;
        }
        if (!sameValue(before, after)) {
            found.add(positions ? path : "~" + path);
        }
    }

    private static boolean sameValue(JsonNode before, JsonNode after) {
        if (before.isString() && after.isString()) {
            if (before.asString().equals(after.asString())) {
                return true;
            }
            // base64Binary may be broken into lines; what it encodes is the same. Only what is
            // base64 and nothing else: whole groups of four, and no white space but line breaks.
            String a = before.asString().replaceAll("[\\r\\n\\t ]", "");
            boolean base64 = a.length() % 4 == 0
                    && a.matches("[A-Za-z0-9+/]+={0,2}")
                    && !before.asString().trim().contains("  ");
            return base64 && a.equals(after.asString().replaceAll("[\\r\\n\\t ]", ""));
        }
        if (before.isNumber() && after.isNumber()) {
            // As written: Jackson 2 holds 1.0 and 1.00 to be equal, FHIR does not. And an integer
            // is never a decimal, though 1e0 and 1 print alike.
            return before.isIntegralNumber() == after.isIntegralNumber()
                    && before.asString().equals(after.asString());
        }
        return before.equals(after);
    }

    private static int withoutNullsAtTheEnd(JsonNode array) {
        int length = array.size();
        while (length > 0 && array.get(length - 1).isNull()) {
            length--;
        }
        return length;
    }

    // ---------------------------------------------------------------------------------------
    // Narratives: two pieces of XHTML say the same when they hold the same elements, attributes
    // with their values, and text — white space and comments aside.
    // ---------------------------------------------------------------------------------------

    static boolean sameNarrative(String a, String b) {
        if (a.equals(b)) {
            return true;
        }
        try {
            return sameContent(parse(xhtml(a)), parse(xhtml(b)));
        } catch (Exception notXml) {
            return false;
        }
    }

    /**
     * XHTML names characters XML does not ({@code &nbsp;}), and a narrative written by hand uses
     * them; a model writes the character itself. The usual ones are turned into the character they
     * name. A name not known here leaves the narrative unreadable as XML, and it is then compared
     * as text.
     */
    private static String xhtml(String narrative) {
        if (narrative.indexOf('&') < 0) {
            return narrative;
        }
        String text = narrative;
        for (String[] entity : XHTML_ENTITIES) {
            text = text.replace("&" + entity[0] + ";", entity[1]);
        }
        return text;
    }

    private static final String[][] XHTML_ENTITIES = {
        {"nbsp", "\u00a0"}, {"copy", "\u00a9"}, {"reg", "\u00ae"}, {"trade", "\u2122"}, {"deg", "\u00b0"},
        {"plusmn", "\u00b1"}, {"micro", "\u00b5"}, {"middot", "\u00b7"}, {"sect", "\u00a7"}, {"para", "\u00b6"},
        {"laquo", "\u00ab"}, {"raquo", "\u00bb"}, {"times", "\u00d7"}, {"divide", "\u00f7"}, {"frac12", "\u00bd"},
        {"frac14", "\u00bc"}, {"frac34", "\u00be"}, {"sup1", "\u00b9"}, {"sup2", "\u00b2"}, {"sup3", "\u00b3"},
        {"ndash", "\u2013"}, {"mdash", "\u2014"}, {"lsquo", "\u2018"}, {"rsquo", "\u2019"}, {"ldquo", "\u201c"},
        {"rdquo", "\u201d"}, {"bull", "\u2022"}, {"hellip", "\u2026"}, {"euro", "\u20ac"}, {"pound", "\u00a3"},
        {"yen", "\u00a5"}, {"cent", "\u00a2"}, {"le", "\u2264"}, {"ge", "\u2265"}, {"ne", "\u2260"},
        {"rarr", "\u2192"}, {"larr", "\u2190"},
    };

    private static Element parse(String xml) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        // No document type, so no entity of the example's making and nothing fetched from anywhere.
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        factory.setXIncludeAware(false);
        factory.setExpandEntityReferences(false);
        // With no document type there is no entity to bound, and the limits meant for them count
        // every &gt; and &quot; of a large narrative instead. The limit on depth stays.
        for (String limit : new String[] {"jdk.xml.maxGeneralEntitySizeLimit", "jdk.xml.totalEntitySizeLimit"}) {
            try {
                factory.setAttribute(limit, "0");
            } catch (IllegalArgumentException notThisParser) {
                // another parser than the JDK's own: it has its own limits
            }
        }
        javax.xml.parsers.DocumentBuilder builder = factory.newDocumentBuilder();
        builder.setErrorHandler(new org.xml.sax.helpers.DefaultHandler() {
            @Override
            public void error(org.xml.sax.SAXParseException e) throws org.xml.sax.SAXException {
                throw e;
            }

            @Override
            public void fatalError(org.xml.sax.SAXParseException e) throws org.xml.sax.SAXException {
                throw e; // a narrative that is not XML is compared as text, not printed
            }
        });
        return builder.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)))
                .getDocumentElement();
    }

    private static boolean sameContent(Node a, Node b) {
        List<Node> first = content(a);
        List<Node> second = content(b);
        if (first.size() != second.size()) {
            return false;
        }
        for (int i = 0; i < first.size(); i++) {
            Node one = first.get(i);
            Node other = second.get(i);
            if (one instanceof Element element) {
                if (!(other instanceof Element twin)
                        || !name(element).equals(name(twin))
                        || !values(element).equals(values(twin))
                        || !sameContent(element, twin)) {
                    return false;
                }
            } else if (other instanceof Element || !text(one).equals(text(other))) {
                return false;
            }
        }
        return true;
    }

    /** The children that are content: elements, and text that is not only white space, runs of it joined. */
    private static List<Node> content(Node parent) {
        List<Node> content = new ArrayList<>();
        StringBuilder run = null;
        for (Node node = parent.getFirstChild(); node != null; node = node.getNextSibling()) {
            if (node instanceof Element) {
                run = null;
                content.add(node);
            } else if (node instanceof org.w3c.dom.CharacterData && !(node instanceof org.w3c.dom.Comment)) {
                if (text(node).isEmpty()) {
                    continue;
                }
                if (run == null) {
                    run = new StringBuilder();
                    content.add(parent.getOwnerDocument().createTextNode(""));
                }
                run.append(' ').append(node.getNodeValue());
                content.get(content.size() - 1).setNodeValue(run.toString());
            }
        }
        return content;
    }

    private static String text(Node node) {
        return node.getNodeValue() == null
                ? ""
                : node.getNodeValue().replaceAll("\\s+", " ").trim();
    }

    private static Map<String, String> values(Element element) {
        Map<String, String> values = new TreeMap<>();
        NamedNodeMap attributes = element.getAttributes();
        for (int i = 0; i < attributes.getLength(); i++) {
            Node attribute = attributes.item(i);
            if (!XMLConstants.XMLNS_ATTRIBUTE_NS_URI.equals(attribute.getNamespaceURI())) {
                values.put(
                        "{" + attribute.getNamespaceURI() + "}" + attribute.getLocalName(), attribute.getNodeValue());
            }
        }
        return values;
    }

    private static String name(Element element) {
        return element.getLocalName() == null ? element.getNodeName() : element.getLocalName();
    }
}
