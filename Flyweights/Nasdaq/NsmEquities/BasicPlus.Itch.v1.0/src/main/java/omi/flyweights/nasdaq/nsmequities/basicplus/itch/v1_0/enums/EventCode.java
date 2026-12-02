package omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.enums;

/**
 * Denotes the type of system event for which the message is being generated.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Denotes that the Consolidated systems have started the daily transmission schedule
     */
    START_OF_CONSOLIDATED_MARKET_TRANSMISSIONS('O'),

    /**
     * The Consolidated Trading Session is open and ready to start accepting orders
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * Denotes the start of the regular US market session
     */
    START_OF_REGULAR_MARKET_HOURS('Q'),

    /**
     * Denotes the end of the regular US session
     */
    END_OF_REGULAR_MARKET_HOURS('M'),

    /**
     * The Consolidated Sessions is now closed and will not accept any new orders for the trading day
     */
    END_OF_SYSTEM_HOURS('E'),

    /**
     * Denotes that the consolidated system has ended its daily transmission schedule
     */
    END_OF_TRANSMISSIONS('C');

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
