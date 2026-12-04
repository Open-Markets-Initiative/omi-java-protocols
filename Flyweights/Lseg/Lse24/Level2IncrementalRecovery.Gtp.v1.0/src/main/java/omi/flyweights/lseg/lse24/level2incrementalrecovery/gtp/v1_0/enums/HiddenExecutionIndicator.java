package omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums;

/**
 * For London Stock Exchange, during continuous trading and CPX session, 1[2] will be sent for execution of visible[hidden] quantities. For London Stock Exchange Auction Trades, 0 will be sent indicating 'Not Applicable' (N/A).
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum HiddenExecutionIndicator {

    /**
     * Na
     */
    NA((short) 0),

    /**
     * Visible
     */
    VISIBLE((short) 1),

    /**
     * Hidden
     */
    HIDDEN((short) 2);

    private static final HiddenExecutionIndicator[] BY_WIRE = new HiddenExecutionIndicator[256];

    static {
        for (HiddenExecutionIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    HiddenExecutionIndicator(short wire) {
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
    public static HiddenExecutionIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
