package omi.blueoceanats.blueequities.memo.sbe.v1_13.enums;

import java.util.Optional;

/**
 * Side of order; null when side is not used as a cancel filter
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SideOptional {

    /**
     * Buy
     */
    BUY('1', "Buy"),

    /**
     * Sell
     */
    SELL('2', "Sell"),

    /**
     * SellShort
     */
    SELL_SHORT('5', "SellShort"),

    /**
     * SellShortExempt
     */
    SELL_SHORT_EXEMPT('6', "SellShortExempt"),

    /**
     * Side
     */
    NO_VALUE('0', "Side");

    private final char wire;

    private final String description;

    SideOptional(char wire, String description) {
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
    public static Optional<SideOptional> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(BUY);
            case '2' -> Optional.of(SELL);
            case '5' -> Optional.of(SELL_SHORT);
            case '6' -> Optional.of(SELL_SHORT_EXEMPT);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
