package omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_47.enums;

/**
 * Indicator for stamp duty requirement.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StampDutyFlag {

    /**
     * Stamp Duty Required
     */
    STAMP_DUTY_REQUIRED('Y'),

    /**
     * Stamp Duty Not Required
     */
    STAMP_DUTY_NOT_REQUIRED('N');

    private static final StampDutyFlag[] BY_WIRE = new StampDutyFlag[256];

    static {
        for (StampDutyFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StampDutyFlag(char wire) {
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
    public static StampDutyFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
