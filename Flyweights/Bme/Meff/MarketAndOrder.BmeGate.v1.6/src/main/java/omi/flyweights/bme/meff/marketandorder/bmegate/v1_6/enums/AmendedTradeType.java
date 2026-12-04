package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums;

/**
 * Trade type of the amended/cancelled trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AmendedTradeType {

    /**
     * Cross Trade During Trading Hours
     */
    CROSS_TRADE_DURING_TRADING_HOURS('H'),

    /**
     * Delta
     */
    DELTA('L'),

    /**
     * Market
     */
    MARKET('M'),

    /**
     * Strategy Trades Time Spread Futures And Strategies
     */
    STRATEGY_TRADES_TIME_SPREAD_FUTURES_AND_STRATEGIES('R'),

    /**
     * Components Of Trade R
     */
    COMPONENTS_OF_TRADE_R('S'),

    /**
     * Trade Amendment
     */
    TRADE_AMENDMENT('W'),

    /**
     * Countertrade
     */
    COUNTERTRADE('X'),

    /**
     * Rfq
     */
    RFQ('3'),

    /**
     * Rfq X Rolling
     */
    RFQ_X_ROLLING('4'),

    /**
     * Rfq X Rolling During Auction
     */
    RFQ_X_ROLLING_DURING_AUCTION('6'),

    /**
     * Rfq X Rolling Amendment
     */
    RFQ_X_ROLLING_AMENDMENT('8'),

    /**
     * Rfq X Rolling During Auction Amendment
     */
    RFQ_X_ROLLING_DURING_AUCTION_AMENDMENT('9');

    private static final AmendedTradeType[] BY_WIRE = new AmendedTradeType[256];

    static {
        for (AmendedTradeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AmendedTradeType(char wire) {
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
    public static AmendedTradeType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
