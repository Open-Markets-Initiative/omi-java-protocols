package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.enums;

/**
 * The type of order being added. Note: AON order is not posted on the option’s book. Hence it should not be used to calculate the best bid/ask.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketSide {

    /**
     * Buy
     */
    BUY('B'),

    /**
     * Sell
     */
    SELL('S'),

    /**
     * Buy Aon
     */
    BUY_AON('X'),

    /**
     * Sell Aon
     */
    SELL_AON('Y'),

    /**
     * Buy Implied
     */
    BUY_IMPLIED('M'),

    /**
     * Sell Implied
     */
    SELL_IMPLIED('N');

    private static final MarketSide[] BY_WIRE = new MarketSide[256];

    static {
        for (MarketSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketSide(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MarketSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
