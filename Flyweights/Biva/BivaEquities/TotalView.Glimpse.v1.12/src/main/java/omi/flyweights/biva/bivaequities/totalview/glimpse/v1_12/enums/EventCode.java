package omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.enums;

/**
 * Event code
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Start Of Messages
     */
    START_OF_MESSAGES('O'),

    /**
     * Start Of System Hours
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * Start Of Market Hours
     */
    START_OF_MARKET_HOURS('Q'),

    /**
     * End Of Market Hours
     */
    END_OF_MARKET_HOURS('M'),

    /**
     * Scheduled Auction Starts
     */
    SCHEDULED_AUCTION_STARTS('V'),

    /**
     * Scheduled Auction Closes
     */
    SCHEDULED_AUCTION_CLOSES('U'),

    /**
     * Start Of Post Close Session
     */
    START_OF_POST_CLOSE_SESSION('P'),

    /**
     * End Of Post Close Session
     */
    END_OF_POST_CLOSE_SESSION('T'),

    /**
     * End Of System Hours
     */
    END_OF_SYSTEM_HOURS('E'),

    /**
     * End Of Messages
     */
    END_OF_MESSAGES('C');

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
