package omi.flyweights.lseg.lse.level2incrementalrecovery.gtp.v27_3.enums;

/**
 * Current Trading status of the Instrument. Populated only when the message is sent at the end of individual order book snapshots during a trading session.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Halt
     */
    HALT('H'),

    /**
     * Halt Matching Partition Suspended
     */
    HALT_MATCHING_PARTITION_SUSPENDED('J'),

    /**
     * Halt System Suspended
     */
    HALT_SYSTEM_SUSPENDED('K'),

    /**
     * Regular Trading Start Trade Reporting
     */
    REGULAR_TRADING_START_TRADE_REPORTING('T'),

    /**
     * Halt Regulatory
     */
    HALT_REGULATORY('P'),

    /**
     * End Trade Reporting
     */
    END_TRADE_REPORTING('t'),

    /**
     * Opening Auction Call
     */
    OPENING_AUCTION_CALL('a'),

    /**
     * Post Close
     */
    POST_CLOSE('b'),

    /**
     * Closed
     */
    CLOSED('c'),

    /**
     * Closing Auction Call
     */
    CLOSING_AUCTION_CALL('d'),

    /**
     * Aesp Auction Call
     */
    AESP_AUCTION_CALL('e'),

    /**
     * Resume Auction
     */
    RESUME_AUCTION('f'),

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
     * Inactive
     */
    INACTIVE('1'),

    /**
     * Suspended
     */
    SUSPENDED('2'),

    /**
     * No Active Session
     */
    NO_ACTIVE_SESSION('w'),

    /**
     * End Of Post Close
     */
    END_OF_POST_CLOSE('x'),

    /**
     * Closing Price Crossing Session
     */
    CLOSING_PRICE_CROSSING_SESSION('u');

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
