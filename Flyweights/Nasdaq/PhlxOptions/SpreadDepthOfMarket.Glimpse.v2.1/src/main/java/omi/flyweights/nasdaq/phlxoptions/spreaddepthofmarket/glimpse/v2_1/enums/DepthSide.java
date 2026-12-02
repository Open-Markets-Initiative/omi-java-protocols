package omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.glimpse.v2_1.enums;

/**
 * Indicates the side of the order. When Side = O or P price can be ignored.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DepthSide {

    /**
     * Buy
     */
    BUY('B'),

    /**
     * Sell
     */
    SELL('S'),

    /**
     * Buy Market
     */
    BUY_MARKET('O'),

    /**
     * Sell Market
     */
    SELL_MARKET('P');

    private static final DepthSide[] BY_WIRE = new DepthSide[256];

    static {
        for (DepthSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DepthSide(char wire) {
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
    public static DepthSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
