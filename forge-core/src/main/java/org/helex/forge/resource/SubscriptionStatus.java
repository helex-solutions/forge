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
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubscriptionStatus")
public abstract class SubscriptionStatus extends DomainResource {
    private String status;

    private String type;

    private Long eventsSinceSubscriptionStart;

    private Reference subscription;

    private String topic;

    private List<CodeableConcept> error;

    public abstract List<? extends NotificationEvent> getNotificationEvent();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class NotificationEvent extends BackboneElement {
        private Long eventNumber;

        private OffsetDateTime timestamp;

        private Reference focus;

        private List<Reference> additionalContext;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubscriptionStatus", fhirVersion = "5.0.0")
    @ElementOrder({
        "status",
        "type",
        "eventsSinceSubscriptionStart",
        "notificationEvent",
        "subscription",
        "topic",
        "error"
    })
    public static class R5 extends SubscriptionStatus {
        private List<NotificationEvent> notificationEvent;

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setEventsSinceSubscriptionStart(Long eventsSinceSubscriptionStart) {
            super.setEventsSinceSubscriptionStart(eventsSinceSubscriptionStart);
            return this;
        }

        @Override
        public R5 setSubscription(Reference subscription) {
            super.setSubscription(subscription);
            return this;
        }

        @Override
        public R5 setTopic(String topic) {
            super.setTopic(topic);
            return this;
        }

        @Override
        public R5 setError(List<CodeableConcept> error) {
            super.setError(error);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"eventNumber", "timestamp", "focus", "additionalContext"})
        public static class NotificationEvent extends SubscriptionStatus.NotificationEvent {
            @Override
            public NotificationEvent setEventNumber(Long eventNumber) {
                super.setEventNumber(eventNumber);
                return this;
            }

            @Override
            public NotificationEvent setTimestamp(OffsetDateTime timestamp) {
                super.setTimestamp(timestamp);
                return this;
            }

            @Override
            public NotificationEvent setFocus(Reference focus) {
                super.setFocus(focus);
                return this;
            }

            @Override
            public NotificationEvent setAdditionalContext(List<Reference> additionalContext) {
                super.setAdditionalContext(additionalContext);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SubscriptionStatus", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "status",
        "type",
        "eventsSinceSubscriptionStart",
        "notificationEvent",
        "subscription",
        "topic",
        "error"
    })
    public static class R6 extends SubscriptionStatus {
        private List<NotificationEvent> notificationEvent;

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setEventsSinceSubscriptionStart(Long eventsSinceSubscriptionStart) {
            super.setEventsSinceSubscriptionStart(eventsSinceSubscriptionStart);
            return this;
        }

        @Override
        public R6 setSubscription(Reference subscription) {
            super.setSubscription(subscription);
            return this;
        }

        @Override
        public R6 setTopic(String topic) {
            super.setTopic(topic);
            return this;
        }

        @Override
        public R6 setError(List<CodeableConcept> error) {
            super.setError(error);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "eventNumber",
            "triggerEvent",
            "timestamp",
            "focus",
            "additionalContext",
            "relatedQuery",
            "authorizationHint"
        })
        public static class NotificationEvent extends SubscriptionStatus.NotificationEvent {
            private List<CodeableConcept> triggerEvent;

            private List<RelatedQuery> relatedQuery;

            private List<AuthorizationHint> authorizationHint;

            @Override
            public NotificationEvent setEventNumber(Long eventNumber) {
                super.setEventNumber(eventNumber);
                return this;
            }

            @Override
            public NotificationEvent setTimestamp(OffsetDateTime timestamp) {
                super.setTimestamp(timestamp);
                return this;
            }

            @Override
            public NotificationEvent setFocus(Reference focus) {
                super.setFocus(focus);
                return this;
            }

            @Override
            public NotificationEvent setAdditionalContext(List<Reference> additionalContext) {
                super.setAdditionalContext(additionalContext);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class RelatedQuery extends BackboneElement {
                private Coding queryType;

                private String query;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class AuthorizationHint extends BackboneElement {
                private Coding authorizationType;

                private String value;
            }
        }
    }
}
