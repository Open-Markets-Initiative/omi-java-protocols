package omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums;

/**
 * Marker: ‘S’ – Start of a message bundle, ‘E’ – End of a message bundle
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StartOrEnd {

    /**
     * Start Of A Message Bundle
     */
    START('S'),

    /**
     * End Of A Message Bundle
     */
    END('E');

    private static final StartOrEnd[] BY_WIRE = new StartOrEnd[256];

    static {
        for (StartOrEnd value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StartOrEnd(char wire) {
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
    public static StartOrEnd get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
