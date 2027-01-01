package omi.moex.asts.orderentry.twime.v1_2.enums;

import java.util.Optional;

/**
 * TradeThruTime
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeThruTime {

    /**
     * Order to the closing auction
     */
    CLOSING_AUCTION('C', "Order to the closing auction"),

    /**
     * Order with activation time
     */
    ACTIVATION_TIME('T', "Order with activation time"),

    /**
     * TradeThruTime
     */
    NO_VALUE('0', "TradeThruTime");

    private final char wire;

    private final String description;

    TradeThruTime(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<TradeThruTime> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(CLOSING_AUCTION);
            case 'T' -> Optional.of(ACTIVATION_TIME);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
