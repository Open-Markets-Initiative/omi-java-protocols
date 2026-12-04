package omi.flyweights.bmv.bmvmarketdata.product17.intra.v1_1.enums;

/**
 * V-Variable income F-Fixed Income W-Warrants
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Income {

    /**
     * Variable Income
     */
    VARIABLE_INCOME('V'),

    /**
     * Fixed Income
     */
    FIXED_INCOME('F'),

    /**
     * Warrants
     */
    WARRANTS('W');

    private static final Income[] BY_WIRE = new Income[256];

    static {
        for (Income value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Income(char wire) {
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
    public static Income get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
