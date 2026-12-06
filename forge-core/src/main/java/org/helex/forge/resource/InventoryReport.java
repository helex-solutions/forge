package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/InventoryReport")
public abstract class InventoryReport extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private String countType;

    private CodeableConcept operationType;

    private CodeableConcept operationTypeReason;

    private OffsetDateTime reportedDateTime;

    private Reference reporter;

    private Period reportingPeriod;

    private List<InventoryListing> inventoryListing;

    private List<Annotation> note;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class InventoryListing extends BackboneElement {
        private Reference location;

        private CodeableConcept itemStatus;

        private OffsetDateTime countingDateTime;

        private List<Item> item;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Item extends BackboneElement {
            private CodeableConcept category;

            private Quantity quantity;

            private CodeableReference item;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/InventoryReport", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "countType",
        "operationType",
        "operationTypeReason",
        "reportedDateTime",
        "reporter",
        "reportingPeriod",
        "inventoryListing",
        "note"
    })
    public static class R5 extends InventoryReport {
        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setCountType(String countType) {
            super.setCountType(countType);
            return this;
        }

        @Override
        public R5 setOperationType(CodeableConcept operationType) {
            super.setOperationType(operationType);
            return this;
        }

        @Override
        public R5 setOperationTypeReason(CodeableConcept operationTypeReason) {
            super.setOperationTypeReason(operationTypeReason);
            return this;
        }

        @Override
        public R5 setReportedDateTime(OffsetDateTime reportedDateTime) {
            super.setReportedDateTime(reportedDateTime);
            return this;
        }

        @Override
        public R5 setReporter(Reference reporter) {
            super.setReporter(reporter);
            return this;
        }

        @Override
        public R5 setReportingPeriod(Period reportingPeriod) {
            super.setReportingPeriod(reportingPeriod);
            return this;
        }

        @Override
        public R5 setInventoryListing(List<InventoryListing> inventoryListing) {
            super.setInventoryListing(inventoryListing);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }
    }
}
