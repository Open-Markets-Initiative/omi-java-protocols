package omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.enums;

import java.util.Optional;

/**
 * Cancel on disconnect behavior for the session
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CancelOnDisconnect {

    /**
     * Enable cancel on disconnect for day orders only, with standard exclusions
     */
    CANCEL_DAY_ORDERS((short) 1, "Enable cancel on disconnect for day orders only, with standard exclusions"),

    /**
     * Enable cancel on disconnect for all orders in the session
     */
    CANCEL_ALL_ORDERS((short) 2, "Enable cancel on disconnect for all orders in the session");

    private final short wire;

    private final String description;

    CancelOnDisconnect(short wire, String description) {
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
    public static Optional<CancelOnDisconnect> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(CANCEL_DAY_ORDERS);
            case 2 -> Optional.of(CANCEL_ALL_ORDERS);
            default -> Optional.empty();
        };
    }
}
