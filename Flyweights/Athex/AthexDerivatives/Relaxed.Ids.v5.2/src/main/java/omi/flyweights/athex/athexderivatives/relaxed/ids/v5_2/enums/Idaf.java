package omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums;

/**
 * Mifid II deferral flag IDAF
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Idaf {

    /**
     * False
     */
    FALSE('0'),

    /**
     * True
     */
    TRUE('1');

    private static final Idaf[] BY_WIRE = new Idaf[256];

    static {
        for (Idaf value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Idaf(char wire) {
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
    public static Idaf get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
