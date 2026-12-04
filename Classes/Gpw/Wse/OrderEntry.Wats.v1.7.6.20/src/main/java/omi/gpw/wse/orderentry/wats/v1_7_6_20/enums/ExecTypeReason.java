package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Describes why an order was executed and the events related to its lifecycle
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExecTypeReason {

    /**
     * Not applicable
     */
    NA((short) 1, "Not applicable"),

    /**
     * Order cancelled by the canceller on client disconnect
     */
    CANCEL_ON_DISCONNECT((short) 2, "Order cancelled by the canceller on client disconnect"),

    /**
     * Order cancelled by the canceller due to expiration
     */
    EXPIRED((short) 3, "Order cancelled by the canceller due to expiration"),

    /**
     * Notification of Stop order activation
     */
    TRIGGERED((short) 4, "Notification of Stop order activation"),

    /**
     * Order cancelled by canceller due to instrument suspension
     */
    CANCEL_ON_SUSPENSION((short) 5, "Order cancelled by canceller due to instrument suspension"),

    /**
     * Order reinstated
     */
    ORDER_RESTATEMENT((short) 6, "Order reinstated"),

    /**
     * Iceberg order refill
     */
    ICEBERG_ORDER_REFILL((short) 7, "Iceberg order refill"),

    /**
     * Order cancelled due to self-trade prevention
     */
    CANCEL_BY_STP((short) 8, "Order cancelled due to self-trade prevention"),

    /**
     * Order cancelled due to submitted Corporate Action
     */
    CANCEL_BY_CORPORATE_ACTION((short) 9, "Order cancelled due to submitted Corporate Action"),

    /**
     * Order cancelled due to mass cancel
     */
    CANCEL_BY_MASS_CANCEL((short) 10, "Order cancelled due to mass cancel"),

    /**
     * Order cancelled due to IOC/FOK
     */
    CANCEL_IOC_FOK_ORDER((short) 11, "Order cancelled due to IOC/FOK"),

    /**
     * Order cancelled due to market operations
     */
    CANCEL_BY_MARKET_OPERATIONS((short) 12, "Order cancelled due to market operations"),

    /**
     * Order replaced
     */
    REPLACED((short) 13, "Order replaced"),

    /**
     * First trade on aggressive order
     */
    FIRST_TRADE_ON_AGGRESSIVE_ORDER((short) 14, "First trade on aggressive order"),

    /**
     * Order rejected
     */
    REJECTED((short) 15, "Order rejected"),

    /**
     * Cancel on BuyOnly state entry
     */
    CANCELON_BUY_ONLY_STATE_ENTRY((short) 16, "Cancel on BuyOnly state entry"),

    /**
     * Cancel on KnockedOut state entry
     */
    CANCELON_KNOCKED_OUT_STATE_ENTRY((short) 17, "Cancel on KnockedOut state entry"),

    /**
     * Order cancelled due to exceeding RMA post trade limit
     */
    CANCEL_BY_RISK_MANAGEMENT((short) 18, "Order cancelled due to exceeding RMA post trade limit"),

    /**
     * Order cancelled due to drop copy disconnect
     */
    CANCEL_ON_DC_DISCONNECT((short) 19, "Order cancelled due to drop copy disconnect"),

    /**
     * Notification of VFA/VFC order activation
     */
    VFA_ACTIVATED((short) 20, "Notification of VFA/VFC order activation"),

    /**
     * Notification of Hybrid order activation
     */
    HYBRID_ACTIVATED((short) 21, "Notification of Hybrid order activation");

    private final short wire;

    private final String description;

    ExecTypeReason(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<ExecTypeReason> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(NA);
            case 2 -> Optional.of(CANCEL_ON_DISCONNECT);
            case 3 -> Optional.of(EXPIRED);
            case 4 -> Optional.of(TRIGGERED);
            case 5 -> Optional.of(CANCEL_ON_SUSPENSION);
            case 6 -> Optional.of(ORDER_RESTATEMENT);
            case 7 -> Optional.of(ICEBERG_ORDER_REFILL);
            case 8 -> Optional.of(CANCEL_BY_STP);
            case 9 -> Optional.of(CANCEL_BY_CORPORATE_ACTION);
            case 10 -> Optional.of(CANCEL_BY_MASS_CANCEL);
            case 11 -> Optional.of(CANCEL_IOC_FOK_ORDER);
            case 12 -> Optional.of(CANCEL_BY_MARKET_OPERATIONS);
            case 13 -> Optional.of(REPLACED);
            case 14 -> Optional.of(FIRST_TRADE_ON_AGGRESSIVE_ORDER);
            case 15 -> Optional.of(REJECTED);
            case 16 -> Optional.of(CANCELON_BUY_ONLY_STATE_ENTRY);
            case 17 -> Optional.of(CANCELON_KNOCKED_OUT_STATE_ENTRY);
            case 18 -> Optional.of(CANCEL_BY_RISK_MANAGEMENT);
            case 19 -> Optional.of(CANCEL_ON_DC_DISCONNECT);
            case 20 -> Optional.of(VFA_ACTIVATED);
            case 21 -> Optional.of(HYBRID_ACTIVATED);
            default -> Optional.empty();
        };
    }
}
