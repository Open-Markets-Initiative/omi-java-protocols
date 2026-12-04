package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Qualifier of MiFID participant
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Qualifier {

    /**
     * Na
     */
    NA((short) 1, "Na"),

    /**
     * Algorithm
     */
    ALGORITHM((short) 2, "Algorithm"),

    /**
     * Firm Or Legal Entity
     */
    FIRM_OR_LEGAL_ENTITY((short) 3, "Firm Or Legal Entity"),

    /**
     * Natural Person
     */
    NATURAL_PERSON((short) 4, "Natural Person");

    private final short wire;

    private final String description;

    Qualifier(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<Qualifier> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(NA);
            case 2 -> Optional.of(ALGORITHM);
            case 3 -> Optional.of(FIRM_OR_LEGAL_ENTITY);
            case 4 -> Optional.of(NATURAL_PERSON);
            default -> Optional.empty();
        };
    }
}
