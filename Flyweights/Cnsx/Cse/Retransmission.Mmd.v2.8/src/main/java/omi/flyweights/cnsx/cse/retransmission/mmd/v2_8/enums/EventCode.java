package omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.enums;

/**
 * Event Code (see System Event Codes).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Start Of Messages The First Message Is Sent
     */
    START_OF_MESSAGES_THE_FIRST_MESSAGE_IS_SENT('O'),

    /**
     * Start Of System Hours
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * Pre Open Auction Period Begins The Exchange Is Open And Ready To Start Accepting Orders
     */
    PRE_OPEN_AUCTION_PERIOD_BEGINS_THE_EXCHANGE_IS_OPEN_AND_READY_TO_START_ACCEPTING_ORDERS('V'),

    /**
     * Start Of Market Hours The Pre Open Auction Is Concluded And Continuous Trading Begins
     */
    START_OF_MARKET_HOURS_THE_PRE_OPEN_AUCTION_IS_CONCLUDED_AND_CONTINUOUS_TRADING_BEGINS('Q'),

    /**
     * End Of Market Hours Indicates The End Of Continuous Trading
     */
    END_OF_MARKET_HOURS_INDICATES_THE_END_OF_CONTINUOUS_TRADING('M'),

    /**
     * End Of System Hours Indicates The Exchange Is Closed
     */
    END_OF_SYSTEM_HOURS_INDICATES_THE_EXCHANGE_IS_CLOSED('E'),

    /**
     * End Of Messages The Last Message Sent
     */
    END_OF_MESSAGES_THE_LAST_MESSAGE_SENT('C'),

    /**
     * Ccp Extended Session Is Open
     */
    CCP_EXTENDED_SESSION_IS_OPEN('X'),

    /**
     * Ccp Extended Session Is Closed
     */
    CCP_EXTENDED_SESSION_IS_CLOSED('N'),

    /**
     * Failover Event
     */
    FAILOVER_EVENT('Z'),

    /**
     * Moc Imbalance
     */
    MOC_IMBALANCE('I'),

    /**
     * Moc Freeze
     */
    MOC_FREEZE('F'),

    /**
     * Moc Closing Price Determination
     */
    MOC_CLOSING_PRICE_DETERMINATION('A'),

    /**
     * Eop Starts
     */
    EOP_STARTS('P'),

    /**
     * Eop Closing Price Determination
     */
    EOP_CLOSING_PRICE_DETERMINATION('B');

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
