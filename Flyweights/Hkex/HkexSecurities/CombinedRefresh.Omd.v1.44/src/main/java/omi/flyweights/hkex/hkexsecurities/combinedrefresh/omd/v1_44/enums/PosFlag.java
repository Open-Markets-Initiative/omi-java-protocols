package omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_44.enums;

/**
 * Indicates whether Pre-Opening Session (POS) is applicable to the security.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PosFlag {

    /**
     * Pos Applicable
     */
    POS_APPLICABLE('Y'),

    /**
     * Pos Not Applicable
     */
    POS_NOT_APPLICABLE('N');

    private static final PosFlag[] BY_WIRE = new PosFlag[256];

    static {
        for (PosFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PosFlag(char wire) {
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
    public static PosFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
