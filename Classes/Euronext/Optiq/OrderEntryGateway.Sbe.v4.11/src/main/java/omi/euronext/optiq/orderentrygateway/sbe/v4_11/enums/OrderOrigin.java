package omi.euronext.optiq.orderentrygateway.sbe.v4_11.enums;

import java.util.Optional;

/**
 * orderOrigin
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderOrigin {

    /**
     * COB
     */
    COB((short) 1, "COB"),

    /**
     * LP_Answer
     */
    LP_ANSWER((short) 2, "LP_Answer"),

    /**
     * orderOrigin
     */
    NO_VALUE((short) 255, "orderOrigin");

    private final short wire;

    private final String description;

    OrderOrigin(short wire, String description) {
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
    public static Optional<OrderOrigin> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(COB);
            case 2 -> Optional.of(LP_ANSWER);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
