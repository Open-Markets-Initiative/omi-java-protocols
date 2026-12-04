package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Describes why an order was executed and the events related to its lifecycle
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExecTypeReason {

    /**
     * Not applicable
     */
    NA((short) 1),

    /**
     * Order cancelled by the canceller on client disconnect
     */
    CANCEL_ON_DISCONNECT((short) 2),

    /**
     * Order cancelled by the canceller due to expiration
     */
    EXPIRED((short) 3),

    /**
     * Notification of Stop order activation
     */
    TRIGGERED((short) 4),

    /**
     * Order cancelled by canceller due to instrument suspension
     */
    CANCEL_ON_SUSPENSION((short) 5),

    /**
     * Order reinstated
     */
    ORDER_RESTATEMENT((short) 6),

    /**
     * Iceberg order refill
     */
    ICEBERG_ORDER_REFILL((short) 7),

    /**
     * Order cancelled due to self-trade prevention
     */
    CANCEL_BY_STP((short) 8),

    /**
     * Order cancelled due to submitted Corporate Action
     */
    CANCEL_BY_CORPORATE_ACTION((short) 9),

    /**
     * Order cancelled due to mass cancel
     */
    CANCEL_BY_MASS_CANCEL((short) 10),

    /**
     * Order cancelled due to IOC/FOK
     */
    CANCEL_IOC_FOK_ORDER((short) 11),

    /**
     * Order cancelled due to market operations
     */
    CANCEL_BY_MARKET_OPERATIONS((short) 12),

    /**
     * Order replaced
     */
    REPLACED((short) 13),

    /**
     * First trade on aggressive order
     */
    FIRST_TRADE_ON_AGGRESSIVE_ORDER((short) 14),

    /**
     * Order rejected
     */
    REJECTED((short) 15),

    /**
     * Cancel on BuyOnly state entry
     */
    CANCELON_BUY_ONLY_STATE_ENTRY((short) 16),

    /**
     * Cancel on KnockedOut state entry
     */
    CANCELON_KNOCKED_OUT_STATE_ENTRY((short) 17),

    /**
     * Order cancelled due to exceeding RMA post trade limit
     */
    CANCEL_BY_RISK_MANAGEMENT((short) 18),

    /**
     * Order cancelled due to drop copy disconnect
     */
    CANCEL_ON_DC_DISCONNECT((short) 19),

    /**
     * Notification of VFA/VFC order activation
     */
    VFA_ACTIVATED((short) 20),

    /**
     * Notification of Hybrid order activation
     */
    HYBRID_ACTIVATED((short) 21);

    private static final ExecTypeReason[] BY_WIRE = new ExecTypeReason[256];

    static {
        for (ExecTypeReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExecTypeReason(short wire) {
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
    public static ExecTypeReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
