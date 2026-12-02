package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the ExecRestatementReason values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum ExecRestatementReason {

    /**
     * Order Book Restatement
     */
    ORDER_BOOK_RESTATEMENT(1),

    /**
     * Order Added
     */
    ORDER_ADDED(101),

    /**
     * Order Replaced
     */
    ORDER_MODIFIED(102),

    /**
     * Order Cancelled
     */
    ORDER_CANCELLED(103),

    /**
     * IOC Order Cancelled
     */
    IOC_ORDER_CANCELLED(105),

    /**
     * Book Order Executed
     */
    BOOK_ORDER_EXECUTED(108),

    /**
     * Market Order Triggered
     */
    MARKET_ORDER_TRIGGERED(135),

    /**
     * One-cancels-the-other Order has been triggered
     */
    OCO_ORDER_TRIGGERED(164),

    /**
     * Stop Order Triggered
     */
    STOP_ORDER_TRIGGERED(172),

    /**
     * Order Cancellation Pending
     */
    ORDER_CANCELLATION_PENDING(197),

    /**
     * Pending Cancellation Executed
     */
    PENDING_CANCELLATION_EXECUTED(199),

    /**
     * BOC Order Cancelled
     */
    BOC_ORDER_CANCELLED(212),

    /**
     * Pending Normal orders downloaded
     */
    PENDING_NORMAL_ORDERS_QUERIED(213),

    /**
     * Pending Stoploss orders downloaded
     */
    PENDING_STOPLOSS_ORDERS_QUERIED(214),

    /**
     * RRM Order Added
     */
    RRM_ORDER_ADDED(215),

    /**
     * RRM Order Accepted
     */
    RRM_ORDER_ACCEPTED(216),

    /**
     * RRM Order Deleted
     */
    RRM_ORDER_DELETED(219),

    /**
     * RRM Market Order Triggered
     */
    RRM_MARKET_ORDER_TRIGGERED(220),

    /**
     * Provisional Order Added
     */
    PROV_ORDER_ADDED(221),

    /**
     * Provisional Order Accepted
     */
    PROV_ORDER_ACCEPTED(222),

    /**
     * Provisional Order Updation Rejected
     */
    PROV_ORDER_UPDATION_REJECTED(223),

    /**
     * Provisional Order Updated Successfully
     */
    PROV_ORDER_UPDATED_SUCCESSFULLY(224),

    /**
     * Provisional Order Deleted
     */
    PROV_ORDER_DELETED(225),

    /**
     * Provisional Market Order Triggered
     */
    PROV_MARKET_ORDER_TRIGGERED(226),

    /**
     * CALLAUC Order Deleted
     */
    CALLAUC_ORDER_DELETED(231),

    /**
     * Order Cancelled: Session Expiry
     */
    GTCL_ORDER_DELETED(232),

    /**
     * Order Cancelled: Day Expiry
     */
    EOD_ORDER_DELETED(233),

    /**
     * Order Cancelled: Halt
     */
    HALT_ORDER_DELETED(234),

    /**
     * Block Deal Order Timed Out
     */
    BLOCK_DEAL_ORDER_TIMED_OUT(235),

    /**
     * Out Of Price Band Order
     */
    OUT_OF_PRICE_BAND_ORDER(236),

    /**
     * Order Worse Than Close Price
     */
    ORDER_WORSE_THAN_CLOSE_PRICE(237),

    /**
     * Market order triggered in call auction/pcas sessions
     */
    AUCTION_MARKET_ORDER_TRIGGERED(238),

    /**
     * Pending Block Deal orders downloaded
     */
    PENDING_BLOCKDEAL_ORDERS_QUERIED(239),

    /**
     * Orders cancelled due to BU is suspended
     */
    BU_SUSPENDED(240),

    /**
     * Orders cancelled due to Cooling off RRM
     */
    COOLING_OFF_RRM_ORDER_DELETED(241),

    /**
     * Orders cancelled due to MWPL RRM
     */
    MWPL_RRM_ORDER_DELETED(242),

    /**
     * Order Cancelled : SPOS Price undetermined
     */
    CALL_AUCTION_UNCROSS_ORDER_DELETED(243),

    /**
     * Order cancelled due to Collateral RRM
     */
    COLLATERAL_RRM(244),

    /**
     * Pending Market2Limit orders downloaded
     */
    PENDING_MARKET_ORDERS_QUERIED(245),

    /**
     * Self Trade Order Deleted
     */
    SELF_TRADE_ORDER_DELETED(246),

    /**
     * Reverse Trade Order Deleted
     */
    REVERSE_TRADE_ORDER_DELETED(247),

    /**
     * Pending OCO orders downloaded
     */
    PENDING_OCO_ORDERS_QUERIED(248),

    /**
     * Client RRM For Product
     */
    CLIENT_RRM_FOR_PRODUCT(250),

    /**
     * Orders cancelled due to Client Suspension
     */
    CLIENT_SUSPENDED(251),

    /**
     * Client RRM For Contract
     */
    CLIENT_RRM_FOR_CONTRACT(252),

    /**
     * Member RRM For Contract
     */
    MEMBER_RRM_FOR_CONTRACT(253),

    /**
     * Market Order Out Of Range
     */
    MARKET_ORDER_OUT_OF_RANGE(265),

    /**
     * Limit Price Out Of Range
     */
    LIMIT_PRICE_OUT_OF_RANGE(267),

    /**
     * Matching Criteria Not Fulfilled
     */
    MATCHING_CRITERIA_NOT_FULFILLED(270),

    /**
     * Price Level Quantity Exceeded
     */
    PRICE_LEVEL_QUANTITY_EXCEEDED(269),

    /**
     * Intraday Debarred
     */
    CLIENT_DEBARRED(271),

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
