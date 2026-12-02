package omi.flyweights.asx.asxderivatives.t24.itch.v1_13.enums;

/**
 * See System Event Code Explanation below
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * New Trade Date is opening
     */
    OPEN('O'),

    /**
     * Messages will start for this Trade Date
     */
    START('S'),

    /**
     * Trade Date has Ended
     */
    END('C'),

    /**
     * System is Paused, note applies to all trade dates
     */
    PAUSED('P'),

    /**
     * System is Resumed, note applies to all trade dates
     */
    RESUMED('R');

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
