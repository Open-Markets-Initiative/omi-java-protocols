package omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v1_2_2013.enums;

/**
 * Denotes the NLS type of system event for which the message is being generated.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Denotes that the NLS system has started its daily transmission schedule.
     */
    START_OF_TRANSMISSIONS('O'),

    /**
     * This message indicates that NASDAQ is open and ready to start accepting orders.
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * Denotes the start of the regular US market session.
     */
    START_OF_MARKET_HOURS('Q'),

    /**
     * Denotes the end of the regular US session.
     */
    END_OF_MARKET_HOURS('M'),

    /**
     * Indicates that NASDAQ is now closed and will not accept any new orders today.
     */
    END_OF_SYSTEM_HOURS('E'),

    /**
     * Denotes that the NLS system has ended its daily transmission schedule.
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
