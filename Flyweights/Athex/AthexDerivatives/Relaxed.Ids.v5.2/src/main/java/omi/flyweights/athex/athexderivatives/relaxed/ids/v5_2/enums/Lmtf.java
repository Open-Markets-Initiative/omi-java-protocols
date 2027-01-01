package omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums;

/**
 * Mifid II deferral flag LMTF
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Lmtf {

    /**
     * False
     */
    FALSE('0'),

    /**
     * True
     */
    TRUE('1');

    private static final Lmtf[] BY_WIRE = new Lmtf[256];

    static {
        for (Lmtf value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Lmtf(char wire) {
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
    public static Lmtf get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
