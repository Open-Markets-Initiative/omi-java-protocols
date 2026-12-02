package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.enums;

/**
 * See System Event Codes.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * This is always the first message sent in any session. It indicates that the NASDAQ system is open and ready to start accepting orders.
     */
    START_OF_SESSION('S'),

    /**
     * This is always the last message sent in any session. It indicates that the NASDAQ system is now closed and will not generate any new messages in this session. All orders that remain open in this session are now dead and should be purged from the book.
     */
    END_OF_SESSION('E');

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
