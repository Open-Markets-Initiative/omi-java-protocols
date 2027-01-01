package omi.euronext.optiq.dropcopygateway.sbe.v6_69.enums;

import java.util.Optional;

/**
 * killReason
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum KillReason {

    /**
     * Order_Cancelled_by_Client
     */
    ORDER_CANCELLED_BY_CLIENT(1, "Order_Cancelled_by_Client"),

    /**
     * Order_Expired
     */
    ORDER_EXPIRED(2, "Order_Expired"),

    /**
     * Order_Cancelled_by_Market_Operations
     */
    ORDER_CANCELLED_BY_MARKET_OPERATIONS(3, "Order_Cancelled_by_Market_Operations"),

    /**
     * Order_Eliminated_due_to_Corporate_Event
     */
    ORDER_ELIMINATED_DUE_TO_CORPORATE_EVENT(4, "Order_Eliminated_due_to_Corporate_Event"),

    /**
     * Done_for_day
     */
    DONE_FOR_DAY(5, "Done_for_day"),

    /**
     * Cancelled_MTL_in_an_empty_Order_Book
     */
    CANCELLED_MTL_IN_AN_EMPTY_ORDER_BOOK(6, "Cancelled_MTL_in_an_empty_Order_Book"),

    /**
     * Cancelled_by_STP
     */
    CANCELLED_BY_STP(7, "Cancelled_by_STP"),

    /**
     * Remaining_quantity_killed_IOC
     */
    REMAINING_QUANTITY_KILLED_IOC(8, "Remaining_quantity_killed_IOC"),

    /**
     * Beginning_of_PAKO_Period
     */
    BEGINNING_OF_PAKO_PERIOD(9, "Beginning_of_PAKO_Period"),

    /**
     * Order_Cancelled_due_to_Cancel_On_Disconnect_Mechanism
     */
    ORDER_CANCELLED_DUE_TO_CANCEL_ON_DISCONNECT_MECHANISM(11, "Order_Cancelled_due_to_Cancel_On_Disconnect_Mechanism"),

    /**
     * RFQ_expired_
     */
    RFQ_EXPIRED(12, "RFQ_expired_"),

    /**
     * RFQ_partially_or_fully_matched_with_other_counterparts
     */
    RFQ_PARTIALLY_OR_FULLY_MATCHED_WITH_OTHER_COUNTERPARTS(13, "RFQ_partially_or_fully_matched_with_other_counterparts"),

    /**
     * RFQ_cancelled_by_the_issuer
     */
    RFQ_CANCELLED_BY_THE_ISSUER(14, "RFQ_cancelled_by_the_issuer"),

    /**
     * RFQ_Not_matched_due_to_issuer_orders_features
     */
    RFQ_NOT_MATCHED_DUE_TO_ISSUER_ORDERS_FEATURES(15, "RFQ_Not_matched_due_to_issuer_orders_features"),

    /**
     * Quote_cancelled_due_to_Knock_Out
     */
    QUOTE_CANCELLED_DUE_TO_KNOCK_OUT(16, "Quote_cancelled_due_to_Knock_Out"),

    /**
     * Order_cancelled_due_to_a_Kill_command
     */
    ORDER_CANCELLED_DUE_TO_A_KILL_COMMAND(17, "Order_cancelled_due_to_a_Kill_command"),

    /**
     * Order_cancelled_due_to_Static_Collars
     */
    ORDER_CANCELLED_DUE_TO_STATIC_COLLARS(18, "Order_cancelled_due_to_Static_Collars"),

    /**
     * LP_Order_cancelled_due_to_RFQ_expiration
     */
    LP_ORDER_CANCELLED_DUE_TO_RFQ_EXPIRATION(19, "LP_Order_cancelled_due_to_RFQ_expiration"),

    /**
     * LP_Order_cancelled_due_to_RFQ_cancellation
     */
    LP_ORDER_CANCELLED_DUE_TO_RFQ_CANCELLATION(20, "LP_Order_cancelled_due_to_RFQ_cancellation"),

    /**
     * RFQ_Remaining_quantity_killed
     */
    RFQ_REMAINING_QUANTITY_KILLED(21, "RFQ_Remaining_quantity_killed"),

    /**
     * LP_Order_cancelled_due_to_RFQ_confirmation
     */
    LP_ORDER_CANCELLED_DUE_TO_RFQ_CONFIRMATION(22, "LP_Order_cancelled_due_to_RFQ_confirmation"),

    /**
     * Order_cancelled_due_to_Market_Maker_Protection
     */
    ORDER_CANCELLED_DUE_TO_MARKET_MAKER_PROTECTION(23, "Order_cancelled_due_to_Market_Maker_Protection"),

    /**
     * Order_cancelled_by_clearing_risk_manager
     */
    ORDER_CANCELLED_BY_CLEARING_RISK_MANAGER(24, "Order_cancelled_by_clearing_risk_manager"),

    /**
     * Order_cancelled_by_member_risk_manager
     */
    ORDER_CANCELLED_BY_MEMBER_RISK_MANAGER(25, "Order_cancelled_by_member_risk_manager"),

    /**
     * Order_cancelled_due_to_Trade_Price_Validation
     */
    ORDER_CANCELLED_DUE_TO_TRADE_PRICE_VALIDATION(26, "Order_cancelled_due_to_Trade_Price_Validation"),

    /**
     * Conditional_Order_cancelled_due_to_Potential_Matching
     */
    CONDITIONAL_ORDER_CANCELLED_DUE_TO_POTENTIAL_MATCHING(30, "Conditional_Order_cancelled_due_to_Potential_Matching"),

    /**
     * Order_Cancelled_due_to_breach_of_Ownership_Limit
     */
    ORDER_CANCELLED_DUE_TO_BREACH_OF_OWNERSHIP_LIMIT(31, "Order_Cancelled_due_to_breach_of_Ownership_Limit"),

    /**
     * Order_Cancelled_due_to_breach_of_Credit_Limit
     */
    ORDER_CANCELLED_DUE_TO_BREACH_OF_CREDIT_LIMIT(32, "Order_Cancelled_due_to_breach_of_Credit_Limit"),

    /**
     * Order_Cancelled_upon_CSD_request
     */
    ORDER_CANCELLED_UPON_CSD_REQUEST(33, "Order_Cancelled_upon_CSD_request"),

    /**
     * Order_Cancelled_due_to_breach_of_Short_Selling_Limit
     */
    ORDER_CANCELLED_DUE_TO_BREACH_OF_SHORT_SELLING_LIMIT(34, "Order_Cancelled_due_to_breach_of_Short_Selling_Limit"),

    /**
     * Order_Cancelled_due_to_Instrument_not_being_Eligible_for_Margin
     */
    ORDER_CANCELLED_DUE_TO_INSTRUMENT_NOT_BEING_ELIGIBLE_FOR_MARGIN(35, "Order_Cancelled_due_to_Instrument_not_being_Eligible_for_Margin"),

    /**
     * Order_Cancelled_due_to_a_potential_trade_outside_FSP_limits
     */
    ORDER_CANCELLED_DUE_TO_A_POTENTIAL_TRADE_OUTSIDE_FSP_LIMITS(36, "Order_Cancelled_due_to_a_potential_trade_outside_FSP_limits"),

    /**
     * Remaining_RFC_Quantity_Cancelled
     */
    REMAINING_RFC_QUANTITY_CANCELLED(37, "Remaining_RFC_Quantity_Cancelled"),

    /**
     * Order_Cancelled_due_to_an_incorrect_Reactor_Response
     */
    ORDER_CANCELLED_DUE_TO_AN_INCORRECT_REACTOR_RESPONSE(38, "Order_Cancelled_due_to_an_incorrect_Reactor_Response"),

    /**
     * Order_Cancelled_due_to_Instrument_not_Eligible_for_ShortSelling
     */
    ORDER_CANCELLED_DUE_TO_INSTRUMENT_NOT_ELIGIBLE_FOR_SHORT_SELLING(39, "Order_Cancelled_due_to_Instrument_not_Eligible_for_ShortSelling"),

    /**
     * Order_Cancelled_due_to_breach_of_ShortSell_Price_Check
     */
    ORDER_CANCELLED_DUE_TO_BREACH_OF_SHORT_SELL_PRICE_CHECK(40, "Order_Cancelled_due_to_breach_of_ShortSell_Price_Check"),

    /**
     * Order_cancelled_due_to_Order_Price_Control_Collar_breach
     */
    ORDER_CANCELLED_DUE_TO_ORDER_PRICE_CONTROL_COLLAR_BREACH(41, "Order_cancelled_due_to_Order_Price_Control_Collar_breach"),

    /**
     * Order_cancelled_due_to_Execution_Prevention_Across_All_Firms
     */
    ORDER_CANCELLED_DUE_TO_EXECUTION_PREVENTION_ACROSS_ALL_FIRMS(42, "Order_cancelled_due_to_Execution_Prevention_Across_All_Firms"),

    /**
     * Cancelled_due_to_Breach_of_MEP_set_by_a_clearing_risk_manager
     */
    CANCELLED_DUE_TO_BREACH_OF_MEP_SET_BY_A_CLEARING_RISK_MANAGER(43, "Cancelled_due_to_Breach_of_MEP_set_by_a_clearing_risk_manager"),

    /**
     * Cancelled_due_to_Breach_of_MEP_set_by_a_member_risk_manager
     */
    CANCELLED_DUE_TO_BREACH_OF_MEP_SET_BY_A_MEMBER_RISK_MANAGER(44, "Cancelled_due_to_Breach_of_MEP_set_by_a_member_risk_manager"),

    /**
     * Auto_RFQ_fully_matched_with_other_counterparts
     */
    AUTO_RFQ_FULLY_MATCHED_WITH_OTHER_COUNTERPARTS(45, "Auto_RFQ_fully_matched_with_other_counterparts"),

    /**
     * Order_Cancelled_due_to_incompatibility_with_Uncrossing_Price
     */
    ORDER_CANCELLED_DUE_TO_INCOMPATIBILITY_WITH_UNCROSSING_PRICE(46, "Order_Cancelled_due_to_incompatibility_with_Uncrossing_Price"),

    /**
     * Order_Cancelled_due_to_Remaining_Non_Allocated_Quantity
     */
    ORDER_CANCELLED_DUE_TO_REMAINING_NON_ALLOCATED_QUANTITY(47, "Order_Cancelled_due_to_Remaining_Non_Allocated_Quantity"),

    /**
     * Order_Cancelled_by_Market_Operations_due_to_CSD_Unavailability
     */
    ORDER_CANCELLED_BY_MARKET_OPERATIONS_DUE_TO_CSD_UNAVAILABILITY(48, "Order_Cancelled_by_Market_Operations_due_to_CSD_Unavailability"),

    /**
     * killReason
     */
    NO_VALUE(65535, "killReason");

    private final int wire;

    private final String description;

    KillReason(int wire, String description) {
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
    public static Optional<KillReason> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(ORDER_CANCELLED_BY_CLIENT);
            case 2 -> Optional.of(ORDER_EXPIRED);
            case 3 -> Optional.of(ORDER_CANCELLED_BY_MARKET_OPERATIONS);
            case 4 -> Optional.of(ORDER_ELIMINATED_DUE_TO_CORPORATE_EVENT);
            case 5 -> Optional.of(DONE_FOR_DAY);
            case 6 -> Optional.of(CANCELLED_MTL_IN_AN_EMPTY_ORDER_BOOK);
            case 7 -> Optional.of(CANCELLED_BY_STP);
            case 8 -> Optional.of(REMAINING_QUANTITY_KILLED_IOC);
            case 9 -> Optional.of(BEGINNING_OF_PAKO_PERIOD);
            case 11 -> Optional.of(ORDER_CANCELLED_DUE_TO_CANCEL_ON_DISCONNECT_MECHANISM);
            case 12 -> Optional.of(RFQ_EXPIRED);
            case 13 -> Optional.of(RFQ_PARTIALLY_OR_FULLY_MATCHED_WITH_OTHER_COUNTERPARTS);
            case 14 -> Optional.of(RFQ_CANCELLED_BY_THE_ISSUER);
            case 15 -> Optional.of(RFQ_NOT_MATCHED_DUE_TO_ISSUER_ORDERS_FEATURES);
            case 16 -> Optional.of(QUOTE_CANCELLED_DUE_TO_KNOCK_OUT);
            case 17 -> Optional.of(ORDER_CANCELLED_DUE_TO_A_KILL_COMMAND);
            case 18 -> Optional.of(ORDER_CANCELLED_DUE_TO_STATIC_COLLARS);
            case 19 -> Optional.of(LP_ORDER_CANCELLED_DUE_TO_RFQ_EXPIRATION);
            case 20 -> Optional.of(LP_ORDER_CANCELLED_DUE_TO_RFQ_CANCELLATION);
            case 21 -> Optional.of(RFQ_REMAINING_QUANTITY_KILLED);
            case 22 -> Optional.of(LP_ORDER_CANCELLED_DUE_TO_RFQ_CONFIRMATION);
            case 23 -> Optional.of(ORDER_CANCELLED_DUE_TO_MARKET_MAKER_PROTECTION);
            case 24 -> Optional.of(ORDER_CANCELLED_BY_CLEARING_RISK_MANAGER);
            case 25 -> Optional.of(ORDER_CANCELLED_BY_MEMBER_RISK_MANAGER);
            case 26 -> Optional.of(ORDER_CANCELLED_DUE_TO_TRADE_PRICE_VALIDATION);
            case 30 -> Optional.of(CONDITIONAL_ORDER_CANCELLED_DUE_TO_POTENTIAL_MATCHING);
            case 31 -> Optional.of(ORDER_CANCELLED_DUE_TO_BREACH_OF_OWNERSHIP_LIMIT);
            case 32 -> Optional.of(ORDER_CANCELLED_DUE_TO_BREACH_OF_CREDIT_LIMIT);
            case 33 -> Optional.of(ORDER_CANCELLED_UPON_CSD_REQUEST);
            case 34 -> Optional.of(ORDER_CANCELLED_DUE_TO_BREACH_OF_SHORT_SELLING_LIMIT);
            case 35 -> Optional.of(ORDER_CANCELLED_DUE_TO_INSTRUMENT_NOT_BEING_ELIGIBLE_FOR_MARGIN);
            case 36 -> Optional.of(ORDER_CANCELLED_DUE_TO_A_POTENTIAL_TRADE_OUTSIDE_FSP_LIMITS);
            case 37 -> Optional.of(REMAINING_RFC_QUANTITY_CANCELLED);
            case 38 -> Optional.of(ORDER_CANCELLED_DUE_TO_AN_INCORRECT_REACTOR_RESPONSE);
            case 39 -> Optional.of(ORDER_CANCELLED_DUE_TO_INSTRUMENT_NOT_ELIGIBLE_FOR_SHORT_SELLING);
            case 40 -> Optional.of(ORDER_CANCELLED_DUE_TO_BREACH_OF_SHORT_SELL_PRICE_CHECK);
            case 41 -> Optional.of(ORDER_CANCELLED_DUE_TO_ORDER_PRICE_CONTROL_COLLAR_BREACH);
            case 42 -> Optional.of(ORDER_CANCELLED_DUE_TO_EXECUTION_PREVENTION_ACROSS_ALL_FIRMS);
            case 43 -> Optional.of(CANCELLED_DUE_TO_BREACH_OF_MEP_SET_BY_A_CLEARING_RISK_MANAGER);
            case 44 -> Optional.of(CANCELLED_DUE_TO_BREACH_OF_MEP_SET_BY_A_MEMBER_RISK_MANAGER);
            case 45 -> Optional.of(AUTO_RFQ_FULLY_MATCHED_WITH_OTHER_COUNTERPARTS);
            case 46 -> Optional.of(ORDER_CANCELLED_DUE_TO_INCOMPATIBILITY_WITH_UNCROSSING_PRICE);
            case 47 -> Optional.of(ORDER_CANCELLED_DUE_TO_REMAINING_NON_ALLOCATED_QUANTITY);
            case 48 -> Optional.of(ORDER_CANCELLED_BY_MARKET_OPERATIONS_DUE_TO_CSD_UNAVAILABILITY);
            case 65535 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
