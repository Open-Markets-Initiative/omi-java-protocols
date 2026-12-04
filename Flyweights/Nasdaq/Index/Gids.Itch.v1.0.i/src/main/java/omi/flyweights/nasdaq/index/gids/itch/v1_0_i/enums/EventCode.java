package omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums;

/**
 * Denotes the GIDS system event code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Outside of time stamp messages, the first message sent in any trading day.
     */
    START_OF_MESSAGES('O'),

    /**
     * The beginning of the operational cycle for processing.
     */
    START_OF_DAY('S'),

    /**
     * The end of active message dissemination for the operational cycle.
     */
    END_OF_DAY('E'),

    /**
     * Always the last message sent in any trading day
     */
    END_OF_MESSAGES('C'),

    /**
     * Start of the stated GIDS Index Schedule identified in the next field.
     */
    SESSION_OPEN('Q'),

    /**
     * End of the stated GIDS Index Schedule identified in the next field.
     */
    SESSION_CLOSE('M');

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
