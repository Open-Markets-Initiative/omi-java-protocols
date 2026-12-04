package omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.enums;

/**
 * System Event Codes
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * This is the first message sent
     */
    START_OF_MESSAGES('O'),

    /**
     * Start Of System Hours
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * Indicates the Exchange is in continuous trading
     */
    START_OF_MARKET_HOURS('Q'),

    /**
     * End of Trading session
     */
    END_OF_MARKET_HOURS('M'),

    /**
     * Scheduled Auction Starts
     */
    SCHEDULED_AUCTION_STARTS('V'),

    /**
     * Scheduled Auction Ends
     */
    SCHEDULED_AUCTION_ENDS('U'),

    /**
     * Trade At Last Session Starts
     */
    TRADE_AT_LAST_SESSION_STARTS('T'),

    /**
     * It indicates that the Exchange is closed
     */
    END_OF_SYSTEM_HOURS('E'),

    /**
     * Last message sent
     */
    END_OF_MESSAGES('C'),

    /**
     * Start Of Buy In Session
     */
    START_OF_BUY_IN_SESSION('B'),

    /**
     * Indicates that Market is open for orders to match Buy-in orders
     */
    BUY_IN_CUTOFF('c'),

    /**
     * End Of Buy In Session
     */
    END_OF_BUY_IN_SESSION('b'),

    /**
     * Start Of Negdeal Only Session
     */
    START_OF_NEGDEAL_ONLY_SESSION('N'),

    /**
     * Start Of Nd No Tplus 0 Session
     */
    START_OF_ND_NO_TPLUS_0_SESSION('n'),

    /**
     * Sent for an OrderBook that is synchronising back with its group
     */
    REJOIN('I');

    private static final EventCode[] BY_WIRE = new EventCode[256];

    static {
        for (EventCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EventCode(char wire) {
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
    public static EventCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
