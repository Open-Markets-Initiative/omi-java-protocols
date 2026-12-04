package omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_70.enums;

/**
 * MMT Level level 2
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingMode {

    /**
     * Undefined Auction
     */
    UNDEFINED_AUCTION('1'),

    /**
     * Continuous Trading
     */
    CONTINUOUS_TRADING('2'),

    /**
     * At Market Close Trading
     */
    AT_MARKET_CLOSE_TRADING('3'),

    /**
     * Out Of Main Session
     */
    OUT_OF_MAIN_SESSION('4'),

    /**
     * Trade Reporting On Exchange
     */
    TRADE_REPORTING_ON_EXCHANGE('5'),

    /**
     * Trade Reporting Off Exchange
     */
    TRADE_REPORTING_OFF_EXCHANGE('6'),

    /**
     * Trade Reporting Systematic Internaliser
     */
    TRADE_REPORTING_SYSTEMATIC_INTERNALISER('7'),

    /**
     * Scheduled Opening Auction
     */
    SCHEDULED_OPENING_AUCTION('O'),

    /**
     * Scheduled Closing Auction
     */
    SCHEDULED_CLOSING_AUCTION('K'),

    /**
     * Scheduled Intraday Auction
     */
    SCHEDULED_INTRADAY_AUCTION('I'),

    /**
     * Unscheduled Auction
     */
    UNSCHEDULED_AUCTION('U'),

    /**
     * On Demand Auction
     */
    ON_DEMAND_AUCTION('P');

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
