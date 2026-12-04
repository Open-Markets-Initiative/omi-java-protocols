package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * The reason for this RFE
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RequestForExecutionReason {

    /**
     * Passive Quote
     */
    PASSIVE_QUOTE((short) 1, "Passive Quote"),

    /**
     * Aggressive Quote
     */
    AGGRESSIVE_QUOTE((short) 2, "Aggressive Quote");

    private final short wire;

    private final String description;

    RequestForExecutionReason(short wire, String description) {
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
    public static Optional<RequestForExecutionReason> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(PASSIVE_QUOTE);
            case 2 -> Optional.of(AGGRESSIVE_QUOTE);
            default -> Optional.empty();
        };
    }
}
