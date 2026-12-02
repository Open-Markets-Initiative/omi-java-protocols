package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

/**
 * If true, then any single fill will be for at least MinQty shares
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Meqse {

    /**
     * True
     */
    TRUE('Y'),

    /**
     * False
     */
    FALSE('N');

    private static final Meqse[] BY_WIRE = new Meqse[256];

    static {
        for (Meqse value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Meqse(char wire) {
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
    public static Meqse get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
