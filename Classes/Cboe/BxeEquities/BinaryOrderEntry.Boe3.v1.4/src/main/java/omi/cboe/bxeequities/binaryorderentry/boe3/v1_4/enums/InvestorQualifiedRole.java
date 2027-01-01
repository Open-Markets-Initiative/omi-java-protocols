package omi.cboe.bxeequities.binaryorderentry.boe3.v1_4.enums;

import java.util.Optional;

/**
 * Required whenever an InvestorID is specified
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InvestorQualifiedRole {

    /**
     * Algorithm
     */
    ALGORITHM((short) 22, "Algorithm"),

    /**
     * Natural Person
     */
    NATURAL_PERSON((short) 24, "Natural Person");

    private final short wire;

    private final String description;

    InvestorQualifiedRole(short wire, String description) {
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
    public static Optional<InvestorQualifiedRole> fromWire(short wire) {
        return switch (wire) {
            case 22 -> Optional.of(ALGORITHM);
            case 24 -> Optional.of(NATURAL_PERSON);
            default -> Optional.empty();
        };
    }
}
