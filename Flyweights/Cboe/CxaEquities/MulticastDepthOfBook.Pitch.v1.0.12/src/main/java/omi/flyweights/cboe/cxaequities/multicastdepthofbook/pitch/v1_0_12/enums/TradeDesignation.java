package omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.enums;

/**
 * Trade designation. Valid only for on-exchange executions, space otherwise.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeDesignation {

    /**
     * Cxac Limit
     */
    CXAC_LIMIT('C'),

    /**
     * Cxap Mid Point
     */
    CXAP_MID_POINT('P'),

    /**
     * Cxan Near Point
     */
    CXAN_NEAR_POINT('N'),

    /**
     * Cxaf Far Point
     */
    CXAF_FAR_POINT('F'),

    /**
     * Cxam Moc
     */
    CXAM_MOC('M'),

    /**
     * Not Applicable Off Exchange
     */
    NOT_APPLICABLE_OFF_EXCHANGE(' ');

    private static final TradeDesignation[] BY_WIRE = new TradeDesignation[256];

    static {
        for (TradeDesignation value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeDesignation(char wire) {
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
    public static TradeDesignation get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
