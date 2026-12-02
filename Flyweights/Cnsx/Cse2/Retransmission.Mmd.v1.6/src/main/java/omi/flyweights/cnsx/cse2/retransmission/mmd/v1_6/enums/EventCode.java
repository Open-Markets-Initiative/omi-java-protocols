package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums;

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
     * Trading Halted Orders Can Be Cancelled But No New Orders Can Be Entered
     */
    TRADING_HALTED_ORDERS_CAN_BE_CANCELLED_BUT_NO_NEW_ORDERS_CAN_BE_ENTERED('H'),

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
     * Failover Event
     */
    FAILOVER_EVENT('Z');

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
