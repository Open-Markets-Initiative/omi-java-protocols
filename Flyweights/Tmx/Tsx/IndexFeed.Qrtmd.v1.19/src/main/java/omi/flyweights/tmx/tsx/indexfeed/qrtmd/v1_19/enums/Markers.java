package omi.flyweights.tmx.tsx.indexfeed.qrtmd.v1_19.enums;

/**
 * Marks the message carrying the closing values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Markers {

    /**
     * The last index level message of the day for a given index
     */
    CLOSE('C');

    private static final Markers[] BY_WIRE = new Markers[256];

    static {
        for (Markers value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Markers(char wire) {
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
    public static Markers get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
