package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums;

/**
 * execRestatementReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExecRestatementReason {

    /**
     * GT_RESTATEMENT
     */
    GT_RESTATEMENT((short) 1),

    /**
     * MARKET_OPTION
     */
    MARKET_OPTION((short) 8),

    /**
     * CANCEL_ON_HARD_DISCONNECTION
     */
    CANCEL_ON_HARD_DISCONNECTION((short) 100),

    /**
     * CANCEL_ON_TERMINATE
     */
    CANCEL_ON_TERMINATE((short) 101),

    /**
     * CANCEL_ON_DISCONNECT_AND_TERMINATE
     */
    CANCEL_ON_DISCONNECT_AND_TERMINATE((short) 102),

    /**
     * SELF_TRADING_PREVENTION
     */
    SELF_TRADING_PREVENTION((short) 103),

    /**
     * CANCEL_FROM_FIRMSOFT
     */
    CANCEL_FROM_FIRMSOFT((short) 105),

    /**
     * CANCEL_RESTING_ORDER_ON_SELF_TRADE
     */
    CANCEL_RESTING_ORDER_ON_SELF_TRADE((short) 107),

    /**
     * MARKET_MAKER_PROTECTION
     */
    MARKET_MAKER_PROTECTION((short) 200),

    /**
     * RISK_MANAGEMENT_CANCELLATION
     */
    RISK_MANAGEMENT_CANCELLATION((short) 201),

    /**
     * ORDER_MASS_ACTION_FROM_CLIENT_REQUEST
     */
    ORDER_MASS_ACTION_FROM_CLIENT_REQUEST((short) 202),

    /**
     * CANCEL_ORDER_DUE_TO_OPERATIONAL_ERROR
     */
    CANCEL_ORDER_DUE_TO_OPERATIONAL_ERROR((short) 203),

    /**
     * ORDER_CANCELLED_DUE_TO_OPERATIONAL_ERROR
     */
    ORDER_CANCELLED_DUE_TO_OPERATIONAL_ERROR((short) 204),

    /**
     * CANCEL_ORDER_FIRMSOFT_DUE_TO_OPERATIONAL_ERROR
     */
    CANCEL_ORDER_FIRMSOFT_DUE_TO_OPERATIONAL_ERROR((short) 205),

    /**
     * ORDER_CANCELLED_FIRMSOFT_DUE_TO_OPERATIONAL_ERROR
     */
    ORDER_CANCELLED_FIRMSOFT_DUE_TO_OPERATIONAL_ERROR((short) 206),

    /**
     * MASS_CANCEL_ORDER_DUE_TO_OPERATIONAL_ERROR_REQUEST
     */
    MASS_CANCEL_ORDER_DUE_TO_OPERATIONAL_ERROR_REQUEST((short) 207),

    /**
     * MASS_CANCEL_ORDER_DUE_TO_OPERATIONAL_ERROR_EFFECTIVE
     */
    MASS_CANCEL_ORDER_DUE_TO_OPERATIONAL_ERROR_EFFECTIVE((short) 208),

    /**
     * CANCEL_MINIMUM_QTY_BLOCK
     */
    CANCEL_MINIMUM_QTY_BLOCK((short) 209),

    /**
     * CANCEL_REMAINING_FROM_SWEEP_CROSS
     */
    CANCEL_REMAINING_FROM_SWEEP_CROSS((short) 210),

    /**
     * MASS_CANCEL_ON_BEHALF
     */
    MASS_CANCEL_ON_BEHALF((short) 211),

    /**
     * MASS_CANCEL_ON_BEHALF_DUE_TO_OPERATIONAL_ERROR_EFFECTIVE
     */
    MASS_CANCEL_ON_BEHALF_DUE_TO_OPERATIONAL_ERROR_EFFECTIVE((short) 212),

    /**
     * CANCEL_ON_MIDPOINT_BROKER_ONLY_REMOVAL
     */
    CANCEL_ON_MIDPOINT_BROKER_ONLY_REMOVAL((short) 213),

    /**
     * execRestatementReason
     */
    NO_VALUE((short) 0);

    private static final ExecRestatementReason[] BY_WIRE = new ExecRestatementReason[256];

    static {
        for (ExecRestatementReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExecRestatementReason(short wire) {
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
    public static ExecRestatementReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
