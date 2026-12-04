package omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_47.enums;

/**
 * Trading session sub-identifier.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSessionSubId {

    /**
     * Not Yet Open No
     */
    NOT_YET_OPEN_NO((short) 100),

    /**
     * Pos Order Input Oi
     */
    POS_ORDER_INPUT_OI((short) 1),

    /**
     * Pos No Cancellation Nw
     */
    POS_NO_CANCELLATION_NW((short) 101),

    /**
     * Pos Random Matching Rm
     */
    POS_RANDOM_MATCHING_RM((short) 108),

    /**
     * Pos Order Matching Ma
     */
    POS_ORDER_MATCHING_MA((short) 2),

    /**
     * Blocking Bl
     */
    BLOCKING_BL((short) 7),

    /**
     * Continuous Trading Ct
     */
    CONTINUOUS_TRADING_CT((short) 3),

    /**
     * Cas Reference Price Fixing Rp
     */
    CAS_REFERENCE_PRICE_FIXING_RP((short) 105),

    /**
     * Cas Order Input Oi
     */
    CAS_ORDER_INPUT_OI((short) 5),

    /**
     * Cas No Cancellation Nw
     */
    CAS_NO_CANCELLATION_NW((short) 106),

    /**
     * Cas Random Close Rc
     */
    CAS_RANDOM_CLOSE_RC((short) 107),

    /**
     * Cas Order Matching Ma
     */
    CAS_ORDER_MATCHING_MA((short) 4),

    /**
     * Exchange Intervention Ei
     */
    EXCHANGE_INTERVENTION_EI((short) 102),

    /**
     * Close Cl
     */
    CLOSE_CL((short) 103),

    /**
     * Order Cancel Oc
     */
    ORDER_CANCEL_OC((short) 104),

    /**
     * Day Close Dc
     */
    DAY_CLOSE_DC((short) 0);

    private static final TradingSessionSubId[] BY_WIRE = new TradingSessionSubId[256];

    static {
        for (TradingSessionSubId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingSessionSubId(short wire) {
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
    public static TradingSessionSubId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
