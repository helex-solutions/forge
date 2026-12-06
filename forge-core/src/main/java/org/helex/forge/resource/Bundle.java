package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Signature;
import org.helex.forge.util.Lists;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Bundle — a container for a collection of resources: a search result, a transaction, a
 * document, a message.
 *
 * <p>Hand-written in FHIR <b>R5</b> shape. A Bundle is a {@link Resource}, not a {@link
 * DomainResource}: it has no narrative, no {@code contained} and no extensions of its own.
 *
 * <p>{@code entry.resource}, {@code entry.response.outcome} and {@code issues} are typed as the
 * abstract {@link Resource}. Read and written through {@code ForgeMapper} (which registers {@code ForgeModule}),
 * each is resolved to its Forge class by its {@code resourceType} and written with {@code
 * resourceType} first. A mapper without {@code ForgeModule} can neither read nor type them.
 *
 * <p>See https://hl7.org/fhir/R5/bundle.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Bundle")
public abstract class Bundle extends Resource {

    /** Persistent identifier for the bundle. */
    private Identifier identifier;

    /** document | message | transaction | transaction-response | batch | batch-response | history | searchset | collection | subscription-notification (1..1). */
    private String type;

    /** When the bundle was assembled. */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime timestamp;

    /** If search, the total number of matches. */
    private Integer total;

    /** Links related to this Bundle ({@code self}, {@code next}, …). */
    private List<Link> link;

    private List<Entry> entry;

    /** {@code Bundle.link} and {@code Bundle.entry.link}. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Link extends BackboneElement {

        /** IANA link relation: {@code self}, {@code next}, {@code previous}, … (1..1). */
        private String relation;

        /** Reference details for the link (1..1). */
        private String url;
    }

    /** {@code Bundle.entry} — one resource, or the information about one. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Entry extends BackboneElement {

        private List<Link> link;

        /** URI for the resource (absolute URL server address, URI for UUID/OID, …). */
        private String fullUrl;

        /** The resource in the bundle, resolved by its {@code resourceType}. */
        private Resource resource;

        private Search search;

        private Request request;

        private Response response;

        /** {@code Bundle.entry.search} — why a search result contains this entry. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Search extends BackboneElement {

            /** match | include | outcome — why this entry is in the result set. */
            private String mode;

            /** Search ranking, between 0 and 1. */
            private BigDecimal score;
        }

        /** {@code Bundle.entry.request} — how to process the entry in a transaction or batch. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Request extends BackboneElement {

            /** GET | HEAD | POST | PUT | DELETE | PATCH (1..1). */
            private String method;

            /** URL for the HTTP equivalent of this entry (1..1). */
            private String url;

            private String ifNoneMatch;

            @JsonFormat(shape = JsonFormat.Shape.STRING)
            private OffsetDateTime ifModifiedSince;

            private String ifMatch;

            private String ifNoneExist;
        }

        /** {@code Bundle.entry.response} — the result of processing the entry. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Response extends BackboneElement {

            /** Status response code, with an optional text description (1..1). */
            private String status;

            private String location;

            private String etag;

            @JsonFormat(shape = JsonFormat.Shape.STRING)
            private OffsetDateTime lastModified;

            /** An {@code OperationOutcome} with hints and warnings, resolved by its {@code resourceType}. */
            private Resource outcome;
        }

        public Entry addLink(Link l) {
            this.link = Lists.add(this.link, l);
            return this;
        }
    }

    public Bundle addLink(Link l) {
        this.link = Lists.add(this.link, l);
        return this;
    }

    public Bundle addEntry(Entry e) {
        this.entry = Lists.add(this.entry, e);
        return this;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Bundle", fhirVersion = "4.0.1")
    @ElementOrder({"identifier", "type", "timestamp", "total", "link", "entry", "signature"})
    public static class R4 extends Bundle {
        private Signature signature;

        @Override
        public R4 setIdentifier(Identifier identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setTimestamp(OffsetDateTime timestamp) {
            super.setTimestamp(timestamp);
            return this;
        }

        @Override
        public R4 setTotal(Integer total) {
            super.setTotal(total);
            return this;
        }

        @Override
        public R4 setLink(List<Link> link) {
            super.setLink(link);
            return this;
        }

        @Override
        public R4 setEntry(List<Entry> entry) {
            super.setEntry(entry);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R4 addLink(Link l) {
            super.addLink(l);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R4 addEntry(Entry e) {
            super.addEntry(e);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Bundle", fhirVersion = "5.0.0")
    @ElementOrder({"identifier", "type", "timestamp", "total", "link", "entry", "signature", "issues"})
    public static class R5 extends Bundle {

        /** Digital signature. */
        private Signature signature;

        /** Issues with the Bundle as a whole — an {@code OperationOutcome}. */
        private Resource issues;

        @Override
        public R5 setIdentifier(Identifier identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setTimestamp(OffsetDateTime timestamp) {
            super.setTimestamp(timestamp);
            return this;
        }

        @Override
        public R5 setTotal(Integer total) {
            super.setTotal(total);
            return this;
        }

        @Override
        public R5 setLink(List<Link> link) {
            super.setLink(link);
            return this;
        }

        @Override
        public R5 setEntry(List<Entry> entry) {
            super.setEntry(entry);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addLink(Link l) {
            super.addLink(l);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addEntry(Entry e) {
            super.addEntry(e);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Bundle", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({"identifier", "type", "timestamp", "total", "link", "entry", "issues"})
    public static class R6 extends Bundle {
        private Resource issues;

        @Override
        public R6 setIdentifier(Identifier identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setTimestamp(OffsetDateTime timestamp) {
            super.setTimestamp(timestamp);
            return this;
        }

        @Override
        public R6 setTotal(Integer total) {
            super.setTotal(total);
            return this;
        }

        @Override
        public R6 setLink(List<Link> link) {
            super.setLink(link);
            return this;
        }

        @Override
        public R6 setEntry(List<Entry> entry) {
            super.setEntry(entry);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R6 addLink(Link l) {
            super.addLink(l);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R6 addEntry(Entry e) {
            super.addEntry(e);
            return this;
        }
    }
}
