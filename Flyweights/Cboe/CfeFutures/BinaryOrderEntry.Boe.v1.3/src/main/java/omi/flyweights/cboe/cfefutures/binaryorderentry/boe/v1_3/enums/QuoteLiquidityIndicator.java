package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3.enums;

/**
 * Quote Liquidity Indicator Values
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteLiquidityIndicator {

    /**
     * Carried Order Indicator
     */
    CARRIED_ORDER_INDICATOR('C'),

    /**
     * Market Turner
     */
    MARKET_TURNER('U');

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
