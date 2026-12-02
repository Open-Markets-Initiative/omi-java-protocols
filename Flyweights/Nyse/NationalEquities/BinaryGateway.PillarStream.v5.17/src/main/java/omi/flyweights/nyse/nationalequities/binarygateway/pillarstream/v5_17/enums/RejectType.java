package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Reject type indicating which request was rejected.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RejectType {

    /**
     * Order/Cancel Replace reject
     */
    ORDER_CANCEL_REPLACE((short) 1),

    /**
     * Modify Request reject
     */
    MODIFY_REQUEST((short) 2),

    /**
     * Cancel Request reject
     */
    CANCEL_REQUEST((short) 3),

    /**
     * Bulk Cancel Request reject
     */
    BULK_CANCEL_REQUEST((short) 4),

    /**
     * Reserved for future use
     */
    RESERVED_FOR_FUTURE_USE_5((short) 5),

    /**
     * Manual Action Response reject
     */
    MANUAL_ACTION_RESPONSE((short) 6),

    /**
     * Risk Limit Update Request reject
     */
    RISK_LIMIT_UPDATE_REQUEST((short) 7),

    /**
     * Not applicable for equities markets
     */
    NOT_APPLICABLE_FOR_EQUITIES_MARKETS_8((short) 8),

    /**
     * Reserved for future use
     */
    RESERVED_FOR_FUTURE_USE_9((short) 9),

    /**
     * Not applicable for equities markets
     */
    NOT_APPLICABLE_FOR_EQUITIES_MARKETS_10((short) 10),

    /**
     * Risk Action Request reject
     */
    RISK_ACTION_REQUEST((short) 11);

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
