package omi.hkex.hkexderivatives.fulltickrefresh.omd.v1_49.enums;

import java.util.Optional;

/**
 * Numeric identification of the State Type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum State {

    /**
     * End of the Current State for StateLevel 4; If Not Available for StateLevel 1, 2 or 3.
     */
    END_OF_THE_CURRENT_STATE_IF_NOT_AVAILABLE(0, "End of the Current State for StateLevel 4; If Not Available for StateLevel 1, 2 or 3."),

    /**
     * Open Allocation
     */
    OPEN_ALLOCATION(1, "Open Allocation"),

    /**
     * Market Closed
     */
    MARKET_CLOSED(2, "Market Closed"),

    /**
     * Market Open
     */
    MARKET_OPEN(3, "Market Open"),

    /**
     * Preopen Session
     */
    PREOPEN_SESSION(4, "Preopen Session"),

    /**
     * Preopen Allocation Session
     */
    PREOPEN_ALLOCATION_SESSION(5, "Preopen Allocation Session"),

    /**
     * Market Pause
     */
    MARKET_PAUSE(6, "Market Pause"),

    /**
     * Premarket Activities
     */
    PREMARKET_ACTIVITIES(7, "Premarket Activities"),

    /**
     * Clearing Session Started
     */
    CLEARING_SESSION_STARTED(8, "Clearing Session Started"),

    /**
     * Clearing Session Closed
     */
    CLEARING_SESSION_CLOSED(9, "Clearing Session Closed"),

    /**
     * Ahft Market Closed
     */
    AHFT_MARKET_CLOSED(10, "Ahft Market Closed"),

    /**
     * Ahft Reset Price Information
     */
    AHFT_RESET_PRICE_INFORMATION(11, "Ahft Reset Price Information"),

    /**
     * Ahft Inactive Non Order
     */
    AHFT_INACTIVE_NON_ORDER(12, "Ahft Inactive Non Order"),

    /**
     * Ahft Reset Price Information For Next Business Day
     */
    AHFT_RESET_PRICE_INFORMATION_FOR_NEXT_BUSINESS_DAY(13, "Ahft Reset Price Information For Next Business Day"),

    /**
     * Ahft Market Open
     */
    AHFT_MARKET_OPEN(14, "Ahft Market Open"),

    /**
     * Ahft Market Open Price Limit
     */
    AHFT_MARKET_OPEN_PRICE_LIMIT(15, "Ahft Market Open Price Limit"),

    /**
     * Ahft Premarket Activities
     */
    AHFT_PREMARKET_ACTIVITIES(16, "Ahft Premarket Activities"),

    /**
     * Market Open With Price Controls
     */
    MARKET_OPEN_WITH_PRICE_CONTROLS(17, "Market Open With Price Controls"),

    /**
     * Market Closed Today
     */
    MARKET_CLOSED_TODAY(18, "Market Closed Today"),

    /**
     * Market Open With Dynamic Price Banding Mechanism
     */
    MARKET_OPEN_WITH_DYNAMIC_PRICE_BANDING_MECHANISM(19, "Market Open With Dynamic Price Banding Mechanism"),

    /**
     * Site Failover
     */
    SITE_FAILOVER(20, "Site Failover"),

    /**
     * Market Closed Today E
     */
    MARKET_CLOSED_TODAY_E(21, "Market Closed Today E"),

    /**
     * Ahft Market Closed E
     */
    AHFT_MARKET_CLOSED_E(22, "Ahft Market Closed E"),

    /**
     * Market Open With Dpbm And Vcm
     */
    MARKET_OPEN_WITH_DPBM_AND_VCM(23, "Market Open With Dpbm And Vcm"),

    /**
     * Market Open With Vcm
     */
    MARKET_OPEN_WITH_VCM(24, "Market Open With Vcm"),

    /**
     * Vcm Cool Off Status With Dynamic Price Banding Mechansim
     */
    VCM_COOL_OFF_STATUS_WITH_DYNAMIC_PRICE_BANDING_MECHANSIM(25, "Vcm Cool Off Status With Dynamic Price Banding Mechansim"),

    /**
     * Vcm Cool Off Status
     */
    VCM_COOL_OFF_STATUS(26, "Vcm Cool Off Status"),

    /**
     * Reset Counter For Vcm
     */
    RESET_COUNTER_FOR_VCM(27, "Reset Counter For Vcm"),

    /**
     * Halt
     */
    HALT(28, "Halt"),

    /**
     * Reset Price Information
     */
    RESET_PRICE_INFORMATION(29, "Reset Price Information"),

    /**
     * Block Trade Only
     */
    BLOCK_TRADE_ONLY(30, "Block Trade Only");

    private final int wire;

    private final String description;

    State(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<State> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(END_OF_THE_CURRENT_STATE_IF_NOT_AVAILABLE);
            case 1 -> Optional.of(OPEN_ALLOCATION);
            case 2 -> Optional.of(MARKET_CLOSED);
            case 3 -> Optional.of(MARKET_OPEN);
            case 4 -> Optional.of(PREOPEN_SESSION);
            case 5 -> Optional.of(PREOPEN_ALLOCATION_SESSION);
            case 6 -> Optional.of(MARKET_PAUSE);
            case 7 -> Optional.of(PREMARKET_ACTIVITIES);
            case 8 -> Optional.of(CLEARING_SESSION_STARTED);
            case 9 -> Optional.of(CLEARING_SESSION_CLOSED);
            case 10 -> Optional.of(AHFT_MARKET_CLOSED);
            case 11 -> Optional.of(AHFT_RESET_PRICE_INFORMATION);
            case 12 -> Optional.of(AHFT_INACTIVE_NON_ORDER);
            case 13 -> Optional.of(AHFT_RESET_PRICE_INFORMATION_FOR_NEXT_BUSINESS_DAY);
            case 14 -> Optional.of(AHFT_MARKET_OPEN);
            case 15 -> Optional.of(AHFT_MARKET_OPEN_PRICE_LIMIT);
            case 16 -> Optional.of(AHFT_PREMARKET_ACTIVITIES);
            case 17 -> Optional.of(MARKET_OPEN_WITH_PRICE_CONTROLS);
            case 18 -> Optional.of(MARKET_CLOSED_TODAY);
            case 19 -> Optional.of(MARKET_OPEN_WITH_DYNAMIC_PRICE_BANDING_MECHANISM);
            case 20 -> Optional.of(SITE_FAILOVER);
            case 21 -> Optional.of(MARKET_CLOSED_TODAY_E);
            case 22 -> Optional.of(AHFT_MARKET_CLOSED_E);
            case 23 -> Optional.of(MARKET_OPEN_WITH_DPBM_AND_VCM);
            case 24 -> Optional.of(MARKET_OPEN_WITH_VCM);
            case 25 -> Optional.of(VCM_COOL_OFF_STATUS_WITH_DYNAMIC_PRICE_BANDING_MECHANSIM);
            case 26 -> Optional.of(VCM_COOL_OFF_STATUS);
            case 27 -> Optional.of(RESET_COUNTER_FOR_VCM);
            case 28 -> Optional.of(HALT);
            case 29 -> Optional.of(RESET_PRICE_INFORMATION);
            case 30 -> Optional.of(BLOCK_TRADE_ONLY);
            default -> Optional.empty();
        };
    }
}
