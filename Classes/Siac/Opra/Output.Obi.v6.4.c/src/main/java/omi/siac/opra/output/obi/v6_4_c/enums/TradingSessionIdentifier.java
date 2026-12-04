package omi.siac.opra.output.obi.v6_4_c.enums;

import java.util.Optional;

/**
 * Field is used to indicate the applicable trading session for a trade.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSessionIdentifier {

    /**
     * Regular Trading Session
     */
    REGULAR_TRADING_SESSION((short) 0, "Regular Trading Session"),

    /**
     * Extended Trading Session
     */
    EXTENDED_TRADING_SESSION((short) 1, "Extended Trading Session");

    private final short wire;

    private final String description;

    TradingSessionIdentifier(short wire, String description) {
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
    public static Optional<TradingSessionIdentifier> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(REGULAR_TRADING_SESSION);
            case 1 -> Optional.of(EXTENDED_TRADING_SESSION);
            default -> Optional.empty();
        };
    }
}
