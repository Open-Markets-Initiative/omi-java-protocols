package omi.flyweights.eurex.t7.eti.fbe.v13_0.enums;

/**
 * Defines the LegPositionEffect values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LegPositionEffect {

    /**
     * Close
     */
    CLOSE('C'),

    /**
     * Open
     */
    OPEN('O');

    private static final LegPositionEffect[] BY_WIRE = new LegPositionEffect[256];

    static {
        for (LegPositionEffect value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LegPositionEffect(char wire) {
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
    public static LegPositionEffect get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
