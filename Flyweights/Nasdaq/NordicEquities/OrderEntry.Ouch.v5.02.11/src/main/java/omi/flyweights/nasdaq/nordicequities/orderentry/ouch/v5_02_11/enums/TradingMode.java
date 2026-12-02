package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums;

/**
 * Market model typology level 2
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingMode {

    /**
     * Opening Auction
     */
    OPENING_AUCTION('O'),

    /**
     * Closing Auction
     */
    CLOSING_AUCTION('K'),

    /**
     * Scheduled Intraday Auction
     */
    SCHEDULED_INTRADAY_AUCTION('I'),

    /**
     * Unscheduled Auction
     */
    UNSCHEDULED_AUCTION('U'),

    /**
     * Continuous Trading
     */
    CONTINUOUS_TRADING('2'),

    /**
     * At Market Close Trading
     */
    AT_MARKET_CLOSE_TRADING('3'),

    /**
     * On Demand Auction
     */
    ON_DEMAND_AUCTION('P'),

    /**
     * Trade Reporting On Exchange
     */
    TRADE_REPORTING_ON_EXCHANGE('5');

    private static final TradingMode[] BY_WIRE = new TradingMode[256];

    static {
        for (TradingMode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingMode(char wire) {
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
    public static TradingMode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
