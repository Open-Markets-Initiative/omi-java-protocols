package omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums;

/**
 * ‘Y’/’N’
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IsBalanced {

    /**
     * Balanced
     */
    YES('Y'),

    /**
     * Not Balanced
     */
    NO('N');

    private static final IsBalanced[] BY_WIRE = new IsBalanced[256];

    static {
        for (IsBalanced value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IsBalanced(char wire) {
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
    public static IsBalanced get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
