package omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.enums;

/**
 * Trading session that applies to the instrument.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Halt
     */
    HALT('H'),

    /**
     * Regular Trading
     */
    REGULAR_TRADING('T'),

    /**
     * Opening Auction Call
     */
    OPENING_AUCTION_CALL('a'),

    /**
     * Post Close
     */
    POST_CLOSE('b'),

    /**
     * Market Close
     */
    MARKET_CLOSE('c'),

    /**
     * Closing Auction Call
     */
    CLOSING_AUCTION_CALL('d'),

    /**
     * Re Opening Auction Call
     */
    RE_OPENING_AUCTION_CALL('e'),

    /**
     * Pause
     */
    PAUSE('l'),

    /**
     * Order Entry
     */
    ORDER_ENTRY('n'),

    /**
     * Auction Initiation
     */
    AUCTION_INITIATION('p'),

    /**
     * Start Of Auction Call
     */
    START_OF_AUCTION_CALL('q'),

    /**
     * End Of Auction Call
     */
    END_OF_AUCTION_CALL('r'),

    /**
     * Start Of Aon Order Entry
     */
    START_OF_AON_ORDER_ENTRY('s'),

    /**
     * End Of Aon Order Entry
     */
    END_OF_AON_ORDER_ENTRY('t'),

    /**
     * Closing Price Cross
     */
    CLOSING_PRICE_CROSS('u'),

    /**
     * Reserved For Backward Compatibility
     */
    RESERVED_FOR_BACKWARD_COMPATIBILITY('v'),

    /**
     * No Active Session
     */
    NO_ACTIVE_SESSION('w'),

    /**
     * End Of Post Close
     */
    END_OF_POST_CLOSE('x'),

    /**
     * Pre Trading
     */
    PRE_TRADING('y'),

    /**
     * Closing Price Publication
     */
    CLOSING_PRICE_PUBLICATION('z'),

    /**
     * Intraday Auction Call
     */
    INTRADAY_AUCTION_CALL('o'),

    /**
     * Auction Execution
     */
    AUCTION_EXECUTION('0');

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
