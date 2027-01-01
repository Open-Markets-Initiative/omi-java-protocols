package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_12.enums;

/**
 * The reason the order was rejected
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RejectedOrderReason {

    /**
     * Halted
     */
    HALTED(1),

    /**
     * Quantity Exceeds Configured Safety Threshold
     */
    QUANTITY_EXCEEDS_CONFIGURED_SAFETY_THRESHOLD(2),

    /**
     * Invalid Order Book Identity
     */
    INVALID_ORDER_BOOK_IDENTITY(3),

    /**
     * Invalid Display Type
     */
    INVALID_DISPLAY_TYPE(4),

    /**
     * Nasdaq Nordic Is Closed
     */
    NASDAQ_NORDIC_IS_CLOSED(5),

    /**
     * Firm Not Authorized
     */
    FIRM_NOT_AUTHORIZED(6),

    /**
     * Outside Of Permitted Times For Requested Clearing Type
     */
    OUTSIDE_OF_PERMITTED_TIMES_FOR_REQUESTED_CLEARING_TYPE(7),

    /**
     * This Order Is Not Allowed In This Type Of Cross Stock Or Time Restrictions
     */
    THIS_ORDER_IS_NOT_ALLOWED_IN_THIS_TYPE_OF_CROSS_STOCK_OR_TIME_RESTRICTIONS(8),

    /**
     * Invalid Price
     */
    INVALID_PRICE(9),

    /**
     * Invalid Minimum Quantity
     */
    INVALID_MINIMUM_QUANTITY(10),

    /**
     * Invalid User Id
     */
    INVALID_USER_ID(11),

    /**
     * Invalid Data
     */
    INVALID_DATA(12),

    /**
     * Unspecified Error
     */
    UNSPECIFIED_ERROR(13),

    /**
     * Invalid Side
     */
    INVALID_SIDE(14),

    /**
     * Invalid Short Code
     */
    INVALID_SHORT_CODE(15),

    /**
     * Outside Of Price Collar
     */
    OUTSIDE_OF_PRICE_COLLAR(16),

    /**
     * Exceeds Maximum Order Quantity
     */
    EXCEEDS_MAXIMUM_ORDER_QUANTITY(17),

    /**
     * Exceeds Maximum Order Value
     */
    EXCEEDS_MAXIMUM_ORDER_VALUE(18),

    /**
     * Invalid Trading At Close
     */
    INVALID_TRADING_AT_CLOSE(19),

    /**
     * Exceeds Maximum Number Of Messages Per Second Configured For This Account
     */
    EXCEEDS_MAXIMUM_NUMBER_OF_MESSAGES_PER_SECOND_CONFIGURED_FOR_THIS_ACCOUNT(20),

    /**
     * Test Mode
     */
    TEST_MODE(21),

    /**
     * Dark Trading Capped
     */
    DARK_TRADING_CAPPED(22),

    /**
     * Gtc Not Allowed
     */
    GTC_NOT_ALLOWED(23),

    /**
     * Invalid Peg
     */
    INVALID_PEG(24),

    /**
     * Invalid Reserve
     */
    INVALID_RESERVE(25),

    /**
     * Invalid Gtc
     */
    INVALID_GTC(26),

    /**
     * Invalid Round Lot Quantity Below Round Lot Requirements
     */
    INVALID_ROUND_LOT_QUANTITY_BELOW_ROUND_LOT_REQUIREMENTS(27),

    /**
     * Invalid Destination
     */
    INVALID_DESTINATION(28),

    /**
     * Invalid Tif
     */
    INVALID_TIF(29),

    /**
     * Invalid Firmup
     */
    INVALID_FIRMUP(30),

    /**
     * Invalid Minrate
     */
    INVALID_MINRATE(31),

    /**
     * Invalid Maxrate
     */
    INVALID_MAXRATE(32),

    /**
     * Insufficient Value
     */
    INSUFFICIENT_VALUE(33),

    /**
     * Good Player Blocked
     */
    GOOD_PLAYER_BLOCKED(34),

    /**
     * Invalid Conditional Type
     */
    INVALID_CONDITIONAL_TYPE(35),

    /**
     * Invalid Avd
     */
    INVALID_AVD(36),

    /**
     * Invalid Order Condition
     */
    INVALID_ORDER_CONDITION(37),

    /**
     * Bad Tif With Order Condition
     */
    BAD_TIF_WITH_ORDER_CONDITION(38),

    /**
     * Bad Peg Type With Order Condition
     */
    BAD_PEG_TYPE_WITH_ORDER_CONDITION(39),

    /**
     * Invalid Cross For Order Condition
     */
    INVALID_CROSS_FOR_ORDER_CONDITION(40),

    /**
     * Order Condition Not Allowed
     */
    ORDER_CONDITION_NOT_ALLOWED(41),

    /**
     * Cancel Requested On Unknown Order
     */
    CANCEL_REQUESTED_ON_UNKNOWN_ORDER(100),

    /**
     * Cancel Requested On Order That Already Has A Pending Cancel
     */
    CANCEL_REQUESTED_ON_ORDER_THAT_ALREADY_HAS_A_PENDING_CANCEL(101),

    /**
     * Prm Order Entry Disabled
     */
    PRM_ORDER_ENTRY_DISABLED(2561),

    /**
     * Prm Invalid Symbol
     */
    PRM_INVALID_SYMBOL(2562),

    /**
     * Prm Restricted Symbol
     */
    PRM_RESTRICTED_SYMBOL(2563),

    /**
     * Prm Fails Price Check
     */
    PRM_FAILS_PRICE_CHECK(2564),

    /**
     * Prm Market Orders Not Allowed
     */
    PRM_MARKET_ORDERS_NOT_ALLOWED(2565),

    /**
     * Prm Surpasses Max Order Share Threshold
     */
    PRM_SURPASSES_MAX_ORDER_SHARE_THRESHOLD(2566),

    /**
     * Prm Surpasses Max Order Value Threshold
     */
    PRM_SURPASSES_MAX_ORDER_VALUE_THRESHOLD(2567),

    /**
     * Prm Surpasses Notional Value Threshold Future Use
     */
    PRM_SURPASSES_NOTIONAL_VALUE_THRESHOLD_FUTURE_USE(2568),

    /**
     * Prm Over Total Risk Value
     */
    PRM_OVER_TOTAL_RISK_VALUE(2569),

    /**
     * Prm Over Daily Trade One Sided Value
     */
    PRM_OVER_DAILY_TRADE_ONE_SIDED_VALUE(2570),

    /**
     * Prm Over Daily Trade Total Value
     */
    PRM_OVER_DAILY_TRADE_TOTAL_VALUE(2571),

    /**
     * Prm Over Daily Open Order One Sided Value
     */
    PRM_OVER_DAILY_OPEN_ORDER_ONE_SIDED_VALUE(2572),

    /**
     * Prm Over Daily Open Order Total Value
     */
    PRM_OVER_DAILY_OPEN_ORDER_TOTAL_VALUE(2573),

    /**
     * Prm Market Price Order Moves Auction Price Too Far
     */
    PRM_MARKET_PRICE_ORDER_MOVES_AUCTION_PRICE_TOO_FAR(2574);

    private static final RejectedOrderReason[] VALUES = values();

    private final int wire;

    RejectedOrderReason(int wire) {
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
    public static RejectedOrderReason get(int wire) {
        for (RejectedOrderReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
