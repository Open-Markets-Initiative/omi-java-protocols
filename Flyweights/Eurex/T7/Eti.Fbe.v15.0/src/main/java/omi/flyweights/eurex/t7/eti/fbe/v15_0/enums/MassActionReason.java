package omi.flyweights.eurex.t7.eti.fbe.v15_0.enums;

/**
 * Defines the MassActionReason values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassActionReason {

    /**
     * No special reason
     */
    NO_SPECIAL_REASON((short) 0),

    /**
     * Trading was stopped
     */
    STOP_TRADING((short) 1),

    /**
     * Emergency
     */
    EMERGENCY((short) 2),

    /**
     * Market Maker Protection
     */
    MARKET_MAKER_PROTECTION((short) 3),

    /**
     * Session loss or logout
     */
    SESSION_LOSS((short) 6),

    /**
     * Duplicate Session Login
     */
    DUPLICATE_SESSION_LOGIN((short) 7),

    /**
     * Clearing Risk Control
     */
    CLEARING_RISK_CONTROL((short) 8),

    /**
     * Internal connection loss
     */
    INTERNAL_CONNECTION_LOSS((short) 100),

    /**
     * Product State Halt
     */
    PRODUCT_STATE_HALT((short) 105),

    /**
     * Product State Holiday
     */
    PRODUCT_STATE_HOLIDAY((short) 106),

    /**
     * Instrument Suspended
     */
    INSTRUMENT_SUSPENDED((short) 107),

    /**
     * Complex Instrument Deletion
     */
    COMPLEX_INSTRUMENT_DELETION((short) 109),

    /**
     * Volatility Interruption
     */
    VOLATILITY_INTERRUPTION((short) 110),

    /**
     * Product temporarily not tradeable
     */
    PRODUCT_TEMPORARILY_NOT_TRADEABLE((short) 111),

    /**
     * Member has been disabled
     */
    MEMBER_DISABLE((short) 117),

    /**
     * Scaled Simple Instrument Deletion
     */
    SCALED_SIMPLE_INSTRUMENT_DELETION((short) 121),

    /**
     * D-2 Order Cancellation
     */
    D2_ORDER_CANCELLATION((short) 122),

    /**
     * User risk group has been disabled
     */
    USER_RISK_GROUP_DISABLE((short) 123),

    /**
     * User Group Halt Trading due to Trading Action Request
     */
    USER_GROUP_HALT_TRADING((short) 124),

    /**
     * Risk Monitoring Session Loss
     */
    RISK_MONITORING_SESSION_LOSS((short) 126),

    /**
     * Risk Service Unavailable
     */
    RISK_SERVICE_UNAVAILABLE((short) 127),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final MassActionReason[] BY_WIRE = new MassActionReason[256];

    static {
        for (MassActionReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MassActionReason(short wire) {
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
    public static MassActionReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
