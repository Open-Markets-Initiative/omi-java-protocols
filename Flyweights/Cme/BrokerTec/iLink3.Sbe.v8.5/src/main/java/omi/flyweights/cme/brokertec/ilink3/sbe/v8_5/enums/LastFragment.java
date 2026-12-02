package omi.flyweights.cme.brokertec.ilink3.sbe.v8_5.enums;

/**
 * Indicates whether the message is the last message in a sequence of messages to support fragmentation
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LastFragment {

    /**
     * False, No
     */
    FALSE((short) 0),

    /**
     * True, Yes
     */
    TRUE((short) 1);

    private static final LastFragment[] BY_WIRE = new LastFragment[256];

    static {
        for (LastFragment value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LastFragment(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static LastFragment get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
