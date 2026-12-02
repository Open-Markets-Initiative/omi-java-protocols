package omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.enums;

/**
 * Trading Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Active
     */
    ACTIVE(' '),

    /**
     * Halt
     */
    HALT('H'),

    /**
     * Regular Trading Start Of Trade Reporting
     */
    REGULAR_TRADING_START_OF_TRADE_REPORTING('T'),

    /**
     * Opening First Auction Call
     */
    OPENING_FIRST_AUCTION_CALL('a'),

    /**
     * Post Close
     */
    POST_CLOSE('b'),

    /**
     * Market Close System Shutdown
     */
    MARKET_CLOSE_SYSTEM_SHUTDOWN('c'),

    /**
     * Closing Auction Call
     */
    CLOSING_AUCTION_CALL('d'),

    /**
     * Aesp Auction Call
     */
    AESP_AUCTION_CALL('e'),

    /**
     * Resume Auction Call
     */
    RESUME_AUCTION_CALL('f'),

    /**
     * Pause
     */
    PAUSE('l'),

    /**
     * Pre Mandatory
     */
    PRE_MANDATORY('m'),

    /**
     * Mandatory
     */
    MANDATORY('n'),

    /**
     * Post Mandatory
     */
    POST_MANDATORY('o'),

    /**
     * Edsp Auction Call
     */
    EDSP_AUCTION_CALL('q'),

    /**
     * Periodic Auction Call
     */
    PERIODIC_AUCTION_CALL('r'),

    /**
     * End Trade Reporting
     */
    END_TRADE_REPORTING('t'),

    /**
     * No Active Session
     */
    NO_ACTIVE_SESSION('w'),

    /**
     * End Of Post Close
     */
    END_OF_POST_CLOSE('x'),

    /**
     * Closing Price Crossing
     */
    CLOSING_PRICE_CROSSING('u'),

    /**
     * Scheduled Level 1 Only Auction
     */
    SCHEDULED_LEVEL_1_ONLY_AUCTION('G');

    private static final TradingStatus[] BY_WIRE = new TradingStatus[256];

    static {
        for (TradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingStatus(char wire) {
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
    public static TradingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
