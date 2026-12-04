package omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_46.enums;

/**
 * Indicates whether this message is the last in a sequence of messages.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LastFragment {

    /**
     * Complete
     */
    COMPLETE('Y'),

    /**
     * Not Complete
     */
    NOT_COMPLETE('N');

    private static final LastFragment[] BY_WIRE = new LastFragment[256];

    static {
        for (LastFragment value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LastFragment(char wire) {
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
    public static LastFragment get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
