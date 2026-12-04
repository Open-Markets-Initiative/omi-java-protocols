package omi.euronext.optiq.orderentrygateway.sbe.v6_63.enums;

import java.util.Optional;

/**
 * iOIQuantity
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IoiQuantity {

    /**
     * Small
     */
    SMALL((short) 1, "Small"),

    /**
     * Medium
     */
    MEDIUM((short) 2, "Medium"),

    /**
     * Large
     */
    LARGE((short) 3, "Large"),

    /**
     * Undisclosed_Quantity
     */
    UNDISCLOSED_QUANTITY((short) 4, "Undisclosed_Quantity");

    private final short wire;

    private final String description;

    IoiQuantity(short wire, String description) {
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
    public static Optional<IoiQuantity> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(SMALL);
            case 2 -> Optional.of(MEDIUM);
            case 3 -> Optional.of(LARGE);
            case 4 -> Optional.of(UNDISCLOSED_QUANTITY);
            default -> Optional.empty();
        };
    }
}
