package omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.enums;

/**
 * The side of the trade for this order.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeBuySell {

    /**
     * Buy
     */
    BUY('B'),

    /**
     * Sell
     */
    SELL('S');

    private static final TradeBuySell[] BY_WIRE = new TradeBuySell[256];

    static {
        for (TradeBuySell value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeBuySell(char wire) {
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
    public static TradeBuySell get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
