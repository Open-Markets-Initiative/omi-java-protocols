package omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.enums;

/**
 * An indicator for bypass crosses, which can be printed outside of the Protected NBBO and are not subject to cross interference.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Bypass {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * Default
     */
    NO('N');

    private static final Bypass[] BY_WIRE = new Bypass[256];

    static {
        for (Bypass value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Bypass(char wire) {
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
    public static Bypass get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
