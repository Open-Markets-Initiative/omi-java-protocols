package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_3_a.enums;

/**
 * Scope
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Scope {

    /**
     * Reset Standard Hybrid Mass Cancel
     */
    RESET_STANDARD_HYBRID_MASS_CANCEL('A'),

    /**
     * Reset Slap
     */
    RESET_SLAP('S');

    private static final Scope[] BY_WIRE = new Scope[256];

    static {
        for (Scope value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Scope(char wire) {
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
    public static Scope get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
