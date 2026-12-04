package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

import java.util.Optional;

/**
 * This is the error number of the associated error message.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum ErrorNumber {

    /**
     * Password Changed Successfully
     */
    PASSWORD_CHANGED_SUCCESSFULLY(100, "Password Changed Successfully"),

    /**
     * Market Announcement
     */
    MARKET_ANNOUNCEMENT(102, "Market Announcement"),

    /**
     * Generic Market Interaction Message
     */
    GENERIC_MARKET_INTERACTION_MESSAGE(108, "Generic Market Interaction Message"),

    /**
     * Successful Client Loaded
     */
    SUCCESSFUL_CLIENT_LOADED(116, "Successful Client Loaded"),

    /**
     * Your Password Expires In X Days
     */
    YOUR_PASSWORD_EXPIRES_IN_X_DAYS(120, "Your Password Expires In X Days"),

    /**
     * Mark To Market Rates Is Ready For Download
     */
    MARK_TO_MARKET_RATES_IS_READY_FOR_DOWNLOAD(123, "Mark To Market Rates Is Ready For Download"),

    /**
     * Daily Rates Is Ready For Download
     */
    DAILY_RATES_IS_READY_FOR_DOWNLOAD(124, "Daily Rates Is Ready For Download"),

    /**
     * The Re Request Service Is Currently Un Available Please Try Again Later
     */
    THE_RE_REQUEST_SERVICE_IS_CURRENTLY_UN_AVAILABLE_PLEASE_TRY_AGAIN_LATER(126, "The Re Request Service Is Currently Un Available Please Try Again Later"),

    /**
     * Early Valuations Are Ready For Download
     */
    EARLY_VALUATIONS_ARE_READY_FOR_DOWNLOAD(127, "Early Valuations Are Ready For Download"),

    /**
     * Order Quantity Below Minimum
     */
    ORDER_QUANTITY_BELOW_MINIMUM_2(2, "Order Quantity Below Minimum"),

    /**
     * Bid On Contract Was Not A Multiple Of The Lotsize
     */
    BID_ON_CONTRACT_WAS_NOT_A_MULTIPLE_OF_THE_LOTSIZE_3(3, "Bid On Contract Was Not A Multiple Of The Lotsize"),

    /**
     * Trading On This Contract Is Only Allowed Between X And X
     */
    TRADING_ON_THIS_CONTRACT_IS_ONLY_ALLOWED_BETWEEN_X_AND_X(7, "Trading On This Contract Is Only Allowed Between X And X"),

    /**
     * Your Bid Initial Margin Exceeds Your Limit
     */
    YOUR_BID_INITIAL_MARGIN_EXCEEDS_YOUR_LIMIT(8, "Your Bid Initial Margin Exceeds Your Limit"),

    /**
     * Invalid Data In Bid Message Number Of Orders Exceeds Limit
     */
    INVALID_DATA_IN_BID_MESSAGE_NUMBER_OF_ORDERS_EXCEEDS_LIMIT(12, "Invalid Data In Bid Message Number Of Orders Exceeds Limit"),

    /**
     * Invalid Data In Bid Message Incorrect Contract Name Or Contract Doesnt Exist
     */
    INVALID_DATA_IN_BID_MESSAGE_INCORRECT_CONTRACT_NAME_OR_CONTRACT_DOESNT_EXIST(13, "Invalid Data In Bid Message Incorrect Contract Name Or Contract Doesnt Exist"),

    /**
     * Could Not Find Index For Contract X
     */
    COULD_NOT_FIND_INDEX_FOR_CONTRACT_X(18, "Could Not Find Index For Contract X"),

    /**
     * Could Not Create Strike
     */
    COULD_NOT_CREATE_STRIKE(19, "Could Not Create Strike"),

    /**
     * Not A Buy Sell Order
     */
    NOT_A_BUY_SELL_ORDER(20, "Not A Buy Sell Order"),

    /**
     * Invalid Order Type
     */
    INVALID_ORDER_TYPE(21, "Invalid Order Type"),

    /**
     * Bid Outside Market Limits
     */
    BID_OUTSIDE_MARKET_LIMITS(22, "Bid Outside Market Limits"),

    /**
     * Member Does Not Exist
     */
    MEMBER_DOES_NOT_EXIST(24, "Member Does Not Exist"),

    /**
     * Order Type Not Allowed
     */
    ORDER_TYPE_NOT_ALLOWED(25, "Order Type Not Allowed"),

    /**
     * Invalid Client Code
     */
    INVALID_CLIENT_CODE(26, "Invalid Client Code"),

    /**
     * Not A Valid Member Code
     */
    NOT_A_VALID_MEMBER_CODE(27, "Not A Valid Member Code"),

    /**
     * Not A Valid Clearing Member Code
     */
    NOT_A_VALID_CLEARING_MEMBER_CODE(28, "Not A Valid Clearing Member Code"),

    /**
     * Invalid Front End Version
     */
    INVALID_FRONT_END_VERSION_29(29, "Invalid Front End Version"),

    /**
     * Invalid Front End Version
     */
    INVALID_FRONT_END_VERSION_30(30, "Invalid Front End Version"),

    /**
     * Dealer Does Not Belong To Member
     */
    DEALER_DOES_NOT_BELONG_TO_MEMBER(31, "Dealer Does Not Belong To Member"),

    /**
     * Cannot Book Deals For Other Members
     */
    CANNOT_BOOK_DEALS_FOR_OTHER_MEMBERS(32, "Cannot Book Deals For Other Members"),

    /**
     * Invalid Principal
     */
    INVALID_PRINCIPAL(33, "Invalid Principal"),

    /**
     * Member Does Not Belong To Clearing Member
     */
    MEMBER_DOES_NOT_BELONG_TO_CLEARING_MEMBER(34, "Member Does Not Belong To Clearing Member"),

    /**
     * Cannot Book Deals For Other Clearing Members
     */
    CANNOT_BOOK_DEALS_FOR_OTHER_CLEARING_MEMBERS(35, "Cannot Book Deals For Other Clearing Members"),

    /**
     * X Is Not A Client Of Member
     */
    X_IS_NOT_A_CLIENT_OF_MEMBER(36, "X Is Not A Client Of Member"),

    /**
     * Invalid Counterparty
     */
    INVALID_COUNTERPARTY(37, "Invalid Counterparty"),

    /**
     * Dealer Not Found
     */
    DEALER_NOT_FOUND(39, "Dealer Not Found"),

    /**
     * Invalid Cancel Flag
     */
    INVALID_CANCEL_FLAG(40, "Invalid Cancel Flag"),

    /**
     * Invalid Reference Number
     */
    INVALID_REFERENCE_NUMBER(41, "Invalid Reference Number"),

    /**
     * Instrument Not Found
     */
    INSTRUMENT_NOT_FOUND(42, "Instrument Not Found"),

    /**
     * Contract Date Not Found
     */
    CONTRACT_DATE_NOT_FOUND(43, "Contract Date Not Found"),

    /**
     * Strike Not Found
     */
    STRIKE_NOT_FOUND(44, "Strike Not Found"),

    /**
     * Dealer Not A Master Dealer
     */
    DEALER_NOT_A_MASTER_DEALER(46, "Dealer Not A Master Dealer"),

    /**
     * Foktok Order Cannot Be Satisfied
     */
    FOKTOK_ORDER_CANNOT_BE_SATISFIED(47, "Foktok Order Cannot Be Satisfied"),

    /**
     * All Or Nothing Not Allowed
     */
    ALL_OR_NOTHING_NOT_ALLOWED(48, "All Or Nothing Not Allowed"),

    /**
     * Trading On This Contract Is Closed
     */
    TRADING_ON_THIS_CONTRACT_IS_CLOSED(49, "Trading On This Contract Is Closed"),

    /**
     * Order Quantity Below Minimum
     */
    ORDER_QUANTITY_BELOW_MINIMUM_50(50, "Order Quantity Below Minimum"),

    /**
     * Bid On Contract Was Not A Multiple Of The Lotsize
     */
    BID_ON_CONTRACT_WAS_NOT_A_MULTIPLE_OF_THE_LOTSIZE_51(51, "Bid On Contract Was Not A Multiple Of The Lotsize"),

    /**
     * Invalid Spread
     */
    INVALID_SPREAD(52, "Invalid Spread"),

    /**
     * Odd Lots Not Allowed When Underlying In Auction
     */
    ODD_LOTS_NOT_ALLOWED_WHEN_UNDERLYING_IN_AUCTION(53, "Odd Lots Not Allowed When Underlying In Auction"),

    /**
     * Not Allowed To Change Subscription
     */
    NOT_ALLOWED_TO_CHANGE_SUBSCRIPTION(54, "Not Allowed To Change Subscription"),

    /**
     * Limits Specified Must Be Positive
     */
    LIMITS_SPECIFIED_MUST_BE_POSITIVE(60, "Limits Specified Must Be Positive"),

    /**
     * Principal Agency Indicator Is Invalid
     */
    PRINCIPAL_AGENCY_INDICATOR_IS_INVALID(62, "Principal Agency Indicator Is Invalid"),

    /**
     * Cannot Suspend An Order 1 Minute Before The End Of Open Order Period
     */
    CANNOT_SUSPEND_AN_ORDER_1_MINUTE_BEFORE_THE_END_OF_OPEN_ORDER_PERIOD(63, "Cannot Suspend An Order 1 Minute Before The End Of Open Order Period"),

    /**
     * Spreads Not Allowed With Underlying In Auction
     */
    SPREADS_NOT_ALLOWED_WITH_UNDERLYING_IN_AUCTION(64, "Spreads Not Allowed With Underlying In Auction"),

    /**
     * Contract Is Suspended
     */
    CONTRACT_IS_SUSPENDED(66, "Contract Is Suspended"),

    /**
     * Dealer Code Is Empty
     */
    DEALER_CODE_IS_EMPTY(67, "Dealer Code Is Empty"),

    /**
     * Incorrect Price Format
     */
    INCORRECT_PRICE_FORMAT(68, "Incorrect Price Format"),

    /**
     * Strike Cannot Be Loaded
     */
    STRIKE_CANNOT_BE_LOADED(69, "Strike Cannot Be Loaded"),

    /**
     * Price Cannot Be Less Than Zero
     */
    PRICE_CANNOT_BE_LESS_THAN_ZERO(70, "Price Cannot Be Less Than Zero"),

    /**
     * Quantity Cannot Be Less Or Equal To Zero
     */
    QUANTITY_CANNOT_BE_LESS_OR_EQUAL_TO_ZERO(71, "Quantity Cannot Be Less Or Equal To Zero"),

    /**
     * Must Be A Master Dealer To Perform This Action
     */
    MUST_BE_A_MASTER_DEALER_TO_PERFORM_THIS_ACTION(72, "Must Be A Master Dealer To Perform This Action"),

    /**
     * Contract Not A Valid Contract
     */
    CONTRACT_NOT_A_VALID_CONTRACT(73, "Contract Not A Valid Contract"),

    /**
     * The Active Order Selected Cannot Be Found
     */
    THE_ACTIVE_ORDER_SELECTED_CANNOT_BE_FOUND(74, "The Active Order Selected Cannot Be Found"),

    /**
     * Cannot Reduce An Order 1 Minute Before End Of Open Order Period
     */
    CANNOT_REDUCE_AN_ORDER_1_MINUTE_BEFORE_END_OF_OPEN_ORDER_PERIOD(76, "Cannot Reduce An Order 1 Minute Before End Of Open Order Period"),

    /**
     * Cannot Resubmit An Order 1 Minute Before End Of Open Order Period
     */
    CANNOT_RESUBMIT_AN_ORDER_1_MINUTE_BEFORE_END_OF_OPEN_ORDER_PERIOD(77, "Cannot Resubmit An Order 1 Minute Before End Of Open Order Period"),

    /**
     * Cannot Suspend This Order Until Market Opens
     */
    CANNOT_SUSPEND_THIS_ORDER_UNTIL_MARKET_OPENS(78, "Cannot Suspend This Order Until Market Opens"),

    /**
     * This Order Type Has Not Been Enabled On This Contract
     */
    THIS_ORDER_TYPE_HAS_NOT_BEEN_ENABLED_ON_THIS_CONTRACT(80, "This Order Type Has Not Been Enabled On This Contract"),

    /**
     * Order Quantity X Is Less Than 1 On Contract X
     */
    ORDER_QUANTITY_X_IS_LESS_THAN_1_ON_CONTRACT_X(81, "Order Quantity X Is Less Than 1 On Contract X"),

    /**
     * Price Cannot Be Less Than Or Equal To 0
     */
    PRICE_CANNOT_BE_LESS_THAN_OR_EQUAL_TO_0(82, "Price Cannot Be Less Than Or Equal To 0"),

    /**
     * This Order Cannot Be Deleted As It Is Currently Active Please Use Message 8
     */
    THIS_ORDER_CANNOT_BE_DELETED_AS_IT_IS_CURRENTLY_ACTIVE_PLEASE_USE_MESSAGE_8(83, "This Order Cannot Be Deleted As It Is Currently Active Please Use Message 8"),

    /**
     * The From Sequence Cannot Be Larger Than The To Sequence
     */
    THE_FROM_SEQUENCE_CANNOT_BE_LARGER_THAN_THE_TO_SEQUENCE(84, "The From Sequence Cannot Be Larger Than The To Sequence"),

    /**
     * Order Sequence X Cannot Be Found
     */
    ORDER_SEQUENCE_X_CANNOT_BE_FOUND(87, "Order Sequence X Cannot Be Found"),

    /**
     * Invalid Password Or Incorrect Date
     */
    INVALID_PASSWORD_OR_INCORRECT_DATE(101, "Invalid Password Or Incorrect Date"),

    /**
     * Invalid Old Password
     */
    INVALID_OLD_PASSWORD(103, "Invalid Old Password"),

    /**
     * Submitted On Screen Limit Invalid
     */
    SUBMITTED_ON_SCREEN_LIMIT_INVALID(104, "Submitted On Screen Limit Invalid"),

    /**
     * Submitted Option Limit Invalid
     */
    SUBMITTED_OPTION_LIMIT_INVALID(105, "Submitted Option Limit Invalid"),

    /**
     * Submitted Report Only Limit Invalid
     */
    SUBMITTED_REPORT_ONLY_LIMIT_INVALID(106, "Submitted Report Only Limit Invalid"),

    /**
     * Member Does Not Have Position On This Contract
     */
    MEMBER_DOES_NOT_HAVE_POSITION_ON_THIS_CONTRACT(109, "Member Does Not Have Position On This Contract"),

    /**
     * Can Only Give Notice For Delivery On A Short Position
     */
    CAN_ONLY_GIVE_NOTICE_FOR_DELIVERY_ON_A_SHORT_POSITION(110, "Can Only Give Notice For Delivery On A Short Position"),

    /**
     * Cannot Give Notice On Certificate Because The Certificate Is Not The Same Instrument As The Delivery Notice
     */
    CANNOT_GIVE_NOTICE_ON_CERTIFICATE_BECAUSE_THE_CERTIFICATE_IS_NOT_THE_SAME_INSTRUMENT_AS_THE_DELIVERY_NOTICE(111, "Cannot Give Notice On Certificate Because The Certificate Is Not The Same Instrument As The Delivery Notice"),

    /**
     * Number Of Contracts In Notice Exceeds Total Position
     */
    NUMBER_OF_CONTRACTS_IN_NOTICE_EXCEEDS_TOTAL_POSITION(112, "Number Of Contracts In Notice Exceeds Total Position"),

    /**
     * Silo Certificate Number Is Not Within The Valid Range For This Silo
     */
    SILO_CERTIFICATE_NUMBER_IS_NOT_WITHIN_THE_VALID_RANGE_FOR_THIS_SILO(113, "Silo Certificate Number Is Not Within The Valid Range For This Silo"),

    /**
     * Invalid Multiplication Factor
     */
    INVALID_MULTIPLICATION_FACTOR(114, "Invalid Multiplication Factor"),

    /**
     * Contact Details Error
     */
    CONTACT_DETAILS_ERROR(115, "Contact Details Error"),

    /**
     * Market Period Rule Error
     */
    MARKET_PERIOD_RULE_ERROR(117, "Market Period Rule Error"),

    /**
     * You Have No Rights To Perform This Operation
     */
    YOU_HAVE_NO_RIGHTS_TO_PERFORM_THIS_OPERATION(118, "You Have No Rights To Perform This Operation"),

    /**
     * Auction Notifications
     */
    AUCTION_NOTIFICATIONS(119, "Auction Notifications"),

    /**
     * Cannot Delete A Certificate Which Is Ready For Delivery Or Delivered
     */
    CANNOT_DELETE_A_CERTIFICATE_WHICH_IS_READY_FOR_DELIVERY_OR_DELIVERED(121, "Cannot Delete A Certificate Which Is Ready For Delivery Or Delivered"),

    /**
     * Generic Exception
     */
    GENERIC_EXCEPTION(1000, "Generic Exception");

    private final int wire;

    private final String description;

    ErrorNumber(int wire, String description) {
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
    public static Optional<ErrorNumber> fromWire(int wire) {
        return switch (wire) {
            case 100 -> Optional.of(PASSWORD_CHANGED_SUCCESSFULLY);
            case 102 -> Optional.of(MARKET_ANNOUNCEMENT);
            case 108 -> Optional.of(GENERIC_MARKET_INTERACTION_MESSAGE);
            case 116 -> Optional.of(SUCCESSFUL_CLIENT_LOADED);
            case 120 -> Optional.of(YOUR_PASSWORD_EXPIRES_IN_X_DAYS);
            case 123 -> Optional.of(MARK_TO_MARKET_RATES_IS_READY_FOR_DOWNLOAD);
            case 124 -> Optional.of(DAILY_RATES_IS_READY_FOR_DOWNLOAD);
            case 126 -> Optional.of(THE_RE_REQUEST_SERVICE_IS_CURRENTLY_UN_AVAILABLE_PLEASE_TRY_AGAIN_LATER);
            case 127 -> Optional.of(EARLY_VALUATIONS_ARE_READY_FOR_DOWNLOAD);
            case 2 -> Optional.of(ORDER_QUANTITY_BELOW_MINIMUM_2);
            case 3 -> Optional.of(BID_ON_CONTRACT_WAS_NOT_A_MULTIPLE_OF_THE_LOTSIZE_3);
            case 7 -> Optional.of(TRADING_ON_THIS_CONTRACT_IS_ONLY_ALLOWED_BETWEEN_X_AND_X);
            case 8 -> Optional.of(YOUR_BID_INITIAL_MARGIN_EXCEEDS_YOUR_LIMIT);
            case 12 -> Optional.of(INVALID_DATA_IN_BID_MESSAGE_NUMBER_OF_ORDERS_EXCEEDS_LIMIT);
            case 13 -> Optional.of(INVALID_DATA_IN_BID_MESSAGE_INCORRECT_CONTRACT_NAME_OR_CONTRACT_DOESNT_EXIST);
            case 18 -> Optional.of(COULD_NOT_FIND_INDEX_FOR_CONTRACT_X);
            case 19 -> Optional.of(COULD_NOT_CREATE_STRIKE);
            case 20 -> Optional.of(NOT_A_BUY_SELL_ORDER);
            case 21 -> Optional.of(INVALID_ORDER_TYPE);
            case 22 -> Optional.of(BID_OUTSIDE_MARKET_LIMITS);
            case 24 -> Optional.of(MEMBER_DOES_NOT_EXIST);
            case 25 -> Optional.of(ORDER_TYPE_NOT_ALLOWED);
            case 26 -> Optional.of(INVALID_CLIENT_CODE);
            case 27 -> Optional.of(NOT_A_VALID_MEMBER_CODE);
            case 28 -> Optional.of(NOT_A_VALID_CLEARING_MEMBER_CODE);
            case 29 -> Optional.of(INVALID_FRONT_END_VERSION_29);
            case 30 -> Optional.of(INVALID_FRONT_END_VERSION_30);
            case 31 -> Optional.of(DEALER_DOES_NOT_BELONG_TO_MEMBER);
            case 32 -> Optional.of(CANNOT_BOOK_DEALS_FOR_OTHER_MEMBERS);
            case 33 -> Optional.of(INVALID_PRINCIPAL);
            case 34 -> Optional.of(MEMBER_DOES_NOT_BELONG_TO_CLEARING_MEMBER);
            case 35 -> Optional.of(CANNOT_BOOK_DEALS_FOR_OTHER_CLEARING_MEMBERS);
            case 36 -> Optional.of(X_IS_NOT_A_CLIENT_OF_MEMBER);
            case 37 -> Optional.of(INVALID_COUNTERPARTY);
            case 39 -> Optional.of(DEALER_NOT_FOUND);
            case 40 -> Optional.of(INVALID_CANCEL_FLAG);
            case 41 -> Optional.of(INVALID_REFERENCE_NUMBER);
            case 42 -> Optional.of(INSTRUMENT_NOT_FOUND);
            case 43 -> Optional.of(CONTRACT_DATE_NOT_FOUND);
            case 44 -> Optional.of(STRIKE_NOT_FOUND);
            case 46 -> Optional.of(DEALER_NOT_A_MASTER_DEALER);
            case 47 -> Optional.of(FOKTOK_ORDER_CANNOT_BE_SATISFIED);
            case 48 -> Optional.of(ALL_OR_NOTHING_NOT_ALLOWED);
            case 49 -> Optional.of(TRADING_ON_THIS_CONTRACT_IS_CLOSED);
            case 50 -> Optional.of(ORDER_QUANTITY_BELOW_MINIMUM_50);
            case 51 -> Optional.of(BID_ON_CONTRACT_WAS_NOT_A_MULTIPLE_OF_THE_LOTSIZE_51);
            case 52 -> Optional.of(INVALID_SPREAD);
            case 53 -> Optional.of(ODD_LOTS_NOT_ALLOWED_WHEN_UNDERLYING_IN_AUCTION);
            case 54 -> Optional.of(NOT_ALLOWED_TO_CHANGE_SUBSCRIPTION);
            case 60 -> Optional.of(LIMITS_SPECIFIED_MUST_BE_POSITIVE);
            case 62 -> Optional.of(PRINCIPAL_AGENCY_INDICATOR_IS_INVALID);
            case 63 -> Optional.of(CANNOT_SUSPEND_AN_ORDER_1_MINUTE_BEFORE_THE_END_OF_OPEN_ORDER_PERIOD);
            case 64 -> Optional.of(SPREADS_NOT_ALLOWED_WITH_UNDERLYING_IN_AUCTION);
            case 66 -> Optional.of(CONTRACT_IS_SUSPENDED);
            case 67 -> Optional.of(DEALER_CODE_IS_EMPTY);
            case 68 -> Optional.of(INCORRECT_PRICE_FORMAT);
            case 69 -> Optional.of(STRIKE_CANNOT_BE_LOADED);
            case 70 -> Optional.of(PRICE_CANNOT_BE_LESS_THAN_ZERO);
            case 71 -> Optional.of(QUANTITY_CANNOT_BE_LESS_OR_EQUAL_TO_ZERO);
            case 72 -> Optional.of(MUST_BE_A_MASTER_DEALER_TO_PERFORM_THIS_ACTION);
            case 73 -> Optional.of(CONTRACT_NOT_A_VALID_CONTRACT);
            case 74 -> Optional.of(THE_ACTIVE_ORDER_SELECTED_CANNOT_BE_FOUND);
            case 76 -> Optional.of(CANNOT_REDUCE_AN_ORDER_1_MINUTE_BEFORE_END_OF_OPEN_ORDER_PERIOD);
            case 77 -> Optional.of(CANNOT_RESUBMIT_AN_ORDER_1_MINUTE_BEFORE_END_OF_OPEN_ORDER_PERIOD);
            case 78 -> Optional.of(CANNOT_SUSPEND_THIS_ORDER_UNTIL_MARKET_OPENS);
            case 80 -> Optional.of(THIS_ORDER_TYPE_HAS_NOT_BEEN_ENABLED_ON_THIS_CONTRACT);
            case 81 -> Optional.of(ORDER_QUANTITY_X_IS_LESS_THAN_1_ON_CONTRACT_X);
            case 82 -> Optional.of(PRICE_CANNOT_BE_LESS_THAN_OR_EQUAL_TO_0);
            case 83 -> Optional.of(THIS_ORDER_CANNOT_BE_DELETED_AS_IT_IS_CURRENTLY_ACTIVE_PLEASE_USE_MESSAGE_8);
            case 84 -> Optional.of(THE_FROM_SEQUENCE_CANNOT_BE_LARGER_THAN_THE_TO_SEQUENCE);
            case 87 -> Optional.of(ORDER_SEQUENCE_X_CANNOT_BE_FOUND);
            case 101 -> Optional.of(INVALID_PASSWORD_OR_INCORRECT_DATE);
            case 103 -> Optional.of(INVALID_OLD_PASSWORD);
            case 104 -> Optional.of(SUBMITTED_ON_SCREEN_LIMIT_INVALID);
            case 105 -> Optional.of(SUBMITTED_OPTION_LIMIT_INVALID);
            case 106 -> Optional.of(SUBMITTED_REPORT_ONLY_LIMIT_INVALID);
            case 109 -> Optional.of(MEMBER_DOES_NOT_HAVE_POSITION_ON_THIS_CONTRACT);
            case 110 -> Optional.of(CAN_ONLY_GIVE_NOTICE_FOR_DELIVERY_ON_A_SHORT_POSITION);
            case 111 -> Optional.of(CANNOT_GIVE_NOTICE_ON_CERTIFICATE_BECAUSE_THE_CERTIFICATE_IS_NOT_THE_SAME_INSTRUMENT_AS_THE_DELIVERY_NOTICE);
            case 112 -> Optional.of(NUMBER_OF_CONTRACTS_IN_NOTICE_EXCEEDS_TOTAL_POSITION);
            case 113 -> Optional.of(SILO_CERTIFICATE_NUMBER_IS_NOT_WITHIN_THE_VALID_RANGE_FOR_THIS_SILO);
            case 114 -> Optional.of(INVALID_MULTIPLICATION_FACTOR);
            case 115 -> Optional.of(CONTACT_DETAILS_ERROR);
            case 117 -> Optional.of(MARKET_PERIOD_RULE_ERROR);
            case 118 -> Optional.of(YOU_HAVE_NO_RIGHTS_TO_PERFORM_THIS_OPERATION);
            case 119 -> Optional.of(AUCTION_NOTIFICATIONS);
            case 121 -> Optional.of(CANNOT_DELETE_A_CERTIFICATE_WHICH_IS_READY_FOR_DELIVERY_OR_DELIVERED);
            case 1000 -> Optional.of(GENERIC_EXCEPTION);
            default -> Optional.empty();
        };
    }
}
