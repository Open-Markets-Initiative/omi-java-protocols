package omi.nasdaq.nordicderivatives.depthofbook.itch.v1_06.enums;

import java.util.Optional;

/**
 * The type of order. Values: B = buy order, S = sell order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Side {

    /**
     * Buy order
     */
    BUY('B', "Buy order"),

    /**
     * Sell order
     */
    SELL('S', "Sell order"),

    /**
     * Space: set in the Trade Message for anonymous markets
     */
    BLANK(' ', "Space: set in the Trade Message for anonymous markets");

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
            case ' ' -> Optional.of(BLANK);
            default -> Optional.empty();
        };
    }
}
