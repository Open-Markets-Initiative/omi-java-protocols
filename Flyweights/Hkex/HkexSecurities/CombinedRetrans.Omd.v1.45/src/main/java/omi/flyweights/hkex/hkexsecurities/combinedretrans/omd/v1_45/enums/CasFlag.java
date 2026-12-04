package omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_45.enums;

/**
 * Indicates whether Closing Auction Session (CAS) is applicable to the security.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CasFlag {

    /**
     * Cas Applicable
     */
    CAS_APPLICABLE('Y'),

    /**
     * Cas Not Applicable
     */
    CAS_NOT_APPLICABLE('N');

    private static final CasFlag[] BY_WIRE = new CasFlag[256];

    static {
        for (CasFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CasFlag(char wire) {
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
    public static CasFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
