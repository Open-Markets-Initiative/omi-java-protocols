package omi.flyweights.lseg.lse24.mifid2posttraderecovery.gtp.v1_0.enums;

/**
 * Indicates whether the trade was a reference price trade.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReferencePriceIndicator {

    /**
     * Market Closing Price Trade Clse
     */
    MARKET_CLOSING_PRICE_TRADE_CLSE('1'),

    /**
     * Not A Reference Price Trade
     */
    NOT_A_REFERENCE_PRICE_TRADE('-'),

    /**
     * Reference Price Trade Rfpt
     */
    REFERENCE_PRICE_TRADE_RFPT('S');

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
