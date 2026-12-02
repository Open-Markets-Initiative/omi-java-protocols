package omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.enums;

/**
 * Leg side. Values: B = As Defined, C = Opposite
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Leg1Side {

    /**
     * As Defined
     */
    AS_DEFINED('B'),

    /**
     * Opposite
     */
    OPPOSITE('C');

    private static final Leg1Side[] BY_WIRE = new Leg1Side[256];

    static {
        for (Leg1Side value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Leg1Side(char wire) {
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
    public static Leg1Side get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
