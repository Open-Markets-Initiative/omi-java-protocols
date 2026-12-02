package omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums;

/**
 * Indicate if this is an implied order or not
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IsImplied {

    /**
     * Implied
     */
    YES('Y'),

    /**
     * Not Implied
     */
    NO('N');

    private static final IsImplied[] BY_WIRE = new IsImplied[256];

    static {
        for (IsImplied value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IsImplied(char wire) {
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
    public static IsImplied get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
