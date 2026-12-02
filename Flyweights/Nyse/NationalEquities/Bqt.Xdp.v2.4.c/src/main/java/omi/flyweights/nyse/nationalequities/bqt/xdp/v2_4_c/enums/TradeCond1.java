package omi.flyweights.nyse.nationalequities.bqt.xdp.v2_4_c.enums;

/**
 * Settlement related conditions.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCond1 {

    /**
     * Regular Sale
     */
    REGULAR_SALE('@'),

    /**
     * Regular Sale Trf Only
     */
    REGULAR_SALE_TRF_ONLY(' '),

    /**
     * Cash Trf Or Texas Only
     */
    CASH_TRF_OR_TEXAS_ONLY('C'),

    /**
     * Seller Trf Only
     */
    SELLER_TRF_ONLY('R');

    private static final TradeCond1[] BY_WIRE = new TradeCond1[256];

    static {
        for (TradeCond1 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeCond1(char wire) {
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
    public static TradeCond1 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
