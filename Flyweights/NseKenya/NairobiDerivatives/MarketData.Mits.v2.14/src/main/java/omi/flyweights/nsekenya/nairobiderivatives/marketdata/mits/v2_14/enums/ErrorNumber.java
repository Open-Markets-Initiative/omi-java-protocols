package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

/**
 * This is the error number of the associated error message.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum ErrorNumber {

    /**
     * Password Changed Successfully
     */
    PASSWORD_CHANGED_SUCCESSFULLY(100),

    /**
     * Market Announcement
     */
    MARKET_ANNOUNCEMENT(102),

    /**
     * Generic Market Interaction Message
     */
    GENERIC_MARKET_INTERACTION_MESSAGE(108),

    /**
     * Successful Client Loaded
     */
    SUCCESSFUL_CLIENT_LOADED(116),

    /**
     * Your Password Expires In X Days
     */
    YOUR_PASSWORD_EXPIRES_IN_X_DAYS(120),

    /**
     * Mark To Market Rates Is Ready For Download
     */
    MARK_TO_MARKET_RATES_IS_READY_FOR_DOWNLOAD(123),

    /**
     * Daily Rates Is Ready For Download
     */
    DAILY_RATES_IS_READY_FOR_DOWNLOAD(124),

    /**
     * The Re Request Service Is Currently Un Available Please Try Again Later
     */
    THE_RE_REQUEST_SERVICE_IS_CURRENTLY_UN_AVAILABLE_PLEASE_TRY_AGAIN_LATER(126),

    /**
     * Early Valuations Are Ready For Download
     */
    EARLY_VALUATIONS_ARE_READY_FOR_DOWNLOAD(127),

    /**
     * Order Quantity Below Minimum
     */
    ORDER_QUANTITY_BELOW_MINIMUM_2(2),

    /**
     * Bid On Contract Was Not A Multiple Of The Lotsize
     */
    BID_ON_CONTRACT_WAS_NOT_A_MULTIPLE_OF_THE_LOTSIZE_3(3),

    /**
     * Trading On This Contract Is Only Allowed Between X And X
     */
    TRADING_ON_THIS_CONTRACT_IS_ONLY_ALLOWED_BETWEEN_X_AND_X(7),

    /**
     * Your Bid Initial Margin Exceeds Your Limit
     */
    YOUR_BID_INITIAL_MARGIN_EXCEEDS_YOUR_LIMIT(8),

    /**
     * Invalid Data In Bid Message Number Of Orders Exceeds Limit
     */
    INVALID_DATA_IN_BID_MESSAGE_NUMBER_OF_ORDERS_EXCEEDS_LIMIT(12),

    /**
     * Invalid Data In Bid Message Incorrect Contract Name Or Contract Doesnt Exist
     */
    INVALID_DATA_IN_BID_MESSAGE_INCORRECT_CONTRACT_NAME_OR_CONTRACT_DOESNT_EXIST(13),

    /**
     * Could Not Find Index For Contract X
     */
    COULD_NOT_FIND_INDEX_FOR_CONTRACT_X(18),

    /**
     * Could Not Create Strike
     */
    COULD_NOT_CREATE_STRIKE(19),

    /**
     * Not A Buy Sell Order
     */
    NOT_A_BUY_SELL_ORDER(20),

    /**
     * Invalid Order Type
     */
    INVALID_ORDER_TYPE(21),

    /**
     * Bid Outside Market Limits
     */
    BID_OUTSIDE_MARKET_LIMITS(22),

    /**
     * Member Does Not Exist
     */
    MEMBER_DOES_NOT_EXIST(24),

    /**
     * Order Type Not Allowed
     */
    ORDER_TYPE_NOT_ALLOWED(25),

    /**
     * Invalid Client Code
     */
    INVALID_CLIENT_CODE(26),

    /**
     * Not A Valid Member Code
     */
    NOT_A_VALID_MEMBER_CODE(27),

    /**
     * Not A Valid Clearing Member Code
     */
    NOT_A_VALID_CLEARING_MEMBER_CODE(28),

    /**
     * Invalid Front End Version
     */
    INVALID_FRONT_END_VERSION_29(29),

    /**
     * Invalid Front End Version
     */
    INVALID_FRONT_END_VERSION_30(30),

    /**
     * Dealer Does Not Belong To Member
     */
    DEALER_DOES_NOT_BELONG_TO_MEMBER(31),

    /**
     * Cannot Book Deals For Other Members
     */
    CANNOT_BOOK_DEALS_FOR_OTHER_MEMBERS(32),

    /**
     * Invalid Principal
     */
    INVALID_PRINCIPAL(33),

    /**
     * Member Does Not Belong To Clearing Member
     */
    MEMBER_DOES_NOT_BELONG_TO_CLEARING_MEMBER(34),

    /**
     * Cannot Book Deals For Other Clearing Members
     */
    CANNOT_BOOK_DEALS_FOR_OTHER_CLEARING_MEMBERS(35),

    /**
     * X Is Not A Client Of Member
     */
    X_IS_NOT_A_CLIENT_OF_MEMBER(36),

    /**
     * Invalid Counterparty
     */
    INVALID_COUNTERPARTY(37),

    /**
     * Dealer Not Found
     */
    DEALER_NOT_FOUND(39),

    /**
     * Invalid Cancel Flag
     */
    INVALID_CANCEL_FLAG(40),

    /**
     * Invalid Reference Number
     */
    INVALID_REFERENCE_NUMBER(41),

    /**
     * Instrument Not Found
     */
    INSTRUMENT_NOT_FOUND(42),

    /**
     * Contract Date Not Found
     */
    CONTRACT_DATE_NOT_FOUND(43),

    /**
     * Strike Not Found
     */
    STRIKE_NOT_FOUND(44),

    /**
     * Dealer Not A Master Dealer
     */
    DEALER_NOT_A_MASTER_DEALER(46),

    /**
     * Foktok Order Cannot Be Satisfied
     */
    FOKTOK_ORDER_CANNOT_BE_SATISFIED(47),

    /**
     * All Or Nothing Not Allowed
     */
    ALL_OR_NOTHING_NOT_ALLOWED(48),

    /**
     * Trading On This Contract Is Closed
     */
    TRADING_ON_THIS_CONTRACT_IS_CLOSED(49),

    /**
     * Order Quantity Below Minimum
     */
    ORDER_QUANTITY_BELOW_MINIMUM_50(50),

    /**
     * Bid On Contract Was Not A Multiple Of The Lotsize
     */
    BID_ON_CONTRACT_WAS_NOT_A_MULTIPLE_OF_THE_LOTSIZE_51(51),

    /**
     * Invalid Spread
     */
    INVALID_SPREAD(52),

    /**
     * Odd Lots Not Allowed When Underlying In Auction
     */
    ODD_LOTS_NOT_ALLOWED_WHEN_UNDERLYING_IN_AUCTION(53),

    /**
     * Not Allowed To Change Subscription
     */
    NOT_ALLOWED_TO_CHANGE_SUBSCRIPTION(54),

    /**
     * Limits Specified Must Be Positive
     */
    LIMITS_SPECIFIED_MUST_BE_POSITIVE(60),

    /**
     * Principal Agency Indicator Is Invalid
     */
    PRINCIPAL_AGENCY_INDICATOR_IS_INVALID(62),

    /**
     * Cannot Suspend An Order 1 Minute Before The End Of Open Order Period
     */
    CANNOT_SUSPEND_AN_ORDER_1_MINUTE_BEFORE_THE_END_OF_OPEN_ORDER_PERIOD(63),

    /**
     * Spreads Not Allowed With Underlying In Auction
     */
    SPREADS_NOT_ALLOWED_WITH_UNDERLYING_IN_AUCTION(64),

    /**
     * Contract Is Suspended
     */
    CONTRACT_IS_SUSPENDED(66),

    /**
     * Dealer Code Is Empty
     */
    DEALER_CODE_IS_EMPTY(67),

    /**
     * Incorrect Price Format
     */
    INCORRECT_PRICE_FORMAT(68),

    /**
     * Strike Cannot Be Loaded
     */
    STRIKE_CANNOT_BE_LOADED(69),

    /**
     * Price Cannot Be Less Than Zero
     */
    PRICE_CANNOT_BE_LESS_THAN_ZERO(70),

    /**
     * Quantity Cannot Be Less Or Equal To Zero
     */
    QUANTITY_CANNOT_BE_LESS_OR_EQUAL_TO_ZERO(71),

    /**
     * Must Be A Master Dealer To Perform This Action
     */
    MUST_BE_A_MASTER_DEALER_TO_PERFORM_THIS_ACTION(72),

    /**
     * Contract Not A Valid Contract
     */
    CONTRACT_NOT_A_VALID_CONTRACT(73),

    /**
     * The Active Order Selected Cannot Be Found
     */
    THE_ACTIVE_ORDER_SELECTED_CANNOT_BE_FOUND(74),

    /**
     * Cannot Reduce An Order 1 Minute Before End Of Open Order Period
     */
    CANNOT_REDUCE_AN_ORDER_1_MINUTE_BEFORE_END_OF_OPEN_ORDER_PERIOD(76),

    /**
     * Cannot Resubmit An Order 1 Minute Before End Of Open Order Period
     */
    CANNOT_RESUBMIT_AN_ORDER_1_MINUTE_BEFORE_END_OF_OPEN_ORDER_PERIOD(77),

    /**
     * Cannot Suspend This Order Until Market Opens
     */
    CANNOT_SUSPEND_THIS_ORDER_UNTIL_MARKET_OPENS(78),

    /**
     * This Order Type Has Not Been Enabled On This Contract
     */
    THIS_ORDER_TYPE_HAS_NOT_BEEN_ENABLED_ON_THIS_CONTRACT(80),

    /**
     * Order Quantity X Is Less Than 1 On Contract X
     */
    ORDER_QUANTITY_X_IS_LESS_THAN_1_ON_CONTRACT_X(81),

    /**
     * Price Cannot Be Less Than Or Equal To 0
     */
    PRICE_CANNOT_BE_LESS_THAN_OR_EQUAL_TO_0(82),

    /**
     * This Order Cannot Be Deleted As It Is Currently Active Please Use Message 8
     */
    THIS_ORDER_CANNOT_BE_DELETED_AS_IT_IS_CURRENTLY_ACTIVE_PLEASE_USE_MESSAGE_8(83),

    /**
     * The From Sequence Cannot Be Larger Than The To Sequence
     */
    THE_FROM_SEQUENCE_CANNOT_BE_LARGER_THAN_THE_TO_SEQUENCE(84),

    /**
     * Order Sequence X Cannot Be Found
     */
    ORDER_SEQUENCE_X_CANNOT_BE_FOUND(87),

    /**
     * Invalid Password Or Incorrect Date
     */
    INVALID_PASSWORD_OR_INCORRECT_DATE(101),

    /**
     * Invalid Old Password
     */
    INVALID_OLD_PASSWORD(103),

    /**
     * Submitted On Screen Limit Invalid
     */
    SUBMITTED_ON_SCREEN_LIMIT_INVALID(104),

    /**
     * Submitted Option Limit Invalid
     */
    SUBMITTED_OPTION_LIMIT_INVALID(105),

    /**
     * Submitted Report Only Limit Invalid
     */
    SUBMITTED_REPORT_ONLY_LIMIT_INVALID(106),

    /**
     * Member Does Not Have Position On This Contract
     */
    MEMBER_DOES_NOT_HAVE_POSITION_ON_THIS_CONTRACT(109),

    /**
     * Can Only Give Notice For Delivery On A Short Position
     */
    CAN_ONLY_GIVE_NOTICE_FOR_DELIVERY_ON_A_SHORT_POSITION(110),

    /**
     * Cannot Give Notice On Certificate Because The Certificate Is Not The Same Instrument As The Delivery Notice
     */
    CANNOT_GIVE_NOTICE_ON_CERTIFICATE_BECAUSE_THE_CERTIFICATE_IS_NOT_THE_SAME_INSTRUMENT_AS_THE_DELIVERY_NOTICE(111),

    /**
     * Number Of Contracts In Notice Exceeds Total Position
     */
    NUMBER_OF_CONTRACTS_IN_NOTICE_EXCEEDS_TOTAL_POSITION(112),

    /**
     * Silo Certificate Number Is Not Within The Valid Range For This Silo
     */
    SILO_CERTIFICATE_NUMBER_IS_NOT_WITHIN_THE_VALID_RANGE_FOR_THIS_SILO(113),

    /**
     * Invalid Multiplication Factor
     */
    INVALID_MULTIPLICATION_FACTOR(114),

    /**
     * Contact Details Error
     */
    CONTACT_DETAILS_ERROR(115),

    /**
     * Market Period Rule Error
     */
    MARKET_PERIOD_RULE_ERROR(117),

    /**
     * You Have No Rights To Perform This Operation
     */
    YOU_HAVE_NO_RIGHTS_TO_PERFORM_THIS_OPERATION(118),

    /**
     * Auction Notifications
     */
    AUCTION_NOTIFICATIONS(119),

    /**
     * Cannot Delete A Certificate Which Is Ready For Delivery Or Delivered
     */
    CANNOT_DELETE_A_CERTIFICATE_WHICH_IS_READY_FOR_DELIVERY_OR_DELIVERED(121),

    /**
     * Generic Exception
     */
    GENERIC_EXCEPTION(1000);

    private static final ErrorNumber[] VALUES = values();

    private final int wire;

    ErrorNumber(int wire) {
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
    public static ErrorNumber get(int wire) {
        for (ErrorNumber value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
