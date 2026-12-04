package omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.enums;

/**
 * Current trading state for Orderbook
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingState {

    /**
     * Trading
     */
    TRADING('T'),

    /**
     * Suspended
     */
    SUSPENDED('V'),

    /**
     * SwissAtMid order book suspended
     */
    SWISS_AT_MID_ORDER_BOOK_SUSPENDED('M'),

    /**
     * Swiss EBBO order book suspended
     */
    SWISS_EBBO_ORDER_BOOK_SUSPENDED('E'),

    /**
     * Swiss EBBO and SwissAtMid order books suspended
     */
    SWISS_EBBO_AND_SWISS_AT_MID_ORDER_BOOKS_SUSPENDED('O'),

    /**
     * Underlying condition
     */
    UNDERLYING_CONDITION('U'),

    /**
     * Quote on Demand (QOD) order book suspended
     */
    QUOTE_ON_DEMAND_ORDER_BOOK_SUSPENDED('Q'),

    /**
     * CLOB suspended and QOD order book in trading
     */
    CLOB_SUSPENDED_AND_QOD_ORDER_BOOK_IN_TRADING('C'),

    /**
     * "LP Bid only" active
     */
    LP_BID_ONLY_ACTIVE('L'),

    /**
     * "LP Bid only" active and QOD order book suspended
     */
    LP_BID_ONLY_ACTIVE_AND_QOD_ORDER_BOOK_SUSPENDED('P');

    private static final TradingState[] BY_WIRE = new TradingState[256];

    static {
        for (TradingState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingState(char wire) {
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
    public static TradingState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
