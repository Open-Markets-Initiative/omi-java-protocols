package omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_26.enums;

/**
 * Identifies the type of request message that was rejected.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RejectType {

    /**
     * Order Or Cancel Replace Reject
     */
    ORDER_OR_CANCEL_REPLACE_REJECT((short) 1),

    /**
     * Modify Request Reject
     */
    MODIFY_REQUEST_REJECT((short) 2),

    /**
     * Cancel Request Reject
     */
    CANCEL_REQUEST_REJECT((short) 3),

    /**
     * New Bulk Quote Reject
     */
    NEW_BULK_QUOTE_REJECT((short) 5),

    /**
     * Risk Limit Update Request Reject
     */
    RISK_LIMIT_UPDATE_REQUEST_REJECT((short) 7),

    /**
     * Bulk Cancel Request Reject Options
     */
    BULK_CANCEL_REQUEST_REJECT_OPTIONS((short) 8),

    /**
     * Cross Order Reject
     */
    CROSS_ORDER_REJECT((short) 9),

    /**
     * New Complex Series Request Reject
     */
    NEW_COMPLEX_SERIES_REQUEST_REJECT((short) 10),

    /**
     * Risk Action Request Reject
     */
    RISK_ACTION_REQUEST_REJECT((short) 11);

    private static final RejectType[] BY_WIRE = new RejectType[256];

    static {
        for (RejectType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RejectType(short wire) {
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
    public static RejectType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
