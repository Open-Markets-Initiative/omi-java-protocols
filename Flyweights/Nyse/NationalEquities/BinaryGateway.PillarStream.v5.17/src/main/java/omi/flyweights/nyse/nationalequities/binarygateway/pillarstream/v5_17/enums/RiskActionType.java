package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Risk action to perform, including query, kill switch actions, reinstatement, and symbol-level entity management.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RiskActionType {

    /**
     * Not applicable
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Query risk entity for current risk control configurations, calculations, and status
     */
    QUERY_RISK_ENTITY((short) 1),

    /**
     * Kill switch – block
     */
    KILL_SWITCH_BLOCK((short) 2),

    /**
     * Kill switch – unblock
     */
    KILL_SWITCH_UNBLOCK((short) 3),

    /**
     * Kill switch – cancel auction orders
     */
    KILL_SWITCH_CANCEL_AUCTION_ORDERS((short) 4),

    /**
     * Kill switch – cancel non-auction orders
     */
    KILL_SWITCH_CANCEL_NON_AUCTION_ORDERS((short) 5),

    /**
     * Kill switch – cancel GTC orders
     */
    KILL_SWITCH_CANCEL_GTC_ORDERS((short) 6),

    /**
     * Approve reinstatement
     */
    APPROVE_REINSTATEMENT((short) 7),

    /**
     * Risk entity reinstated after all required approvals are received and processed
     */
    RISK_ENTITY_REINSTATED((short) 8),

    /**
     * Add symbol-level risk entity
     */
    ADD_SYMBOL_LEVEL_RISK_ENTITY((short) 9),

    /**
     * Remove symbol-level risk entity
     */
    REMOVE_SYMBOL_LEVEL_RISK_ENTITY((short) 10);

    private static final RiskActionType[] BY_WIRE = new RiskActionType[256];

    static {
        for (RiskActionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RiskActionType(short wire) {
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
    public static RiskActionType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
