package omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.enums;

import java.util.Optional;

/**
 * The type of order. Values: B = buy order, S = sell order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Side {

    /**
     * Buy order; in the Quote Request Message, buy quote requested
     */
    BUY('B', "Buy order; in the Quote Request Message, buy quote requested"),

    /**
     * Sell order; in the Quote Request Message, sell quote requested
     */
    SELL('S', "Sell order; in the Quote Request Message, sell quote requested"),

    /**
     * Request for cross, stated for the Quote Request Message only
     */
    REQUEST_FOR_CROSS('C', "Request for cross, stated for the Quote Request Message only"),

    /**
     * Space: set in the Trade Message for anonymous markets; in the Quote Request Message, double-sided quote requested
     */
    BLANK(' ', "Space: set in the Trade Message for anonymous markets; in the Quote Request Message, double-sided quote requested");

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
            case 'C' -> Optional.of(REQUEST_FOR_CROSS);
            case ' ' -> Optional.of(BLANK);
            default -> Optional.empty();
        };
    }
}
