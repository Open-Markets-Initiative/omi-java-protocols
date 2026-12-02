package omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.enums;

/**
 * Indicates whether or not the security is a CCASS security.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CcassFlag {

    /**
     * Ccass Security
     */
    CCASS_SECURITY('Y'),

    /**
     * Non Ccass Security
     */
    NON_CCASS_SECURITY('N');

    private static final CcassFlag[] BY_WIRE = new CcassFlag[256];

    static {
        for (CcassFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CcassFlag(char wire) {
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
    public static CcassFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
