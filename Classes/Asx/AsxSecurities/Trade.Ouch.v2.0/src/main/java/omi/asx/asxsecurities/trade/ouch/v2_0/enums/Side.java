package omi.asx.asxsecurities.trade.ouch.v2_0.enums;

import java.util.Optional;

/**
 * The type of order being entered.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Side {

    /**
     * Buy order
     */
    BUY_ORDER('B', "Buy order"),

    /**
     * Sell order
     */
    SELL_ORDER('S', "Sell order"),

    /**
     * Short Sell order
     */
    SHORT_SELL_ORDER('T', "Short Sell order"),

    /**
     * Buy order in a Combination where the sell leg(s) are short sell(s).
     */
    BUY_ORDER_IN_A_COMBINATION('C', "Buy order in a Combination where the sell leg(s) are short sell(s).");

    private final char wire;

    private final String description;

    Side(char wire, String description) {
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
    public static Optional<Side> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BUY_ORDER);
            case 'S' -> Optional.of(SELL_ORDER);
            case 'T' -> Optional.of(SHORT_SELL_ORDER);
            case 'C' -> Optional.of(BUY_ORDER_IN_A_COMBINATION);
            default -> Optional.empty();
        };
    }
}
