package omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_46.enums;

/**
 * Indicates whether Volatility Control Mechanism (VCM) is applicable to the security.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum VcmFlag {

    /**
     * Vcm Applicable
     */
    VCM_APPLICABLE('Y'),

    /**
     * Vcm Not Applicable
     */
    VCM_NOT_APPLICABLE('N');

    private static final VcmFlag[] BY_WIRE = new VcmFlag[256];

    static {
        for (VcmFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    VcmFlag(char wire) {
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
    public static VcmFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
