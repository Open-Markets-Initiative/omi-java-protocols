package omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v1_49.enums;

/**
 * Numeric identification of the State Type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum State {

    /**
     * End of the Current State for StateLevel 4; If Not Available for StateLevel 1, 2 or 3.
     */
    END_OF_THE_CURRENT_STATE_IF_NOT_AVAILABLE(0),

    /**
     * Open Allocation
     */
    OPEN_ALLOCATION(1),

    /**
     * Market Closed
     */
    MARKET_CLOSED(2),

    /**
     * Market Open
     */
    MARKET_OPEN(3),

    /**
     * Preopen Session
     */
    PREOPEN_SESSION(4),

    /**
     * Preopen Allocation Session
     */
    PREOPEN_ALLOCATION_SESSION(5),

    /**
     * Market Pause
     */
    MARKET_PAUSE(6),

    /**
     * Premarket Activities
     */
    PREMARKET_ACTIVITIES(7),

    /**
     * Clearing Session Started
     */
    CLEARING_SESSION_STARTED(8),

    /**
     * Clearing Session Closed
     */
    CLEARING_SESSION_CLOSED(9),

    /**
     * Ahft Market Closed
     */
    AHFT_MARKET_CLOSED(10),

    /**
     * Ahft Reset Price Information
     */
    AHFT_RESET_PRICE_INFORMATION(11),

    /**
     * Ahft Inactive Non Order
     */
    AHFT_INACTIVE_NON_ORDER(12),

    /**
     * Ahft Reset Price Information For Next Business Day
     */
    AHFT_RESET_PRICE_INFORMATION_FOR_NEXT_BUSINESS_DAY(13),

    /**
     * Ahft Market Open
     */
    AHFT_MARKET_OPEN(14),

    /**
     * Ahft Market Open Price Limit
     */
    AHFT_MARKET_OPEN_PRICE_LIMIT(15),

    /**
     * Ahft Premarket Activities
     */
    AHFT_PREMARKET_ACTIVITIES(16),

    /**
     * Market Open With Price Controls
     */
    MARKET_OPEN_WITH_PRICE_CONTROLS(17),

    /**
     * Market Closed Today
     */
    MARKET_CLOSED_TODAY(18),

    /**
     * Market Open With Dynamic Price Banding Mechanism
     */
    MARKET_OPEN_WITH_DYNAMIC_PRICE_BANDING_MECHANISM(19),

    /**
     * Site Failover
     */
    SITE_FAILOVER(20),

    /**
     * Market Closed Today E
     */
    MARKET_CLOSED_TODAY_E(21),

    /**
     * Ahft Market Closed E
     */
    AHFT_MARKET_CLOSED_E(22),

    /**
     * Market Open With Dpbm And Vcm
     */
    MARKET_OPEN_WITH_DPBM_AND_VCM(23),

    /**
     * Market Open With Vcm
     */
    MARKET_OPEN_WITH_VCM(24),

    /**
     * Vcm Cool Off Status With Dynamic Price Banding Mechansim
     */
    VCM_COOL_OFF_STATUS_WITH_DYNAMIC_PRICE_BANDING_MECHANSIM(25),

    /**
     * Vcm Cool Off Status
     */
    VCM_COOL_OFF_STATUS(26),

    /**
     * Reset Counter For Vcm
     */
    RESET_COUNTER_FOR_VCM(27),

    /**
     * Halt
     */
    HALT(28),

    /**
     * Reset Price Information
     */
    RESET_PRICE_INFORMATION(29),

    /**
     * Block Trade Only
     */
    BLOCK_TRADE_ONLY(30);

    private static final State[] VALUES = values();

    private final int wire;

    State(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static State get(int wire) {
        for (State value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
