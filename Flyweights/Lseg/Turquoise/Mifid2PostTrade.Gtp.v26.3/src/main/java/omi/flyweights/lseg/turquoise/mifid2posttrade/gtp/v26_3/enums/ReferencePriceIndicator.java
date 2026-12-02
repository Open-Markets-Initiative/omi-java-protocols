package omi.flyweights.lseg.turquoise.mifid2posttrade.gtp.v26_3.enums;

/**
 * Reference Price Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReferencePriceIndicator {

    /**
     * Reference Price Trade
     */
    REFERENCE_PRICE_TRADE('S'),

    /**
     * Market Closing Price Trade
     */
    MARKET_CLOSING_PRICE_TRADE('1'),

    /**
     * Not A Reference Price Trade
     */
    NOT_A_REFERENCE_PRICE_TRADE('-'),

    /**
     * Reference Price Trade (RFPT) and Market Closing Price Trade (CLSE)
     */
    REFERENCE_PRICE_TRADE_AND_MARKET_CLOSING_PRICE_TRADE('6');

    private static final ReferencePriceIndicator[] BY_WIRE = new ReferencePriceIndicator[256];

    static {
        for (ReferencePriceIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReferencePriceIndicator(char wire) {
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
    public static ReferencePriceIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
