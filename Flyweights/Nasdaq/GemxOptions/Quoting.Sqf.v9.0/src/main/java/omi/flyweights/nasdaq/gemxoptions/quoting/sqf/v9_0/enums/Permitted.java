package omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.enums;

/**
 * Y=Permitted, N=Not Permitted
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Permitted {

    /**
     * Permitted
     */
    PERMITTED('Y'),

    /**
     * Not Permitted
     */
    NOT_PERMITTED('N');

    private static final Permitted[] BY_WIRE = new Permitted[256];

    static {
        for (Permitted value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Permitted(char wire) {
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
    public static Permitted get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
