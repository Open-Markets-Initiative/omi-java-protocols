package omi.nasdaq.gemxoptions.quoting.sqf.v9_0.enums;

import java.util.Optional;

/**
 * B=Buy side sweep, S=Sell side sweep
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Side {

    /**
     * Buy side (Bought on quote executions)
     */
    BUY('B', "Buy side (Bought on quote executions)"),

    /**
     * Sell side (Sold on quote executions)
     */
    SELL('S', "Sell side (Sold on quote executions)"),

    /**
     * Not Disclosed (Auction Notification)
     */
    NOT_DISCLOSED('*', "Not Disclosed (Auction Notification)"),

    /**
     * Buy book side (short)
     */
    BUY_SHORT('T', "Buy book side (short)"),

    /**
     * Buy book side (short exempt)
     */
    BUY_SHORT_EXEMPT('X', "Buy book side (short exempt)"),

    /**
     * Sell book side (short)
     */
    SELL_SHORT('Y', "Sell book side (short)"),

    /**
     * Sell book side (short exempt)
     */
    SELL_SHORT_EXEMPT('Z', "Sell book side (short exempt)");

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
            case 'B' -> Optional.of(BUY);
            case 'S' -> Optional.of(SELL);
            case '*' -> Optional.of(NOT_DISCLOSED);
            case 'T' -> Optional.of(BUY_SHORT);
            case 'X' -> Optional.of(BUY_SHORT_EXEMPT);
            case 'Y' -> Optional.of(SELL_SHORT);
            case 'Z' -> Optional.of(SELL_SHORT_EXEMPT);
            default -> Optional.empty();
        };
    }
}
