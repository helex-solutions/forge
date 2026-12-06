package org.helex.forge.resource;

import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Linkage")
public abstract class Linkage extends DomainResource {
    private Boolean active;

    private Reference author;

    private List<Item> item;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Item extends BackboneElement {
        private String type;

        private Reference resource;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Linkage", fhirVersion = "4.0.1")
    @ElementOrder({"active", "author", "item"})
    public static class R4 extends Linkage {
        @Override
        public R4 setActive(Boolean active) {
            super.setActive(active);
            return this;
        }

        @Override
        public R4 setAuthor(Reference author) {
            super.setAuthor(author);
            return this;
        }

        @Override
        public R4 setItem(List<Item> item) {
            super.setItem(item);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Linkage", fhirVersion = "5.0.0")
    @ElementOrder({"active", "author", "item"})
    public static class R5 extends Linkage {
        @Override
        public R5 setActive(Boolean active) {
            super.setActive(active);
            return this;
        }

        @Override
        public R5 setAuthor(Reference author) {
            super.setAuthor(author);
            return this;
        }

        @Override
        public R5 setItem(List<Item> item) {
            super.setItem(item);
            return this;
        }
    }
}
