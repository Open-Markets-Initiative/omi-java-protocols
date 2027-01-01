package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

/**
 * Redemption Priority_Type Code 1:Senior(default) 2:Sub-Senior 3:Subordinated 4:Equity-like
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RedemptionPriorityTypeCode {

    /**
     * Senior(default)
     */
    SENIOR('1'),

    /**
     * Sub Senior
     */
    SUB_SENIOR('2'),

    /**
     * Subordinated
     */
    SUBORDINATED('3'),

    /**
     * Equity Like
     */
    EQUITY_LIKE('4'),

    /**
     * Redemption Priority Type Code null sentinel
     */
    NO_VALUE(' ');

    private static final RedemptionPriorityTypeCode[] BY_WIRE = new RedemptionPriorityTypeCode[256];

    static {
        for (RedemptionPriorityTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RedemptionPriorityTypeCode(char wire) {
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
    public static RedemptionPriorityTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
