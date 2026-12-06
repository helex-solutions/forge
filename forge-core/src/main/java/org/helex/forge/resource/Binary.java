package org.helex.forge.resource;

import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Binary")
public abstract class Binary extends DomainResource {
    private String contentType;

    private Reference securityContext;

    private String data;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Binary", fhirVersion = "4.0.1")
    @ElementOrder({"contentType", "securityContext", "data"})
    public static class R4 extends Binary {
        @Override
        public R4 setContentType(String contentType) {
            super.setContentType(contentType);
            return this;
        }

        @Override
        public R4 setSecurityContext(Reference securityContext) {
            super.setSecurityContext(securityContext);
            return this;
        }

        @Override
        public R4 setData(String data) {
            super.setData(data);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Binary", fhirVersion = "5.0.0")
    @ElementOrder({"contentType", "securityContext", "data"})
    public static class R5 extends Binary {
        @Override
        public R5 setContentType(String contentType) {
            super.setContentType(contentType);
            return this;
        }

        @Override
        public R5 setSecurityContext(Reference securityContext) {
            super.setSecurityContext(securityContext);
            return this;
        }

        @Override
        public R5 setData(String data) {
            super.setData(data);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Binary", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({"contentType", "securityContext", "data"})
    public static class R6 extends Binary {
        @Override
        public R6 setContentType(String contentType) {
            super.setContentType(contentType);
            return this;
        }

        @Override
        public R6 setSecurityContext(Reference securityContext) {
            super.setSecurityContext(securityContext);
            return this;
        }

        @Override
        public R6 setData(String data) {
            super.setData(data);
            return this;
        }
    }
}
