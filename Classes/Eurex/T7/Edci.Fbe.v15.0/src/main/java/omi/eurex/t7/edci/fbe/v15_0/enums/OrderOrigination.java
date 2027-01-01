package omi.eurex.t7.edci.fbe.v15_0.enums;

import java.util.Optional;

/**
 * Defines the OrderOrigination values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderOrigination {

    /**
     * Order received from a direct access customer
     */
    DIRECT_ACCESS_CUSTOMER((short) 5, "Order received from a direct access customer"),

    /**
     * Order received from a sponsored access customer
     */
    SPONSORED_ACCESS_CUSTOMER((short) 105, "Order received from a sponsored access customer"),

    /**
     * No Value
     */
    NO_VALUE((short) 255, "No Value");

    private final short wire;

    private final String description;

    OrderOrigination(short wire, String description) {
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
    public static Optional<OrderOrigination> fromWire(short wire) {
        return switch (wire) {
            case 5 -> Optional.of(DIRECT_ACCESS_CUSTOMER);
            case 105 -> Optional.of(SPONSORED_ACCESS_CUSTOMER);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
