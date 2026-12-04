package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_61.enums;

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
    KNOCK_INBY_ISSUER((short) 11),

    /**
     * KnockOut_by_Exchange
     */
    KNOCK_OUTBY_EXCHANGE((short) 12),

    /**
     * KnockOut_by_Issuer
     */
    KNOCK_OUTBY_ISSUER((short) 13),

    /**
     * Action_by_Market_Operations
     */
    ACTIONBY_MARKET_OPERATIONS((short) 15),

    /**
     * Waiting_for_Tradable_State
     */
    WAITINGFOR_TRADABLE_STATE((short) 16),

    /**
     * New_Listing
     */
    NEW_LISTING((short) 20),

    /**
     * Due_to_Underlying
     */
    DUETO_UNDERLYING((short) 21),

    /**
     * Outside_of_LP_quotes
     */
    OUTSIDEOF_L_PQUOTES((short) 22),

    /**
     * Technical
     */
    TECHNICAL((short) 23),

    /**
     * Due_to_Leg
     */
    DUETO_LEG((short) 24),

    /**
     * Due_to_Main_Market
     */
    DUETO_MAIN_MARKET((short) 25),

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
