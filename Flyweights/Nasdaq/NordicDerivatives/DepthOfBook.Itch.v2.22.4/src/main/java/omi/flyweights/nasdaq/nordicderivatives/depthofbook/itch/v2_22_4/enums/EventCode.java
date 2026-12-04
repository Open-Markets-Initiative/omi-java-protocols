package omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.enums;

/**
 * The system supports the following event codes on a daily basis: O = Start of Messages. Outside of time stamp messages, the start of day message is the first message sent in any trading day. C = End of Messages. This is always the last message sent in any trading day
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Start of Messages. Outside of time stamp messages, the start of day message is the first message sent in any trading day
     */
    START_OF_MESSAGES('O'),

    /**
     * End of Messages. This is always the last message sent in any trading day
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
