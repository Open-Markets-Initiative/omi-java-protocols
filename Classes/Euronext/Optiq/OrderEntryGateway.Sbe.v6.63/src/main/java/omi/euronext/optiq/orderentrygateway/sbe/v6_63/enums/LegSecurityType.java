package omi.euronext.optiq.orderentrygateway.sbe.v6_63.enums;

import java.util.Optional;

/**
 * legSecurityType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LegSecurityType {

    /**
     * Future
     */
    FUTURE((short) 0, "Future"),

    /**
     * Option
     */
    OPTION((short) 1, "Option"),

    /**
     * Cash
     */
    CASH((short) 2, "Cash");

    private final short wire;

    private final String description;

    LegSecurityType(short wire, String description) {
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
    public static Optional<LegSecurityType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(FUTURE);
            case 1 -> Optional.of(OPTION);
            case 2 -> Optional.of(CASH);
            default -> Optional.empty();
        };
    }
}
