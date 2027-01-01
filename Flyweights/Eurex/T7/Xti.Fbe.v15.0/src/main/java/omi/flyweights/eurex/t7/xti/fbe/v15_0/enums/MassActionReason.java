package omi.flyweights.eurex.t7.xti.fbe.v15_0.enums;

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
     * Volatility Interruption
     */
    VOLATILITY_INTERRUPTION((short) 110),

    /**
     * Product temporarily not tradeable
     */
    PRODUCT_TEMPORARILY_NOT_TRADEABLE((short) 111),

    /**
     * Instrument Stopped
     */
    INSTRUMENT_STOPPED((short) 113),

    /**
     * Instrument Knock Out
     */
    INSTRUMENT_KNOCK_OUT((short) 115),

    /**
     * Instrument Sold Out
     */
    INSTRUMENT_SOLD_OUT((short) 116),

    /**
     * Member has been disabled
     */
    MEMBER_DISABLE((short) 117),

    /**
     * Instrument Knock Out has been reverted
     */
    INSTRUMENT_KNOCK_OUT_REVERTED((short) 118),

    /**
     * Automatic Quote Deletion
     */
    AUTOMATIC_QUOTE_DELETION((short) 119),

    /**
     * Quote deletion outside quoting period
     */
    OUTSIDE_QUOTING_PERIOD((short) 120),

    /**
     * User Group Halt Trading due to Trading Action Request
     */
    USER_GROUP_HALT_TRADING((short) 124),

    /**
     * Instrument has been restricted by Provider
     */
    INSTRUMENT_RESTRICTED_BY_PROVIDER((short) 125),

    /**
     * Risk Monitoring Session Loss
     */
    RISK_MONITORING_SESSION_LOSS((short) 126),

    /**
     * Risk Service Unavailable
     */
    RISK_SERVICE_UNAVAILABLE((short) 127),

    /**
     * Overall Risk Limits Level 3 Breach
     */
    ORL_LEVEL_3_BREACH((short) 128),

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
