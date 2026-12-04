package omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums;

/**
 * Type of a message
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

    /**
     * The first message the order management system sends to the trading gateway, which confirms a successful logon with a Logon of its own, so both sides transmit this message type.
     */
    LOGON_MESSAGE(0x1L),

    /**
     * Sent by the trading gateway to refuse a logon, and by either side to end the session; the receiver answers with a Logout of its own, so both sides transmit this message type.
     */
    LOGOUT_MESSAGE(0x2L),

    /**
     * Sent by either side when idle so that no more than one heartbeat interval passes between messages; the body is empty.
     */
    HEARTBEAT_MESSAGE(0x3L),

    /**
     * Sent by the trading gateway when a submission fails a basic validity check, such as an unknown security code or a submission outside its time window.
     */
    BUSINESS_REJECT_MESSAGE(0x4L),

    /**
     * Sent by the order management system after logon to give, for each platform partition, the record number of the next report it expects; the gateway sends no reports for a partition the message omits.
     */
    REPORT_SYNCHRONIZATION_MESSAGE(0x5L),

    /**
     * Sent by the trading gateway after logon and whenever a platform changes state, so the order management system can control when it submits orders.
     */
    PLATFORM_STATE_INFO_MESSAGE(0x6L),

    /**
     * Sent by the trading gateway when every report of the trading day for a platform partition has been sent; its record number continues the numbering of the partition's reports.
     */
    REPORT_FINISHED_MESSAGE(0x7L),

    /**
     * Sent by the trading gateway after logon, giving the number of partitions of the platform and their numbers, which need not be consecutive.
     */
    PLATFORM_INFO_MESSAGE(0x9L),

    /**
     * Sent by the trading gateway after logon and whenever the trading session of the connected platform changes; only the fixed income platform currently sends it.
     */
    TRADING_SESSION_STATUS_MESSAGE(0xAL),

    /**
     * New order for spot bond trading by matching, ApplID 010.
     */
    BOND_SPOT_MATCHING_NEW_ORDER_MESSAGE(0x18A92L),

    /**
     * New order for centralized auction stock trading, ApplID 040. Not yet enabled.
     */
    CENTRALIZED_AUCTION_NEW_ORDER_MESSAGE(0x18AB0L),

    /**
     * New order for conversion, ApplID 041. Not yet enabled.
     */
    CONVERSION_NEW_ORDER_MESSAGE(0x18AB1L),

    /**
     * New order for inquiry, ApplID 042. Not yet enabled.
     */
    INQUIRY_NEW_ORDER_MESSAGE(0x18AB2L),

    /**
     * New order for subscription, ApplID 043. Not yet enabled.
     */
    SUBSCRIPTION_NEW_ORDER_MESSAGE(0x18AB3L),

    /**
     * New order for put back, ApplID 044. Not yet enabled.
     */
    PUT_BACK_NEW_ORDER_MESSAGE(0x18AB4L),

    /**
     * New order for tender offer acceptance, ApplID 045. Not yet enabled.
     */
    TENDER_OFFER_ACCEPTANCE_NEW_ORDER_MESSAGE(0x18AB5L),

    /**
     * New order for refinancing securities lending without agreement, ApplID 050. Not yet enabled.
     */
    REFINANCING_SECURITIES_LENDING_NON_AGREED_NEW_ORDER_MESSAGE(0x18ABAL),

    /**
     * Cancels an order; the exchange does not check the original order quantity it carries.
     */
    ORDER_CANCEL_REQUEST_MESSAGE(0x18E70L),

    /**
     * Sent by the trading gateway when an order cancel request fails.
     */
    CANCEL_REJECT_MESSAGE(0x31128L),

    /**
     * Order response and cancel execution report for spot bond trading by matching, ApplID 010: confirms or rejects a new order, a successful cancel, or an order the system cancels itself.
     */
    BOND_SPOT_MATCHING_EXECUTION_REPORT_MESSAGE(0x3151AL),

    /**
     * Order response and cancel execution report for centralized auction stock trading, ApplID 040: confirms or rejects a new order, a successful cancel, or an order the system cancels itself. Not yet enabled.
     */
    CENTRALIZED_AUCTION_EXECUTION_REPORT_MESSAGE(0x31538L),

    /**
     * Order response and cancel execution report for conversion, ApplID 041: confirms or rejects a new order, a successful cancel, or an order the system cancels itself. Not yet enabled.
     */
    CONVERSION_EXECUTION_REPORT_MESSAGE(0x31539L),

    /**
     * Order response and cancel execution report for inquiry, ApplID 042: confirms or rejects a new order; the business does not allow cancellation. Not yet enabled.
     */
    INQUIRY_EXECUTION_REPORT_MESSAGE(0x3153AL),

    /**
     * Order response and cancel execution report for subscription, ApplID 043: confirms or rejects a new order; the business does not allow cancellation. Not yet enabled.
     */
    SUBSCRIPTION_EXECUTION_REPORT_MESSAGE(0x3153BL),

    /**
     * Order response and cancel execution report for put back, ApplID 044: confirms or rejects a new order, a successful cancel, or an order the system cancels itself. Not yet enabled.
     */
    PUT_BACK_EXECUTION_REPORT_MESSAGE(0x3153CL),

    /**
     * Order response and cancel execution report for tender offer acceptance, ApplID 045: confirms or rejects a new order, a successful cancel, or an order the system cancels itself. Not yet enabled.
     */
    TENDER_OFFER_ACCEPTANCE_EXECUTION_REPORT_MESSAGE(0x3153DL),

    /**
     * Order response and cancel execution report for refinancing securities lending without agreement, ApplID 050: confirms or rejects a new order, a successful cancel, or an order the system cancels itself. Not yet enabled.
     */
    REFINANCING_SECURITIES_LENDING_NON_AGREED_EXECUTION_REPORT_MESSAGE(0x31542L),

    /**
     * Execution report for a trade on an order for spot bond trading by matching, ApplID 010.
     */
    BOND_SPOT_MATCHING_TRADE_EXECUTION_REPORT_MESSAGE(0x31902L),

    /**
     * Execution report for a trade on an order for centralized auction stock trading, ApplID 040. Not yet enabled.
     */
    CENTRALIZED_AUCTION_TRADE_EXECUTION_REPORT_MESSAGE(0x31920L),

    /**
     * Execution report for a trade on an order for refinancing securities lending without agreement, ApplID 050. Not yet enabled.
     */
    REFINANCING_SECURITIES_LENDING_NON_AGREED_TRADE_EXECUTION_REPORT_MESSAGE(0x3192AL),

    /**
     * Trade capture report for spot bond trading by negotiation, ApplID 031, submitted for matching.
     */
    BOND_SPOT_NEGOTIATED_TRADE_CAPTURE_REPORT_MESSAGE(0x19277L),

    /**
     * Trade capture report for refinancing securities lending by agreement, ApplID 051, submitted for matching. Not yet enabled.
     */
    REFINANCING_SECURITIES_LENDING_AGREED_TRADE_CAPTURE_REPORT_MESSAGE(0x1928BL),

    /**
     * Trade capture report for mutual trade confirmation, ApplID 060, submitted for matching. Not yet enabled.
     */
    MUTUAL_TRADE_CONFIRMATION_TRADE_CAPTURE_REPORT_MESSAGE(0x19294L),

    /**
     * Trade capture report for market making mutual trade confirmation, ApplID 061, submitted for matching. Not yet enabled.
     */
    MARKET_MAKING_MUTUAL_TRADE_CONFIRMATION_TRADE_CAPTURE_REPORT_MESSAGE(0x19295L),

    /**
     * Trade capture report for after hours block trading, ApplID 062, submitted for matching. Not yet enabled.
     */
    AFTER_HOURS_BLOCK_TRADE_TRADE_CAPTURE_REPORT_MESSAGE(0x19296L),

    /**
     * Trading gateway response to a trade capture report for spot bond trading by negotiation, ApplID 031.
     */
    BOND_SPOT_NEGOTIATED_TRADE_CAPTURE_REPORT_ACK_MESSAGE(0x31CFFL),

    /**
     * Trading gateway response to a trade capture report for refinancing securities lending by agreement, ApplID 051. Not yet enabled.
     */
    REFINANCING_SECURITIES_LENDING_AGREED_TRADE_CAPTURE_REPORT_ACK_MESSAGE(0x31D13L),

    /**
     * Trading gateway response to a trade capture report for mutual trade confirmation, ApplID 060. Not yet enabled.
     */
    MUTUAL_TRADE_CONFIRMATION_TRADE_CAPTURE_REPORT_ACK_MESSAGE(0x31D1CL),

    /**
     * Trading gateway response to a trade capture report for market making mutual trade confirmation, ApplID 061. Not yet enabled.
     */
    MARKET_MAKING_MUTUAL_TRADE_CONFIRMATION_TRADE_CAPTURE_REPORT_ACK_MESSAGE(0x31D1DL),

    /**
     * Trading gateway response to a trade capture report for after hours block trading, ApplID 062. Not yet enabled.
     */
    AFTER_HOURS_BLOCK_TRADE_TRADE_CAPTURE_REPORT_ACK_MESSAGE(0x31D1EL),

    /**
     * Trade confirmation of a trade capture report for spot bond trading by negotiation, ApplID 031.
     */
    BOND_SPOT_NEGOTIATED_TRADE_CAPTURE_REPORT_CONFIRMATION_MESSAGE(0x320E7L),

    /**
     * Trade confirmation of a trade capture report for refinancing securities lending by agreement, ApplID 051. Not yet enabled.
     */
    REFINANCING_SECURITIES_LENDING_AGREED_TRADE_CAPTURE_REPORT_CONFIRMATION_MESSAGE(0x320FBL),

    /**
     * Trade confirmation of a trade capture report for mutual trade confirmation, ApplID 060. Not yet enabled.
     */
    MUTUAL_TRADE_CONFIRMATION_TRADE_CAPTURE_REPORT_CONFIRMATION_MESSAGE(0x32104L),

    /**
     * Trade confirmation of a trade capture report for market making mutual trade confirmation, ApplID 061. Not yet enabled.
     */
    MARKET_MAKING_MUTUAL_TRADE_CONFIRMATION_TRADE_CAPTURE_REPORT_CONFIRMATION_MESSAGE(0x32105L),

    /**
     * Trade confirmation of a trade capture report for after hours block trading, ApplID 062. Not yet enabled.
     */
    AFTER_HOURS_BLOCK_TRADE_TRADE_CAPTURE_REPORT_CONFIRMATION_MESSAGE(0x32106L);

    private static final MsgType[] VALUES = values();

    private final long wire;

    MsgType(long wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public long wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MsgType get(long wire) {
        for (MsgType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
