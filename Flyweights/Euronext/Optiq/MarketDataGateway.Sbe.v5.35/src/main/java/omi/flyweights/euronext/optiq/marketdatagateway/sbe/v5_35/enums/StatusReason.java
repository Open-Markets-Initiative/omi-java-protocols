package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_35.enums;

/**
 * statusReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StatusReason {

    /**
     * Scheduled
     */
    SCHEDULED((short) 0),

    /**
     * Collars_Breach
     */
    COLLARS_BREACH((short) 4),

    /**
     * Automatic_Reopening
     */
    AUTOMATIC_REOPENING((short) 7),

    /**
     * No_Liquidity_Provider
     */
    NO_LIQUIDITY_PROVIDER((short) 8),

    /**
     * KnockIn_by_Issuer
     */
    KNOCK_IN_BY_ISSUER((short) 11),

    /**
     * KnockOut_by_Exchange
     */
    KNOCK_OUT_BY_EXCHANGE((short) 12),

    /**
     * KnockOut_by_Issuer
     */
    KNOCK_OUT_BY_ISSUER((short) 13),

    /**
     * Action_by_Market_Operations
     */
    ACTION_BY_MARKET_OPERATIONS((short) 15),

    /**
     * Waiting_for_Tradable_State
     */
    WAITING_FOR_TRADABLE_STATE((short) 16),

    /**
     * New_Listing
     */
    NEW_LISTING((short) 20),

    /**
     * Due_to_Underlying
     */
    DUE_TO_UNDERLYING((short) 21),

    /**
     * Outside_of_LP_quotes
     */
    OUTSIDE_OF_LP_QUOTES((short) 22),

    /**
     * Technical
     */
    TECHNICAL((short) 23),

    /**
     * Due_to_Leg
     */
    DUE_TO_LEG((short) 24),

    /**
     * Due_to_Main_Market
     */
    DUE_TO_MAIN_MARKET((short) 25),

    /**
     * statusReason
     */
    NO_VALUE((short) 255);

    private static final StatusReason[] BY_WIRE = new StatusReason[256];

    static {
        for (StatusReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    StatusReason(short wire) {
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
    public static StatusReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
