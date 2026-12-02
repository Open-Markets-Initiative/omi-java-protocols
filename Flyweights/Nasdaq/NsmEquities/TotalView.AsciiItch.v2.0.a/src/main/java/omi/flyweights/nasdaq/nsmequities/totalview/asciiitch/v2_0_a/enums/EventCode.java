package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.enums;

/**
 * See System Event Codes.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * This is always the first message sent in any trading day. It indicates that NASDAQ is open and ready to start accepting orders.
     */
    START_OF_DAY('S'),

    /**
     * It indicates that NASDAQ is now closed and will not accept any new orders today. All orders that remain open in this session are now dead and can be purged from the book. It is still possible to receive Broken Trade Messages and Order Cancel Messages after the End of Day.
     */
    END_OF_DAY('E');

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
