package omi.euronext.optiq.orderentrygateway.sbe.v5_36.enums;

import java.util.Optional;

/**
 * requestType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RequestType {

    /**
     * Set
     */
    SET((short) 1, "Set"),

    /**
     * Get
     */
    GET((short) 2, "Get"),

    /**
     * Adjust
     */
    ADJUST((short) 3, "Adjust");

    private final short wire;

    private final String description;

    RequestType(short wire, String description) {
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
    public static Optional<RequestType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(SET);
            case 2 -> Optional.of(GET);
            case 3 -> Optional.of(ADJUST);
            default -> Optional.empty();
        };
    }
}
