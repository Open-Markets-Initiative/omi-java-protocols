package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums;

/**
 * killReason
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum KillReason {

    /**
     * Order_Cancelled_by_Client
     */
    ORDER_CANCELLED_BY_CLIENT(1),

    /**
     * Order_Expired
     */
    ORDER_EXPIRED(2),

    /**
     * Order_Cancelled_by_Market_Operations
     */
    ORDER_CANCELLED_BY_MARKET_OPERATIONS(3),

    /**
     * Order_Eliminated_due_to_Corporate_Event
     */
    ORDER_ELIMINATED_DUE_TO_CORPORATE_EVENT(4),

    /**
     * Done_for_day
     */
    DONE_FOR_DAY(5),

    /**
     * Cancelled_MTL_in_an_empty_Order_Book
     */
    CANCELLED_MTL_IN_AN_EMPTY_ORDER_BOOK(6),

    /**
     * Cancelled_by_STP
     */
    CANCELLED_BY_STP(7),

    /**
     * Remaining_quantity_killed_IOC
     */
    REMAINING_QUANTITY_KILLED_IOC(8),

    /**
     * Beginning_of_PAKO_Period
     */
    BEGINNING_OF_PAKO_PERIOD(9),

    /**
     * Order_Cancelled_due_to_Cancel_On_Disconnect_Mechanism
     */
    ORDER_CANCELLED_DUE_TO_CANCEL_ON_DISCONNECT_MECHANISM(11),

    /**
     * RFQ_expired_
     */
    RFQ_EXPIRED(12),

    /**
     * RFQ_partially_or_fully_matched_with_other_counterparts
     */
    RFQ_PARTIALLY_OR_FULLY_MATCHED_WITH_OTHER_COUNTERPARTS(13),

    /**
     * RFQ_cancelled_by_the_issuer
     */
    RFQ_CANCELLED_BY_THE_ISSUER(14),

    /**
     * RFQ_Not_matched_due_to_issuer_orders_features
     */
    RFQ_NOT_MATCHED_DUE_TO_ISSUER_ORDERS_FEATURES(15),

    /**
     * Quote_cancelled_due_to_Knock_Out
     */
    QUOTE_CANCELLED_DUE_TO_KNOCK_OUT(16),

    /**
     * Order_cancelled_due_to_a_Kill_command
     */
    ORDER_CANCELLED_DUE_TO_A_KILL_COMMAND(17),

    /**
     * Order_cancelled_due_to_Static_Collars
     */
    ORDER_CANCELLED_DUE_TO_STATIC_COLLARS(18),

    /**
     * LP_Order_cancelled_due_to_RFQ_expiration
     */
    LP_ORDER_CANCELLED_DUE_TO_RFQ_EXPIRATION(19),

    /**
     * LP_Order_cancelled_due_to_RFQ_cancellation
     */
    LP_ORDER_CANCELLED_DUE_TO_RFQ_CANCELLATION(20),

    /**
     * RFQ_Remaining_quantity_killed
     */
    RFQ_REMAINING_QUANTITY_KILLED(21),

    /**
     * LP_Order_cancelled_due_to_RFQ_confirmation
     */
    LP_ORDER_CANCELLED_DUE_TO_RFQ_CONFIRMATION(22),

    /**
     * Order_cancelled_due_to_Market_Maker_Protection
     */
    ORDER_CANCELLED_DUE_TO_MARKET_MAKER_PROTECTION(23),

    /**
     * Order_cancelled_by_clearing_risk_manager
     */
    ORDER_CANCELLED_BY_CLEARING_RISK_MANAGER(24),

    /**
     * Order_cancelled_by_member_risk_manager
     */
    ORDER_CANCELLED_BY_MEMBER_RISK_MANAGER(25),

    /**
     * Order_cancelled_due_to_Trade_Price_Validation
     */
    ORDER_CANCELLED_DUE_TO_TRADE_PRICE_VALIDATION(26),

    /**
     * Conditional_Order_cancelled_due_to_Potential_Matching
     */
    CONDITIONAL_ORDER_CANCELLED_DUE_TO_POTENTIAL_MATCHING(30),

    /**
     * Order_Cancelled_due_to_breach_of_Ownership_Limit
     */
    ORDER_CANCELLED_DUE_TO_BREACH_OF_OWNERSHIP_LIMIT(31),

    /**
     * Order_Cancelled_due_to_breach_of_Credit_Limit
     */
    ORDER_CANCELLED_DUE_TO_BREACH_OF_CREDIT_LIMIT(32),

    /**
     * Order_Cancelled_upon_CSD_request
     */
    ORDER_CANCELLED_UPON_CSD_REQUEST(33),

    /**
     * Order_Cancelled_due_to_breach_of_Short_Selling_Limit
     */
    ORDER_CANCELLED_DUE_TO_BREACH_OF_SHORT_SELLING_LIMIT(34),

    /**
     * Order_Cancelled_due_to_Instrument_not_being_Eligible_for_Margin
     */
    ORDER_CANCELLED_DUE_TO_INSTRUMENT_NOT_BEING_ELIGIBLE_FOR_MARGIN(35),

    /**
     * Order_Cancelled_due_to_a_potential_trade_outside_FSP_limits
     */
    ORDER_CANCELLED_DUE_TO_A_POTENTIAL_TRADE_OUTSIDE_FSP_LIMITS(36),

    /**
     * Remaining_RFC_Quantity_Cancelled
     */
    REMAINING_RFC_QUANTITY_CANCELLED(37),

    /**
     * Order_Cancelled_due_to_an_incorrect_Reactor_Response
     */
    ORDER_CANCELLED_DUE_TO_AN_INCORRECT_REACTOR_RESPONSE(38),

    /**
     * Order_Cancelled_due_to_Instrument_not_Eligible_for_ShortSelling
     */
    ORDER_CANCELLED_DUE_TO_INSTRUMENT_NOT_ELIGIBLE_FOR_SHORT_SELLING(39),

    /**
     * Order_Cancelled_due_to_breach_of_ShortSell_Price_Check
     */
    ORDER_CANCELLED_DUE_TO_BREACH_OF_SHORT_SELL_PRICE_CHECK(40),

    /**
     * Order_cancelled_due_to_Order_Price_Control_Collar_breach
     */
    ORDER_CANCELLED_DUE_TO_ORDER_PRICE_CONTROL_COLLAR_BREACH(41),

    /**
     * Order_cancelled_due_to_Execution_Prevention_Across_All_Firms
     */
    ORDER_CANCELLED_DUE_TO_EXECUTION_PREVENTION_ACROSS_ALL_FIRMS(42),

    /**
     * Cancelled_due_to_Breach_of_MEP_set_by_a_clearing_risk_manager
     */
    CANCELLED_DUE_TO_BREACH_OF_MEP_SET_BY_A_CLEARING_RISK_MANAGER(43),

    /**
     * Cancelled_due_to_Breach_of_MEP_set_by_a_member_risk_manager
     */
    CANCELLED_DUE_TO_BREACH_OF_MEP_SET_BY_A_MEMBER_RISK_MANAGER(44),

    /**
     * Auto_RFQ_fully_matched_with_other_counterparts
     */
    AUTO_RFQ_FULLY_MATCHED_WITH_OTHER_COUNTERPARTS(45),

    /**
     * Order_Cancelled_due_to_incompatibility_with_Uncrossing_Price
     */
    ORDER_CANCELLED_DUE_TO_INCOMPATIBILITY_WITH_UNCROSSING_PRICE(46),

    /**
     * Order_Cancelled_due_to_Remaining_Non_Allocated_Quantity
     */
    ORDER_CANCELLED_DUE_TO_REMAINING_NON_ALLOCATED_QUANTITY(47),

    /**
     * Order_Cancelled_by_Market_Operations_due_to_CSD_Unavailability
     */
    ORDER_CANCELLED_BY_MARKET_OPERATIONS_DUE_TO_CSD_UNAVAILABILITY(48),

    /**
     * killReason
     */
    NO_VALUE(65535);

    private static final KillReason[] VALUES = values();

    private final int wire;

    KillReason(int wire) {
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
    public static KillReason get(int wire) {
        for (KillReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
