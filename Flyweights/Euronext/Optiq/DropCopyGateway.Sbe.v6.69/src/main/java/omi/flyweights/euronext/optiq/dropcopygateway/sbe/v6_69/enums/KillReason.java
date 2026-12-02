package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_69.enums;

/**
 * killReason
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum KillReason {

    /**
     * Order_Cancelled_by_Client
     */
    ORDER_CANCELLEDBY_CLIENT(1),

    /**
     * Order_Expired
     */
    ORDER_EXPIRED(2),

    /**
     * Order_Cancelled_by_Market_Operations
     */
    ORDER_CANCELLEDBY_MARKET_OPERATIONS(3),

    /**
     * Order_Eliminated_due_to_Corporate_Event
     */
    ORDER_ELIMINATEDDUETO_CORPORATE_EVENT(4),

    /**
     * Done_for_day
     */
    DONEFORDAY(5),

    /**
     * Cancelled_MTL_in_an_empty_Order_Book
     */
    CANCELLED_MT_LINANEMPTY_ORDER_BOOK(6),

    /**
     * Cancelled_by_STP
     */
    CANCELLEDBY_STP(7),

    /**
     * Remaining_quantity_killed_IOC
     */
    REMAININGQUANTITYKILLED_IOC(8),

    /**
     * Beginning_of_PAKO_Period
     */
    BEGINNINGOF_PAKO_PERIOD(9),

    /**
     * Order_Cancelled_due_to_Cancel_On_Disconnect_Mechanism
     */
    ORDER_CANCELLEDDUETO_CANCEL_ON_DISCONNECT_MECHANISM(11),

    /**
     * RFQ_expired_
     */
    RF_QEXPIRED(12),

    /**
     * RFQ_partially_or_fully_matched_with_other_counterparts
     */
    RF_QPARTIALLYORFULLYMATCHEDWITHOTHERCOUNTERPARTS(13),

    /**
     * RFQ_cancelled_by_the_issuer
     */
    RF_QCANCELLEDBYTHEISSUER(14),

    /**
     * RFQ_Not_matched_due_to_issuer_orders_features
     */
    RFQ_NOTMATCHEDDUETOISSUERORDERSFEATURES(15),

    /**
     * Quote_cancelled_due_to_Knock_Out
     */
    QUOTECANCELLEDDUETO_KNOCK_OUT(16),

    /**
     * Order_cancelled_due_to_a_Kill_command
     */
    ORDERCANCELLEDDUETOA_KILLCOMMAND(17),

    /**
     * Order_cancelled_due_to_Static_Collars
     */
    ORDERCANCELLEDDUETO_STATIC_COLLARS(18),

    /**
     * LP_Order_cancelled_due_to_RFQ_expiration
     */
    LP_ORDERCANCELLEDDUETO_RF_QEXPIRATION(19),

    /**
     * LP_Order_cancelled_due_to_RFQ_cancellation
     */
    LP_ORDERCANCELLEDDUETO_RF_QCANCELLATION(20),

    /**
     * RFQ_Remaining_quantity_killed
     */
    RFQ_REMAININGQUANTITYKILLED(21),

    /**
     * LP_Order_cancelled_due_to_RFQ_confirmation
     */
    LP_ORDERCANCELLEDDUETO_RF_QCONFIRMATION(22),

    /**
     * Order_cancelled_due_to_Market_Maker_Protection
     */
    ORDERCANCELLEDDUETO_MARKET_MAKER_PROTECTION(23),

    /**
     * Order_cancelled_by_clearing_risk_manager
     */
    ORDERCANCELLEDBYCLEARINGRISKMANAGER(24),

    /**
     * Order_cancelled_by_member_risk_manager
     */
    ORDERCANCELLEDBYMEMBERRISKMANAGER(25),

    /**
     * Order_cancelled_due_to_Trade_Price_Validation
     */
    ORDERCANCELLEDDUETO_TRADE_PRICE_VALIDATION(26),

    /**
     * Conditional_Order_cancelled_due_to_Potential_Matching
     */
    CONDITIONAL_ORDERCANCELLEDDUETO_POTENTIAL_MATCHING(30),

    /**
     * Order_Cancelled_due_to_breach_of_Ownership_Limit
     */
    ORDER_CANCELLEDDUETOBREACHOF_OWNERSHIP_LIMIT(31),

    /**
     * Order_Cancelled_due_to_breach_of_Credit_Limit
     */
    ORDER_CANCELLEDDUETOBREACHOF_CREDIT_LIMIT(32),

    /**
     * Order_Cancelled_upon_CSD_request
     */
    ORDER_CANCELLEDUPON_CS_DREQUEST(33),

    /**
     * Order_Cancelled_due_to_breach_of_Short_Selling_Limit
     */
    ORDER_CANCELLEDDUETOBREACHOF_SHORT_SELLING_LIMIT(34),

    /**
     * Order_Cancelled_due_to_Instrument_not_being_Eligible_for_Margin
     */
    ORDER_CANCELLEDDUETO_INSTRUMENTNOTBEING_ELIGIBLEFOR_MARGIN(35),

    /**
     * Order_Cancelled_due_to_a_potential_trade_outside_FSP_limits
     */
    ORDER_CANCELLEDDUETOAPOTENTIALTRADEOUTSIDE_FS_PLIMITS(36),

    /**
     * Remaining_RFC_Quantity_Cancelled
     */
    REMAINING_RFC_QUANTITY_CANCELLED(37),

    /**
     * Order_Cancelled_due_to_an_incorrect_Reactor_Response
     */
    ORDER_CANCELLEDDUETOANINCORRECT_REACTOR_RESPONSE(38),

    /**
     * Order_Cancelled_due_to_Instrument_not_Eligible_for_ShortSelling
     */
    ORDER_CANCELLEDDUETO_INSTRUMENTNOT_ELIGIBLEFOR_SHORT_SELLING(39),

    /**
     * Order_Cancelled_due_to_breach_of_ShortSell_Price_Check
     */
    ORDER_CANCELLEDDUETOBREACHOF_SHORT_SELL_PRICE_CHECK(40),

    /**
     * Order_cancelled_due_to_Order_Price_Control_Collar_breach
     */
    ORDERCANCELLEDDUETO_ORDER_PRICE_CONTROL_COLLARBREACH(41),

    /**
     * Order_cancelled_due_to_Execution_Prevention_Across_All_Firms
     */
    ORDERCANCELLEDDUETO_EXECUTION_PREVENTION_ACROSS_ALL_FIRMS(42),

    /**
     * Cancelled_due_to_Breach_of_MEP_set_by_a_clearing_risk_manager
     */
    CANCELLEDDUETO_BREACHOF_ME_PSETBYACLEARINGRISKMANAGER(43),

    /**
     * Cancelled_due_to_Breach_of_MEP_set_by_a_member_risk_manager
     */
    CANCELLEDDUETO_BREACHOF_ME_PSETBYAMEMBERRISKMANAGER(44),

    /**
     * Auto_RFQ_fully_matched_with_other_counterparts
     */
    AUTO_RF_QFULLYMATCHEDWITHOTHERCOUNTERPARTS(45),

    /**
     * Order_Cancelled_due_to_incompatibility_with_Uncrossing_Price
     */
    ORDER_CANCELLEDDUETOINCOMPATIBILITYWITH_UNCROSSING_PRICE(46),

    /**
     * Order_Cancelled_due_to_Remaining_Non_Allocated_Quantity
     */
    ORDER_CANCELLEDDUETO_REMAINING_NON_ALLOCATED_QUANTITY(47),

    /**
     * Order_Cancelled_by_Market_Operations_due_to_CSD_Unavailability
     */
    ORDER_CANCELLEDBY_MARKET_OPERATIONSDUETO_CSD_UNAVAILABILITY(48),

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
