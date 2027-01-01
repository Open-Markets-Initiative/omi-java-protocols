package omi.nasdaq.nordicequities.orderentry.ouch.v5_02_12.enums;

import java.util.Optional;

/**
 * The reason the order was rejected
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RejectedOrderReason {

    /**
     * Halted
     */
    HALTED(1, "Halted"),

    /**
     * Quantity Exceeds Configured Safety Threshold
     */
    QUANTITY_EXCEEDS_CONFIGURED_SAFETY_THRESHOLD(2, "Quantity Exceeds Configured Safety Threshold"),

    /**
     * Invalid Order Book Identity
     */
    INVALID_ORDER_BOOK_IDENTITY(3, "Invalid Order Book Identity"),

    /**
     * Invalid Display Type
     */
    INVALID_DISPLAY_TYPE(4, "Invalid Display Type"),

    /**
     * Nasdaq Nordic Is Closed
     */
    NASDAQ_NORDIC_IS_CLOSED(5, "Nasdaq Nordic Is Closed"),

    /**
     * Firm Not Authorized
     */
    FIRM_NOT_AUTHORIZED(6, "Firm Not Authorized"),

    /**
     * Outside Of Permitted Times For Requested Clearing Type
     */
    OUTSIDE_OF_PERMITTED_TIMES_FOR_REQUESTED_CLEARING_TYPE(7, "Outside Of Permitted Times For Requested Clearing Type"),

    /**
     * This Order Is Not Allowed In This Type Of Cross Stock Or Time Restrictions
     */
    THIS_ORDER_IS_NOT_ALLOWED_IN_THIS_TYPE_OF_CROSS_STOCK_OR_TIME_RESTRICTIONS(8, "This Order Is Not Allowed In This Type Of Cross Stock Or Time Restrictions"),

    /**
     * Invalid Price
     */
    INVALID_PRICE(9, "Invalid Price"),

    /**
     * Invalid Minimum Quantity
     */
    INVALID_MINIMUM_QUANTITY(10, "Invalid Minimum Quantity"),

    /**
     * Invalid User Id
     */
    INVALID_USER_ID(11, "Invalid User Id"),

    /**
     * Invalid Data
     */
    INVALID_DATA(12, "Invalid Data"),

    /**
     * Unspecified Error
     */
    UNSPECIFIED_ERROR(13, "Unspecified Error"),

    /**
     * Invalid Side
     */
    INVALID_SIDE(14, "Invalid Side"),

    /**
     * Invalid Short Code
     */
    INVALID_SHORT_CODE(15, "Invalid Short Code"),

    /**
     * Outside Of Price Collar
     */
    OUTSIDE_OF_PRICE_COLLAR(16, "Outside Of Price Collar"),

    /**
     * Exceeds Maximum Order Quantity
     */
    EXCEEDS_MAXIMUM_ORDER_QUANTITY(17, "Exceeds Maximum Order Quantity"),

    /**
     * Exceeds Maximum Order Value
     */
    EXCEEDS_MAXIMUM_ORDER_VALUE(18, "Exceeds Maximum Order Value"),

    /**
     * Invalid Trading At Close
     */
    INVALID_TRADING_AT_CLOSE(19, "Invalid Trading At Close"),

    /**
     * Exceeds Maximum Number Of Messages Per Second Configured For This Account
     */
    EXCEEDS_MAXIMUM_NUMBER_OF_MESSAGES_PER_SECOND_CONFIGURED_FOR_THIS_ACCOUNT(20, "Exceeds Maximum Number Of Messages Per Second Configured For This Account"),

    /**
     * Test Mode
     */
    TEST_MODE(21, "Test Mode"),

    /**
     * Dark Trading Capped
     */
    DARK_TRADING_CAPPED(22, "Dark Trading Capped"),

    /**
     * Gtc Not Allowed
     */
    GTC_NOT_ALLOWED(23, "Gtc Not Allowed"),

    /**
     * Invalid Peg
     */
    INVALID_PEG(24, "Invalid Peg"),

    /**
     * Invalid Reserve
     */
    INVALID_RESERVE(25, "Invalid Reserve"),

    /**
     * Invalid Gtc
     */
    INVALID_GTC(26, "Invalid Gtc"),

    /**
     * Invalid Round Lot Quantity Below Round Lot Requirements
     */
    INVALID_ROUND_LOT_QUANTITY_BELOW_ROUND_LOT_REQUIREMENTS(27, "Invalid Round Lot Quantity Below Round Lot Requirements"),

    /**
     * Invalid Destination
     */
    INVALID_DESTINATION(28, "Invalid Destination"),

    /**
     * Invalid Tif
     */
    INVALID_TIF(29, "Invalid Tif"),

    /**
     * Invalid Firmup
     */
    INVALID_FIRMUP(30, "Invalid Firmup"),

    /**
     * Invalid Minrate
     */
    INVALID_MINRATE(31, "Invalid Minrate"),

    /**
     * Invalid Maxrate
     */
    INVALID_MAXRATE(32, "Invalid Maxrate"),

    /**
     * Insufficient Value
     */
    INSUFFICIENT_VALUE(33, "Insufficient Value"),

    /**
     * Good Player Blocked
     */
    GOOD_PLAYER_BLOCKED(34, "Good Player Blocked"),

    /**
     * Invalid Conditional Type
     */
    INVALID_CONDITIONAL_TYPE(35, "Invalid Conditional Type"),

    /**
     * Invalid Avd
     */
    INVALID_AVD(36, "Invalid Avd"),

    /**
     * Invalid Order Condition
     */
    INVALID_ORDER_CONDITION(37, "Invalid Order Condition"),

    /**
     * Bad Tif With Order Condition
     */
    BAD_TIF_WITH_ORDER_CONDITION(38, "Bad Tif With Order Condition"),

    /**
     * Bad Peg Type With Order Condition
     */
    BAD_PEG_TYPE_WITH_ORDER_CONDITION(39, "Bad Peg Type With Order Condition"),

    /**
     * Invalid Cross For Order Condition
     */
    INVALID_CROSS_FOR_ORDER_CONDITION(40, "Invalid Cross For Order Condition"),

    /**
     * Order Condition Not Allowed
     */
    ORDER_CONDITION_NOT_ALLOWED(41, "Order Condition Not Allowed"),

    /**
     * Cancel Requested On Unknown Order
     */
    CANCEL_REQUESTED_ON_UNKNOWN_ORDER(100, "Cancel Requested On Unknown Order"),

    /**
     * Cancel Requested On Order That Already Has A Pending Cancel
     */
    CANCEL_REQUESTED_ON_ORDER_THAT_ALREADY_HAS_A_PENDING_CANCEL(101, "Cancel Requested On Order That Already Has A Pending Cancel"),

    /**
     * Prm Order Entry Disabled
     */
    PRM_ORDER_ENTRY_DISABLED(2561, "Prm Order Entry Disabled"),

    /**
     * Prm Invalid Symbol
     */
    PRM_INVALID_SYMBOL(2562, "Prm Invalid Symbol"),

    /**
     * Prm Restricted Symbol
     */
    PRM_RESTRICTED_SYMBOL(2563, "Prm Restricted Symbol"),

    /**
     * Prm Fails Price Check
     */
    PRM_FAILS_PRICE_CHECK(2564, "Prm Fails Price Check"),

    /**
     * Prm Market Orders Not Allowed
     */
    PRM_MARKET_ORDERS_NOT_ALLOWED(2565, "Prm Market Orders Not Allowed"),

    /**
     * Prm Surpasses Max Order Share Threshold
     */
    PRM_SURPASSES_MAX_ORDER_SHARE_THRESHOLD(2566, "Prm Surpasses Max Order Share Threshold"),

    /**
     * Prm Surpasses Max Order Value Threshold
     */
    PRM_SURPASSES_MAX_ORDER_VALUE_THRESHOLD(2567, "Prm Surpasses Max Order Value Threshold"),

    /**
     * Prm Surpasses Notional Value Threshold Future Use
     */
    PRM_SURPASSES_NOTIONAL_VALUE_THRESHOLD_FUTURE_USE(2568, "Prm Surpasses Notional Value Threshold Future Use"),

    /**
     * Prm Over Total Risk Value
     */
    PRM_OVER_TOTAL_RISK_VALUE(2569, "Prm Over Total Risk Value"),

    /**
     * Prm Over Daily Trade One Sided Value
     */
    PRM_OVER_DAILY_TRADE_ONE_SIDED_VALUE(2570, "Prm Over Daily Trade One Sided Value"),

    /**
     * Prm Over Daily Trade Total Value
     */
    PRM_OVER_DAILY_TRADE_TOTAL_VALUE(2571, "Prm Over Daily Trade Total Value"),

    /**
     * Prm Over Daily Open Order One Sided Value
     */
    PRM_OVER_DAILY_OPEN_ORDER_ONE_SIDED_VALUE(2572, "Prm Over Daily Open Order One Sided Value"),

    /**
     * Prm Over Daily Open Order Total Value
     */
    PRM_OVER_DAILY_OPEN_ORDER_TOTAL_VALUE(2573, "Prm Over Daily Open Order Total Value"),

    /**
     * Prm Market Price Order Moves Auction Price Too Far
     */
    PRM_MARKET_PRICE_ORDER_MOVES_AUCTION_PRICE_TOO_FAR(2574, "Prm Market Price Order Moves Auction Price Too Far");

    private final int wire;

    private final String description;

    RejectedOrderReason(int wire, String description) {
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
    public static Optional<RejectedOrderReason> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(HALTED);
            case 2 -> Optional.of(QUANTITY_EXCEEDS_CONFIGURED_SAFETY_THRESHOLD);
            case 3 -> Optional.of(INVALID_ORDER_BOOK_IDENTITY);
            case 4 -> Optional.of(INVALID_DISPLAY_TYPE);
            case 5 -> Optional.of(NASDAQ_NORDIC_IS_CLOSED);
            case 6 -> Optional.of(FIRM_NOT_AUTHORIZED);
            case 7 -> Optional.of(OUTSIDE_OF_PERMITTED_TIMES_FOR_REQUESTED_CLEARING_TYPE);
            case 8 -> Optional.of(THIS_ORDER_IS_NOT_ALLOWED_IN_THIS_TYPE_OF_CROSS_STOCK_OR_TIME_RESTRICTIONS);
            case 9 -> Optional.of(INVALID_PRICE);
            case 10 -> Optional.of(INVALID_MINIMUM_QUANTITY);
            case 11 -> Optional.of(INVALID_USER_ID);
            case 12 -> Optional.of(INVALID_DATA);
            case 13 -> Optional.of(UNSPECIFIED_ERROR);
            case 14 -> Optional.of(INVALID_SIDE);
            case 15 -> Optional.of(INVALID_SHORT_CODE);
            case 16 -> Optional.of(OUTSIDE_OF_PRICE_COLLAR);
            case 17 -> Optional.of(EXCEEDS_MAXIMUM_ORDER_QUANTITY);
            case 18 -> Optional.of(EXCEEDS_MAXIMUM_ORDER_VALUE);
            case 19 -> Optional.of(INVALID_TRADING_AT_CLOSE);
            case 20 -> Optional.of(EXCEEDS_MAXIMUM_NUMBER_OF_MESSAGES_PER_SECOND_CONFIGURED_FOR_THIS_ACCOUNT);
            case 21 -> Optional.of(TEST_MODE);
            case 22 -> Optional.of(DARK_TRADING_CAPPED);
            case 23 -> Optional.of(GTC_NOT_ALLOWED);
            case 24 -> Optional.of(INVALID_PEG);
            case 25 -> Optional.of(INVALID_RESERVE);
            case 26 -> Optional.of(INVALID_GTC);
            case 27 -> Optional.of(INVALID_ROUND_LOT_QUANTITY_BELOW_ROUND_LOT_REQUIREMENTS);
            case 28 -> Optional.of(INVALID_DESTINATION);
            case 29 -> Optional.of(INVALID_TIF);
            case 30 -> Optional.of(INVALID_FIRMUP);
            case 31 -> Optional.of(INVALID_MINRATE);
            case 32 -> Optional.of(INVALID_MAXRATE);
            case 33 -> Optional.of(INSUFFICIENT_VALUE);
            case 34 -> Optional.of(GOOD_PLAYER_BLOCKED);
            case 35 -> Optional.of(INVALID_CONDITIONAL_TYPE);
            case 36 -> Optional.of(INVALID_AVD);
            case 37 -> Optional.of(INVALID_ORDER_CONDITION);
            case 38 -> Optional.of(BAD_TIF_WITH_ORDER_CONDITION);
            case 39 -> Optional.of(BAD_PEG_TYPE_WITH_ORDER_CONDITION);
            case 40 -> Optional.of(INVALID_CROSS_FOR_ORDER_CONDITION);
            case 41 -> Optional.of(ORDER_CONDITION_NOT_ALLOWED);
            case 100 -> Optional.of(CANCEL_REQUESTED_ON_UNKNOWN_ORDER);
            case 101 -> Optional.of(CANCEL_REQUESTED_ON_ORDER_THAT_ALREADY_HAS_A_PENDING_CANCEL);
            case 2561 -> Optional.of(PRM_ORDER_ENTRY_DISABLED);
            case 2562 -> Optional.of(PRM_INVALID_SYMBOL);
            case 2563 -> Optional.of(PRM_RESTRICTED_SYMBOL);
            case 2564 -> Optional.of(PRM_FAILS_PRICE_CHECK);
            case 2565 -> Optional.of(PRM_MARKET_ORDERS_NOT_ALLOWED);
            case 2566 -> Optional.of(PRM_SURPASSES_MAX_ORDER_SHARE_THRESHOLD);
            case 2567 -> Optional.of(PRM_SURPASSES_MAX_ORDER_VALUE_THRESHOLD);
            case 2568 -> Optional.of(PRM_SURPASSES_NOTIONAL_VALUE_THRESHOLD_FUTURE_USE);
            case 2569 -> Optional.of(PRM_OVER_TOTAL_RISK_VALUE);
            case 2570 -> Optional.of(PRM_OVER_DAILY_TRADE_ONE_SIDED_VALUE);
            case 2571 -> Optional.of(PRM_OVER_DAILY_TRADE_TOTAL_VALUE);
            case 2572 -> Optional.of(PRM_OVER_DAILY_OPEN_ORDER_ONE_SIDED_VALUE);
            case 2573 -> Optional.of(PRM_OVER_DAILY_OPEN_ORDER_TOTAL_VALUE);
            case 2574 -> Optional.of(PRM_MARKET_PRICE_ORDER_MOVES_AUCTION_PRICE_TOO_FAR);
            default -> Optional.empty();
        };
    }
}
