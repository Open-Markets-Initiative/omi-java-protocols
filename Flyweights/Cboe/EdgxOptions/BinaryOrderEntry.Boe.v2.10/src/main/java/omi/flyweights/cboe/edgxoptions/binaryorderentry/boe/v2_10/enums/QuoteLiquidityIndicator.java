package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_10.enums;

/**
 * Quote Liquidity Indicator Values
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteLiquidityIndicator {

    /**
     * Normal
     */
    NORMAL('N'),

    /**
     * Nbbo Setter
     */
    NBBO_SETTER('S'),

    /**
     * Nbbo Joiner
     */
    NBBO_JOINER('J'),

    /**
     * Market Turner
     */
    MARKET_TURNER('U'),

    /**
     * No Quote On Book
     */
    NO_QUOTE_ON_BOOK(' ');

    private static final QuoteLiquidityIndicator[] BY_WIRE = new QuoteLiquidityIndicator[256];

    static {
        for (QuoteLiquidityIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuoteLiquidityIndicator(char wire) {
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
    public static QuoteLiquidityIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
