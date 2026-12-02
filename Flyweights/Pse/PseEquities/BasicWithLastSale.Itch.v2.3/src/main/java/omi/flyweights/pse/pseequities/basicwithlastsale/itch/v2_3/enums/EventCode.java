package omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.enums;

/**
 * Event Code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Start of Messages. This is the first message sent.
     */
    START_OF_MESSAGES('O'),

    /**
     * Start of System Hours. The Pre-Open Session commences.
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * Pre-Open No Cancellation period.
     */
    PRE_OPEN_NO_CANCELLATION_PERIOD('R'),

    /**
     * Start of Market Hours. The Pre-Open uncross occurs, and continuous trading begins.
     */
    START_OF_MARKET_HOURS('Q'),

    /**
     * The scheduled Break in trading begins.
     */
    SCHEDULED_BREAK_BEGINS('A'),

    /**
     * The scheduled Break in trading ends.
     */
    SCHEDULED_BREAK_ENDS('B'),

    /**
     * Pre-Close commences.
     */
    PRE_CLOSE_COMMENCES('L'),

    /**
     * Pre-Close No Cancellation period.
     */
    PRE_CLOSE_NO_CANCELLATION_PERIOD('J'),

    /**
     * Trading At Last. The Closing Auction uncross occurs, and traders can then enter limit orders for execution at the determined closing price.
     */
    TRADING_AT_LAST('P'),

    /**
     * End Of Market Hours.
     */
    END_OF_MARKET_HOURS('M'),

    /**
     * End Of Trading. It indicates that the Exchange is closed.
     */
    END_OF_TRADING('E'),

    /**
     * End of System Messages. Last message sent.
     */
    END_OF_SYSTEM_MESSAGES('C');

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
