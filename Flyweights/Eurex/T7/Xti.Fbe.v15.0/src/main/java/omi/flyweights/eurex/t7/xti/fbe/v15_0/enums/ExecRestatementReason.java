package omi.flyweights.eurex.t7.xti.fbe.v15_0.enums;

/**
 * Defines the ExecRestatementReason values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum ExecRestatementReason {

    /**
     * Corporate Action
     */
    CORPORATE_ACTION(0),

    /**
     * Order book restatement
     */
    ORDER_BOOK_RESTATEMENT(1),

    /**
     * Exchange option
     */
    EXCHANGE_OPTION(8),

    /**
     * Order add accepted
     */
    ORDER_ADDED(101),

    /**
     * Order modify accepted
     */
    ORDER_MODIFIED(102),

    /**
     * Order delete accepted
     */
    ORDER_CANCELLED(103),

    /**
     * IOC Order accepted
     */
    IOC_ORDER_CANCELLED(105),

    /**
     * FOK Order accepted
     */
    FOK_ORDER_CANCELLED(107),

    /**
     * Book Order executed
     */
    BOOK_ORDER_EXECUTED(108),

    /**
     * Order has been changed to IOC
     */
    CHANGED_TO_IOC(114),

    /**
     * Change of Specialist
     */
    CHANGE_OF_SPECIALIST(119),

    /**
     * Instrument State Change
     */
    INSTRUMENT_STATE_CHANGE(122),

    /**
     * Pending New
     */
    PENDING_NEW(138),

    /**
     * Pending new order processed (end of FREEZE state)
     */
    PENDING_NEW_APPLIED(141),

    /**
     * Pending modify
     */
    PENDING_REPLACE(139),

    /**
     * Pending modified order processed (end of FREEZE state)
     */
    PENDING_REPLACE_APPLIED(142),

    /**
     * End of Day processing
     */
    END_OF_DAY_PROCESSING(146),

    /**
     * Order expiration
     */
    ORDER_EXPIRATION(148),

    /**
     * Closing Auction Order has been activated
     */
    CAO_ORDER_ACTIVATED(149),

    /**
     * Closing Auction Order has been inactivated
     */
    CAO_ORDER_INACTIVATED(150),

    /**
     * Opening Auction Order has been activated
     */
    OAO_ORDER_ACTIVATED(151),

    /**
     * Opening Auction Order has been inactivated
     */
    OAO_ORDER_INACTIVATED(152),

    /**
     * Any Auction Order has been activated
     */
    AAO_ORDER_ACTIVATED(153),

    /**
     * Any Auction Order has been inactivated
     */
    AAO_ORDER_INACTIVATED(154),

    /**
     * Intraday Auction Order has been activated
     */
    IAO_ORDER_ACTIVATED(159),

    /**
     * Intraday Auction Order has been inactivated
     */
    IAO_ORDER_INACTIVATED(160),

    /**
     * Order refreshed
     */
    ORDER_REFRESHED(155),

    /**
     * One-cancels-the-other Order has been triggered
     */
    OCO_ORDER_TRIGGERED(164),

    /**
     * Stop Order has been triggered
     */
    STOP_ORDER_TRIGGERED(172),

    /**
     * Ownership Changed
     */
    OWNERSHIP_CHANGED(181),

    /**
     * Pending order deletion
     */
    ORDER_CANCELLATION_PENDING(197),

    /**
     * Pending order cancellation processed (end of FREEZE state)
     */
    PENDING_CANCELLATION_EXECUTED(199),

    /**
     * Midpoint Sweep order changed to regular order
     */
    MIDPOINT_ORDER_SWEEP(205),

    /**
     * Book or Cancel Order accepted
     */
    BOC_ORDER_CANCELLED(212),

    /**
     * Trailing Stop Updated
     */
    TRAILING_STOP_UPDATE(213),

    /**
     * Invalid SMP Instruction ID
     */
    INVALID_SMP_INSTRUCTION_ID(231),

    /**
     * Order quantity exceeds maximum quantity
     */
    EXCEEDS_MAXIMUM_QUANTITY(237),

    /**
     * Invalid limit price
     */
    INVALID_LIMIT_PRICE(238),

    /**
     * User does not exist anymore
     */
    USER_DOES_NOT_EXIST(241),

    /**
     * Session does not exist anymore
     */
    SESSION_DOES_NOT_EXIST(242),

    /**
     * Invalid stop price
     */
    INVALID_STOP_PRICE(243),

    /**
     * Instrument does not exist anymore
     */
    INSTRUMENT_DOES_NOT_EXIST(245),

    /**
     * Business Unit Risk Event
     */
    BUSINESS_UNIT_RISK_EVENT(246),

    /**
     * Panic Cancel
     */
    PANIC_CANCEL(261),

    /**
     * Dividend Payment
     */
    DIVIDEND_PAYMENT(292),

    /**
     * Last Trading Day
     */
    LAST_TRADING_DAY(294),

    /**
     * Trading Parameter Change
     */
    TRADING_PARAMETER_CHANGE(295),

    /**
     * Currency Change
     */
    CURRENCY_CHANGE(296),

    /**
     * Product Assignment Change
     */
    PRODUCT_ASSIGNMENT_CHANGE(297),

    /**
     * Reference Price Change
     */
    REFERENCE_PRICE_CHANGE(298),

    /**
     * Tick Rule Change
     */
    TICK_RULE_CHANGE(300),

    /**
     * QRS Order Expiry
     */
    QRS_EXPIRY(316),

    /**
     * RLP Order/Quote Cleanup
     */
    RLP_ORDER_QUOTE_CLEANUP(320),

    /**
     * No Value
     */
    NO_VALUE(65535);

    private static final ExecRestatementReason[] VALUES = values();

    private final int wire;

    ExecRestatementReason(int wire) {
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
    public static ExecRestatementReason get(int wire) {
        for (ExecRestatementReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
