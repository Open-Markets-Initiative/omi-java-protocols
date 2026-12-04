package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Passive or aggressive indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AggressorIndicator2 {

    /**
     * Passive
     */
    PASSIVE('P'),

    /**
     * Aggressive
     */
    AGGRESSIVE('A'),

    /**
     * N/A
     */
    NOT_APPLICABLE(' ');

    private static final AggressorIndicator2[] BY_WIRE = new AggressorIndicator2[256];

    static {
        for (AggressorIndicator2 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AggressorIndicator2(char wire) {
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
    public static AggressorIndicator2 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
