package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_26.enums;

/**
 * Specifies the risk action to perform
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RiskActionType {

    /**
     * No action specified
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Query risk entity for current risk control configuration, calculations, and status
     */
    QUERY((short) 1),

    /**
     * Invoke kill switch block action
     */
    KILL_SWITCH_BLOCK((short) 2),

    /**
     * Invoke kill switch unblock action
     */
    KILL_SWITCH_UNBLOCK((short) 3),

    /**
     * Cancel auction orders via kill switch
     */
    KILL_SWITCH_CANCEL_AUCTION_ORDERS((short) 4),

    /**
     * Cancel non-auction orders via kill switch
     */
    KILL_SWITCH_CANCEL_NON_AUCTION_ORDERS((short) 5),

    /**
     * Cancel good-til-cancel orders via kill switch
     */
    KILL_SWITCH_CANCEL_GTC_ORDERS((short) 6),

    /**
     * Approve reinstatement following a block breach
     */
    APPROVE_REINSTATEMENT((short) 7),

    /**
     * All reinstatement approvals received and processed
     */
    RISK_ENTITY_REINSTATED((short) 8);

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
