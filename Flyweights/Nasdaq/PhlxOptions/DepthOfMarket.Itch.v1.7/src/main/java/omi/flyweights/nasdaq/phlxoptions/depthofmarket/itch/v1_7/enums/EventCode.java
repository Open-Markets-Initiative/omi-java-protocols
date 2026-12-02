package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.enums;

/**
 * System Event Code
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * After ~4:00am
     */
    START_OF_MESSAGES('O'),

    /**
     * 7:00am
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * 9:30:00am
     */
    START_OF_OPENING_PROCESS('Q'),

    /**
     * 4:00:00pm
     */
    END_OF_NORMAL_HOURS_PROCESSING('N'),

    /**
     * 4:15:00pm
     */
    END_OF_LATE_HOURS_PROCESSING('L'),

    /**
     * ~5:15pm
     */
    END_OF_SYSTEM_HOURS('E'),

    /**
     * ~5:20pm
     */
    END_OF_MESSAGES('C'),

    /**
     * 12:00 Noon
     */
    END_OF_WCO_EARLY_CLOSING('W');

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
