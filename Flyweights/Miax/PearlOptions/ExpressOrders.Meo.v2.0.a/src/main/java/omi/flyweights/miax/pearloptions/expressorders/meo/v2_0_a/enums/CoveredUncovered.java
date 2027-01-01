package omi.flyweights.miax.pearloptions.expressorders.meo.v2_0_a.enums;

/**
 * Covered or uncovered
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CoveredUncovered {

    /**
     * Covered
     */
    COVERED('C'),

    /**
     * Uncovered
     */
    UNCOVERED('U'),

    /**
     * For MMs
     */
    NA('N');

    private static final CoveredUncovered[] BY_WIRE = new CoveredUncovered[256];

    static {
        for (CoveredUncovered value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CoveredUncovered(char wire) {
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
    public static CoveredUncovered get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
