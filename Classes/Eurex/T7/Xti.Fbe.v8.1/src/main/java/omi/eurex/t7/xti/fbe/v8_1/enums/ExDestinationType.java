package omi.eurex.t7.xti.fbe.v8_1.enums;

import java.util.Optional;

/**
 * Defines the ExDestinationType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExDestinationType {

    /**
     * Can be traded on a trading venue or SI
     */
    TRADE_ON_EXCHANGE_OR_SI((short) 3, "Can be traded on a trading venue or SI"),

    /**
     * No Value
     */
    NO_VALUE((short) 255, "No Value");

    private final short wire;

    private final String description;

    ExDestinationType(short wire, String description) {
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
    public static Optional<ExDestinationType> fromWire(short wire) {
        return switch (wire) {
            case 3 -> Optional.of(TRADE_ON_EXCHANGE_OR_SI);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
