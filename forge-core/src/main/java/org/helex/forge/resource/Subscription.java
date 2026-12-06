package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactPoint;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Subscription")
public abstract class Subscription extends DomainResource {
    private String status;

    private List<ContactPoint> contact;

    private OffsetDateTime end;

    private String reason;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Subscription", fhirVersion = "4.0.1")
    @ElementOrder({"status", "contact", "end", "reason", "criteria", "error", "channel"})
    public static class R4 extends Subscription {
        private String criteria;

        private String error;

        private Channel channel;

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setContact(List<ContactPoint> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R4 setEnd(OffsetDateTime end) {
            super.setEnd(end);
            return this;
        }

        @Override
        public R4 setReason(String reason) {
            super.setReason(reason);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Channel extends BackboneElement {
            private String type;

            private String endpoint;

            private String payload;

            private List<String> header;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Subscription", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "name",
        "status",
        "topic",
        "contact",
        "end",
        "managingEntity",
        "reason",
        "filterBy",
        "channelType",
        "endpoint",
        "parameter",
        "heartbeatPeriod",
        "timeout",
        "contentType",
        "content",
        "maxCount"
    })
    public static class R5 extends Subscription {
        private List<Identifier> identifier;

        private String name;

        private String topic;

        private Reference managingEntity;

        private List<FilterBy> filterBy;

        private Coding channelType;

        private String endpoint;

        private List<Parameter> parameter;

        private Integer heartbeatPeriod;

        private Integer timeout;

        private String contentType;

        private String content;

        private Integer maxCount;

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setContact(List<ContactPoint> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R5 setEnd(OffsetDateTime end) {
            super.setEnd(end);
            return this;
        }

        @Override
        public R5 setReason(String reason) {
            super.setReason(reason);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class FilterBy extends BackboneElement {
            private String resourceType;

            private String filterParameter;

            private String comparator;

            private String modifier;

            private String value;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Parameter extends BackboneElement {
            private String name;

            private String value;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Subscription", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "name",
        "status",
        "topic",
        "contact",
        "end",
        "managingEntity",
        "reason",
        "filterBy",
        "channelType",
        "endpoint",
        "parameter",
        "heartbeatPeriod",
        "timeout",
        "contentType",
        "content",
        "maxCount"
    })
    public static class R6 extends Subscription {
        private List<Identifier> identifier;

        private String name;

        private String topic;

        private Reference managingEntity;

        private List<FilterBy> filterBy;

        private Coding channelType;

        private String endpoint;

        private List<Parameter> parameter;

        private Integer heartbeatPeriod;

        private Integer timeout;

        private String contentType;

        private String content;

        private Integer maxCount;

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setContact(List<ContactPoint> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R6 setEnd(OffsetDateTime end) {
            super.setEnd(end);
            return this;
        }

        @Override
        public R6 setReason(String reason) {
            super.setReason(reason);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class FilterBy extends BackboneElement {
            private String resource;

            private String filterParameter;

            private String comparator;

            private String modifier;

            private String value;

            private List<CodeableConcept> event;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Parameter extends BackboneElement {
            private String name;

            private String value;
        }
    }
}
