package omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.enums;

/**
 * System Event Codes
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Start Of Messages This Is The First Message Sent
     */
    START_OF_MESSAGES_THIS_IS_THE_FIRST_MESSAGE_SENT('O'),

    /**
     * Start Of System Hours
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * Start Of Market Hours Trading Session It Indicates The Exchange Is In Continuous Trading
     */
    START_OF_MARKET_HOURS_TRADING_SESSION_IT_INDICATES_THE_EXCHANGE_IS_IN_CONTINUOUS_TRADING('Q'),

    /**
     * End Of Market Hours End Of Trading Session
     */
    END_OF_MARKET_HOURS_END_OF_TRADING_SESSION('M'),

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
     * End Of System Hours It Indicates That The Exchange Is Closed
     */
    END_OF_SYSTEM_HOURS_IT_INDICATES_THAT_THE_EXCHANGE_IS_CLOSED('E'),

    /**
     * End Of Messages Last Message Sent
     */
    END_OF_MESSAGES_LAST_MESSAGE_SENT('C'),

    /**
     * Start Of Buy In Session
     */
    START_OF_BUY_IN_SESSION('B'),

    /**
     * Buy In Cutoff Indicates That Market Is Open For Orders To Match Buy In Orders
     */
    BUY_IN_CUTOFF_INDICATES_THAT_MARKET_IS_OPEN_FOR_ORDERS_TO_MATCH_BUY_IN_ORDERS('c'),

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
     * Rejoin Sent For An Order Book That Is Synchronising Back With Its Group See Section 5.8 For More Information
     */
    REJOIN_SENT_FOR_AN_ORDER_BOOK_THAT_IS_SYNCHRONISING_BACK_WITH_ITS_GROUP_SEE_SECTION_58_FOR_MORE_INFORMATION('I');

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
