package omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.enums;

import java.util.Optional;

/**
 * Side Buy Or Sell Of The Market Order Imbalance Volume
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketOrderImbalanceSide {

    /**
     * Buy
     */
    BUY('B', "Buy"),

    /**
     * Sell
     */
    SELL('S', "Sell"),

    /**
     * No Imbalance Exists
     */
    NO_IMBALANCE_EXISTS(' ', "No Imbalance Exists");

    private final char wire;

    private final String description;

    MarketOrderImbalanceSide(char wire, String description) {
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
    public static Optional<MarketOrderImbalanceSide> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BUY);
            case 'S' -> Optional.of(SELL);
            case ' ' -> Optional.of(NO_IMBALANCE_EXISTS);
            default -> Optional.empty();
        };
    }
}
