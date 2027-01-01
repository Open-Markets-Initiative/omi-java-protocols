package omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums;

/**
 * Mifid II deferral flag DATF
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Datf {

    /**
     * False
     */
    FALSE('0'),

    /**
     * True
     */
    TRUE('1');

    private static final Datf[] BY_WIRE = new Datf[256];

    static {
        for (Datf value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Datf(char wire) {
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
    public static Datf get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
