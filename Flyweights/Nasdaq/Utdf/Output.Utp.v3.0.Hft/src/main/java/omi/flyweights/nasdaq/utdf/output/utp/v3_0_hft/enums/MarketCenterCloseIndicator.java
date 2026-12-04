package omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.enums;

/**
 * Market Center Close Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCenterCloseIndicator {

    /**
     * Market Center Closing Price Is Based On Transaction With M Sale Condition Modifier
     */
    MARKET_CENTER_CLOSING_PRICE_IS_BASED_ON_TRANSACTION_WITH_M_SALE_CONDITION_MODIFIER('M'),

    /**
     * Market Center Closing Price Is Not Based On A Transaction With An M Sale Condition Modifier
     */
    MARKET_CENTER_CLOSING_PRICE_IS_NOT_BASED_ON_A_TRANSACTION_WITH_AN_M_SALE_CONDITION_MODIFIER(' ');

    private static final MarketCenterCloseIndicator[] BY_WIRE = new MarketCenterCloseIndicator[256];

    static {
        for (MarketCenterCloseIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketCenterCloseIndicator(char wire) {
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
    public static MarketCenterCloseIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
