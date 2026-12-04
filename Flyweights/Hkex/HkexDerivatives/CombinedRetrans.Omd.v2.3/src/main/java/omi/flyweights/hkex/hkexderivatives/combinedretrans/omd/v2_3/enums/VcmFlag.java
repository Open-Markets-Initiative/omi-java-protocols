package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_3.enums;

/**
 * Indicate whether Volatility Control Mechanism (VCM) is applicable
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum VcmFlag {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Applicable
     */
    APPLICABLE((short) 1);

    private static final VcmFlag[] BY_WIRE = new VcmFlag[256];

    static {
        for (VcmFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    VcmFlag(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static VcmFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
