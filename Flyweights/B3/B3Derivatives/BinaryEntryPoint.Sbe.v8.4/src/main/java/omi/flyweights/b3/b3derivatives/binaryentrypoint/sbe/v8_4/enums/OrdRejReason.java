package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums;

/**
 * ordRejReason
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum OrdRejReason {

    /**
     * Unable To Send Fix From Volatility Update Message
     */
    UNABLE_TO_SEND_FIX_FROM_VOLATILITYUPDATE_MESSAGE(0x38CL),

    /**
     * Orders May Not Be Entered While The Market Is Closedpaused
     */
    ORDERS_MAY_NOT_BE_ENTERED_WHILE_THE_MARKET_IS_CLOSEDPAUSED(0x3EBL),

    /**
     * Fix Field Missing Or Incorrect
     */
    FIX_FIELD_MISSING_OR_INCORRECT(0x3EFL),

    /**
     * Required Field Missing
     */
    REQUIRED_FIELD_MISSING(0x3F2L),

    /**
     * Fix Field Incorrect
     */
    FIX_FIELD_INCORRECT(0x3F3L),

    /**
     * Price Must Be Greater Than Zero
     */
    PRICE_MUST_BE_GREATER_THAN_ZERO(0x3F4L),

    /**
     * Invalid Order Qualifier
     */
    INVALID_ORDER_QUALIFIER(0x3F5L),

    /**
     * User Not Authorized To Trade
     */
    USER_NOT_AUTHORIZED_TO_TRADE(0x3F6L),

    /**
     * Required Field Missing Stop Orders Cannot Be Iocfak
     */
    REQUIRED_FIELD_MISSING_STOP_ORDERS_CANNOT_BE_IOCFAK(0x3F8L),

    /**
     * Required Field Missing Display Quantity Orders Cannot Be Iocfok
     */
    REQUIRED_FIELD_MISSING_DISPLAY_QUANTITY_ORDERS_CANNOT_BE_IOCFOK(0x3F9L),

    /**
     * Required Field Missing Stop Orders Cannot Be Iocfok
     */
    REQUIRED_FIELD_MISSING_STOP_ORDERS_CANNOT_BE_IOCFOK(0x3FAL),

    /**
     * Market Price Orders Not Supported By Opposite Limit
     */
    MARKET_PRICE_ORDERS_NOT_SUPPORTED_BY_OPPOSITE_LIMIT(0x7DDL),

    /**
     * Order Gtd Expire Date Is Before The Current Or Next If Not Currently In A Session Trading Session End Date
     */
    ORDER_GTD_EXPIRE_DATE_IS_BEFORE_THE_CURRENT_OR_NEXT_IF_NOT_CURRENTLY_IN_A_SESSION_TRADING_SESSION_END_DATE(0x7E3L),

    /**
     * Cannot Modify Order Because Order Does Not Exist
     */
    CANNOT_MODIFY_ORDER_BECAUSE_ORDER_DOES_NOT_EXIST(0x7FDL),

    /**
     * Disclosed Quantity Cannot Be Greater Than Total Or Remaining Quantity
     */
    DISCLOSED_QUANTITY_CANNOT_BE_GREATER_THAN_TOTAL_OR_REMAINING_QUANTITY(0x7FEL),

    /**
     * Order Contract Is Unknown
     */
    ORDER_CONTRACT_IS_UNKNOWN(0x7FFL),

    /**
     * The Order Was Submitted With A Different Sender Comp Id Than The Requesting Cancel
     */
    THE_ORDER_WAS_SUBMITTED_WITH_A_DIFFERENT_SENDERCOMPID_THAN_THE_REQUESTING_CANCEL(0x800L),

    /**
     * The Order Was Submitted With A Different Cl Order Id Than The Correlation Cl Order Id Of The Requesting Cancel
     */
    THE_ORDER_WAS_SUBMITTED_WITH_A_DIFFERENT_CLORDERID_THAN_THE_CORRELATIONCLORDERID_OF_THE_REQUESTING_CANCEL(0x801L),

    /**
     * The Order Was Submitted With A Different Cl Order Id Than The Original Cl Order Id Of The Requesting Cancel
     */
    THE_ORDER_WAS_SUBMITTED_WITH_A_DIFFERENT_CLORDERID_THAN_THE_ORIGINALCLORDERID_OF_THE_REQUESTING_CANCEL(0x802L),

    /**
     * The Order Was Submitted With A Different Side Than The Requesting Cancel
     */
    THE_ORDER_WAS_SUBMITTED_WITH_A_DIFFERENT_SIDE_THAN_THE_REQUESTING_CANCEL(0x803L),

    /**
     * The Order Was Submitted With A Different Group Tag 55 Than The Requesting Cancel
     */
    THE_ORDER_WAS_SUBMITTED_WITH_A_DIFFERENT_GROUP_TAG_55_THAN_THE_REQUESTING_CANCEL(0x804L),

    /**
     * The Order Was Submitted With A Different Security Type Than The Requesting Cancel
     */
    THE_ORDER_WAS_SUBMITTED_WITH_A_DIFFERENT_SECURITY_TYPE_THAN_THE_REQUESTING_CANCEL(0x805L),

    /**
     * The Order Was Submitted With A Different Account Than The Requesting Cancel
     */
    THE_ORDER_WAS_SUBMITTED_WITH_A_DIFFERENT_ACCOUNT_THAN_THE_REQUESTING_CANCEL(0x806L),

    /**
     * The Order Was Submitted With A Different Quantity Than The Requesting Cancel
     */
    THE_ORDER_WAS_SUBMITTED_WITH_A_DIFFERENT_QUANTITY_THAN_THE_REQUESTING_CANCEL(0x807L),

    /**
     * The Order Was Submitted With A Different Trader Id Than The Requesting Cancel
     */
    THE_ORDER_WAS_SUBMITTED_WITH_A_DIFFERENT_TRADERID_THAN_THE_REQUESTING_CANCEL(0x808L),

    /**
     * Attempt To Cancel An Order With A Different Firm Id Than The Original Order
     */
    ATTEMPT_TO_CANCEL_AN_ORDER_WITH_A_DIFFERENT_FIRMID_THAN_THE_ORIGINAL_ORDER(0x809L),

    /**
     * Attempt To Cancel An Order With A Different Sender Location Id Than The Original Order
     */
    ATTEMPT_TO_CANCEL_AN_ORDER_WITH_A_DIFFERENT_SENDERLOCATIONID_THAN_THE_ORIGINAL_ORDER(0x80AL),

    /**
     * Stop Price Maxi Mini Must Be Smaller Than Or Equal To Trigger Price
     */
    STOP_PRICE_MAXIMINI_MUST_BE_SMALLER_THAN_OR_EQUAL_TO_TRIGGER_PRICE(0x80BL),

    /**
     * Sell Order Stop Price Must Be Below Last Trade Price
     */
    SELL_ORDER_STOP_PRICE_MUST_BE_BELOW_LAST_TRADE_PRICE(0x80CL),

    /**
     * Buy Order Stop Price Must Be Above Last Trade Price
     */
    BUY_ORDER_STOP_PRICE_MUST_BE_ABOVE_LAST_TRADE_PRICE(0x80DL),

    /**
     * The Modify Was Submitted On A Different Product Than The Original Order
     */
    THE_MODIFY_WAS_SUBMITTED_ON_A_DIFFERENT_PRODUCT_THAN_THE_ORIGINAL_ORDER(0x834L),

    /**
     * Attempt To Modify An Order With A Different In Flight Fill Mitigation Status Than First Modification
     */
    ATTEMPT_TO_MODIFY_AN_ORDER_WITH_A_DIFFERENT_INFLIGHTFILL_MITIGATION_STATUS_THAN_FIRST_MODIFICATION(0x835L),

    /**
     * Attempt To Modify An Order With A Different Sender Comp Id Than The Original Order
     */
    ATTEMPT_TO_MODIFY_AN_ORDER_WITH_A_DIFFERENT_SENDERCOMPID_THAN_THE_ORIGINAL_ORDER(0x836L),

    /**
     * Attempt To Modify An Order With A Different Trader Id Than The Original Order
     */
    ATTEMPT_TO_MODIFY_AN_ORDER_WITH_A_DIFFERENT_TRADERID_THAN_THE_ORIGINAL_ORDER(0x837L),

    /**
     * Attempt To Modify An Order With A Different Account Id Than The Original Order
     */
    ATTEMPT_TO_MODIFY_AN_ORDER_WITH_A_DIFFERENT_ACCOUNTID_THAN_THE_ORIGINAL_ORDER(0x838L),

    /**
     * Attempt To Modify An Order With A Different Firm Id Than The Original Order
     */
    ATTEMPT_TO_MODIFY_AN_ORDER_WITH_A_DIFFERENT_FIRMID_THAN_THE_ORIGINAL_ORDER(0x839L),

    /**
     * Attempt To Modify An Order With A Different Sender Location Id Than The Original Order
     */
    ATTEMPT_TO_MODIFY_AN_ORDER_WITH_A_DIFFERENT_SENDERLOCATIONID_THAN_THE_ORIGINAL_ORDER(0x83AL),

    /**
     * Disclosed Quantity Is Not Allowed
     */
    DISCLOSED_QUANTITY_IS_NOT_ALLOWED(0x83BL),

    /**
     * Account Or Give Up Firm Required For Dma Customers
     */
    ACCOUNT_OR_GIVE_UP_FIRM_REQUIRED_FOR_DMA_CUSTOMERS(0x83CL),

    /**
     * Disclosed Qty Cannot Be Less Than Disclosed Qty Min
     */
    DISCLOSED_QTY_CANNOT_BE_LESS_THAN_DISCLOSED_QTY_MIN(0x83DL),

    /**
     * Acct Type 38 Not Valid For Tag 581 For Dma Customers
     */
    ACCT_TYPE_38_NOT_VALID_FOR_TAG_581_FOR_DMA_CUSTOMERS(0x83EL),

    /**
     * Give Up Not Valid For Fx Spot Contract
     */
    GIVE_UP_NOT_VALID_FOR_FX_SPOT_CONTRACT(0x83FL),

    /**
     * Visibility Permission Not Granted For Executing Trader Entering Trader
     */
    VISIBILITY_PERMISSION_NOT_GRANTED_FOR_EXECUTING_TRADERENTERING_TRADER(0x840L),

    /**
     * Executing Trader Doesnt Have Access To Product Group
     */
    EXECUTING_TRADER_DOESNT_HAVE_ACCESS_TO_PRODUCT_GROUP(0x841L),

    /**
     * Attempt To Modify Market Order To Some Other Type
     */
    ATTEMPT_TO_MODIFY_MARKET_ORDER_TO_SOME_OTHER_TYPE(0x842L),

    /**
     * Order Quantity Is Outside Of The Allowable Range
     */
    ORDER_QUANTITY_IS_OUTSIDE_OF_THE_ALLOWABLE_RANGE(0x843L),

    /**
     * Account Is Mandatory For Fx Spot
     */
    ACCOUNT_IS_MANDATORY_FOR_FX_SPOT(0x844L),

    /**
     * Order On Behalf By Dma Customer Is Not Allowed
     */
    ORDER_ON_BEHALF_BY_DMA_CUSTOMER_IS_NOT_ALLOWED(0x845L),

    /**
     * Attempt To Modify An Order With A Different Account Type Than The Original Order
     */
    ATTEMPT_TO_MODIFY_AN_ORDER_WITH_A_DIFFERENT_ACCOUNTTYPE_THAN_THE_ORIGINAL_ORDER(0x846L),

    /**
     * Account Or Give Up Firm Required For Equities
     */
    ACCOUNT_OR_GIVE_UP_FIRM_REQUIRED_FOR_EQUITIES(0x84BL),

    /**
     * Order Type Not Permitted While The Market Is In Pre Open
     */
    ORDER_TYPE_NOT_PERMITTED_WHILE_THE_MARKET_IS_IN_PRE_OPEN(0x852L),

    /**
     * Order Price Is Outside Limits
     */
    ORDER_PRICE_IS_OUTSIDE_LIMITS(0x859L),

    /**
     * Qty Is Not Multiple Of Round Lot
     */
    QTY_IS_NOT_MULTIPLE_OF_ROUND_LOT(0x85AL),

    /**
     * Qty Is Greater Or Equal Than Maximum Trade Volume
     */
    QTY_IS_GREATER_OR_EQUAL_THAN_MAXIMUM_TRADE_VOLUME(0x85BL),

    /**
     * Order Price Is Outside Bands
     */
    ORDER_PRICE_IS_OUTSIDE_BANDS(0x883L),

    /**
     * Order Price Is Outside Auction Bands
     */
    ORDER_PRICE_IS_OUTSIDE_AUCTION_BANDS(0x884L),

    /**
     * Trade Outside Of Short Term Volatility Bands
     */
    TRADE_OUTSIDE_OF_SHORT_TERM_VOLATILITY_BANDS(0x885L),

    /**
     * All Legs Must Have Same Lot Types
     */
    ALL_LEGS_MUST_HAVE_SAME_LOT_TYPES(0x886L),

    /**
     * All Legs Must Have Same Tick Increment
     */
    ALL_LEGS_MUST_HAVE_SAME_TICK_INCREMENT(0x887L),

    /**
     * All Legs Must Have Same Step Of Quotation
     */
    ALL_LEGS_MUST_HAVE_SAME_STEP_OF_QUOTATION(0x888L),

    /**
     * Trade Price Is Outside Of Static Limits
     */
    TRADE_PRICE_IS_OUTSIDE_OF_STATIC_LIMITS(0x889L),

    /**
     * Cod Not Supported For Gtc Gtd Orders
     */
    COD_NOT_SUPPORTED_FOR_GTC_GTD_ORDERS(0x88AL),

    /**
     * Order Not Bookable At This Time
     */
    ORDER_NOT_BOOKABLE_AT_THIS_TIME(0x88BL),

    /**
     * Minimum Quantity Was Not Filled
     */
    MINIMUM_QUANTITY_WAS_NOT_FILLED(0x88CL),

    /**
     * Order Attributes Not Allowed To Trip An Auction
     */
    ORDER_ATTRIBUTES_NOT_ALLOWED_TO_TRIP_AN_AUCTION(0x88DL),

    /**
     * Order Type Not Permitted For Group
     */
    ORDER_TYPE_NOT_PERMITTED_FOR_GROUP(0x907L),

    /**
     * Instrument Has An Request For Cross In Progress
     */
    INSTRUMENT_HAS_AN_REQUEST_FOR_CROSS_IN_PROGRESS(0x9C4L),

    /**
     * Order Quantity Too Low
     */
    ORDER_QUANTITY_TOO_LOW(0x9C5L),

    /**
     * Cross Type Ineligible For Instrument
     */
    CROSSTYPE_INELIGIBLE_FOR_INSTRUMENT(0x9C6L),

    /**
     * Rfq For Cross Is Not Allowed Since Contract Is Not Rfq For Cross Eligible
     */
    RFQ_FOR_CROSS_IS_NOT_ALLOWED_SINCE_CONTRACT_IS_NOT_RFQ_FOR_CROSS_ELIGIBLE(0x9C7L),

    /**
     * Dma Cross Order Not Allowed
     */
    DMA_CROSSORDER_NOT_ALLOWED(0x9C8L),

    /**
     * Cross Order Rejected Due To Auction Trigger Validation
     */
    CROSS_ORDER_REJECTED_DUE_TO_AUCTION_TRIGGER_VALIDATION(0x9C9L),

    /**
     * Trade On Behalf Rejected
     */
    TRADE_ON_BEHALF_REJECTED(0x9CAL),

    /**
     * Market Maker Protection In Effect For User Xxxxxxxx And Group Xxxxxx
     */
    MARKET_MAKER_PROTECTION_IN_EFFECT_FOR_USER_XXXXXXXX_AND_GROUP_XXXXXX(0xA28L),

    /**
     * Rfq Rejected Instrumentexchange Not Tradable
     */
    RFQ_REJECTED_INSTRUMENTEXCHANGE_NOT_TRADABLE(0xBB8L),

    /**
     * Rfq Rejected Instrumentexchange Not Known
     */
    RFQ_REJECTED_INSTRUMENTEXCHANGE_NOT_KNOWN(0xBB9L),

    /**
     * Error Creating Contract
     */
    ERROR_CREATING_CONTRACT(0xBBAL),

    /**
     * Business Reject Other
     */
    BUSINESS_REJECT_OTHER(0xBC2L),

    /**
     * Business Reject Unknown Id
     */
    BUSINESS_REJECT_UNKNOWN_ID(0xBC3L),

    /**
     * Business Reject Unknown Security
     */
    BUSINESS_REJECT_UNKNOWN_SECURITY(0xBC4L),

    /**
     * Business Reject Unsupported Message Type
     */
    BUSINESS_REJECT_UNSUPPORTED_MESSAGE_TYPE(0xBC5L),

    /**
     * Business Reject Application Not Available
     */
    BUSINESS_REJECT_APPLICATION_NOT_AVAILABLE(0xBC6L),

    /**
     * Business Reject Required Field Missing
     */
    BUSINESS_REJECT_REQUIRED_FIELD_MISSING(0xBC7L),

    /**
     * Contract Claims To Be A Spread But Is Missing One Or More Legs
     */
    CONTRACT_CLAIMS_TO_BE_A_SPREAD_BUT_IS_MISSING_ONE_OR_MORE_LEGS(0xBC8L),

    /**
     * Fix Field Length Exceeds Max Length
     */
    FIX_FIELD_LENGTH_EXCEEDS_MAX_LENGTH(0xBC9L),

    /**
     * Special Auction Permissions Order Entry Not Allowed
     */
    SPECIAL_AUCTION_PERMISSIONS_ORDER_ENTRY_NOT_ALLOWED(0xBCCL),

    /**
     * Engine Did Not Respond To Fas Request
     */
    ENGINE_DID_NOT_RESPOND_TO_FAS_REQUEST(0xFA0L),

    /**
     * Termo Message Rejected Unknown Instrument
     */
    TERMO_MESSAGE_REJECTED_UNKNOWN_INSTRUMENT(0x1771L),

    /**
     * Termo Message Rejected Exchange Security Closed
     */
    TERMO_MESSAGE_REJECTED_EXCHANGE_SECURITY_CLOSED(0x1772L),

    /**
     * Termo Rejected Instrumentexchange Not Tradable
     */
    TERMO_REJECTED_INSTRUMENTEXCHANGE_NOT_TRADABLE(0x1773L),

    /**
     * Termo Message Rejected Limits Exceeded
     */
    TERMO_MESSAGE_REJECTED_LIMITS_EXCEEDED(0x1774L),

    /**
     * Termo Message Rejected Too Late To Enter
     */
    TERMO_MESSAGE_REJECTED_TOO_LATE_TO_ENTER(0x1775L),

    /**
     * Termo Message Rejected Unknown Termo Quote
     */
    TERMO_MESSAGE_REJECTED_UNKNOWN_TERMO_QUOTE(0x1776L),

    /**
     * Termo Message Rejected Duplicate Termo Quote
     */
    TERMO_MESSAGE_REJECTED_DUPLICATE_TERMO_QUOTE(0x1777L),

    /**
     * Termo Message Rejected Invalid Bidask Spread
     */
    TERMO_MESSAGE_REJECTED_INVALID_BIDASK_SPREAD(0x1778L),

    /**
     * Termo Message Rejected Invalid Price
     */
    TERMO_MESSAGE_REJECTED_INVALID_PRICE(0x1779L),

    /**
     * Termo Message Rejected Not Authorized To Termo Quote This Instrument
     */
    TERMO_MESSAGE_REJECTED_NOT_AUTHORIZED_TO_TERMO_QUOTE_THIS_INSTRUMENT(0x177AL),

    /**
     * Termo Message Rejected Pass
     */
    TERMO_MESSAGE_REJECTED_PASS(0x177BL),

    /**
     * Fix Field Incorrect
     */
    FIX_FIELD_INCORRECT_006012(0x177CL),

    /**
     * Not A Valid Termo Instrument
     */
    NOT_A_VALID_TERMO_INSTRUMENT(0x177DL),

    /**
     * Values Dont Match With The Original Request
     */
    VALUES_DONT_MATCH_WITH_THE_ORIGINAL_REQUEST(0x177EL),

    /**
     * Current Termo Request Status Does Not Allow Rejection
     */
    CURRENT_TERMO_REQUEST_STATUS_DOES_NOT_ALLOW_REJECTION(0x177FL),

    /**
     * Current Termo Request Status Does Not Allow Acceptance
     */
    CURRENT_TERMO_REQUEST_STATUS_DOES_NOT_ALLOW_ACCEPTANCE(0x1780L),

    /**
     * Wrong Type Of Order Book For Termo
     */
    WRONG_TYPE_OF_ORDER_BOOK_FOR_TERMO(0x1781L),

    /**
     * Wrong Type Of Request For Termo
     */
    WRONG_TYPE_OF_REQUEST_FOR_TERMO(0x1782L),

    /**
     * Days To Settlement Must Be Between 16 And 999
     */
    DAYS_TO_SETTLEMENT_MUST_BE_BETWEEN_16_AND_999(0x1783L),

    /**
     * Days To Settlement Must Be Between 16 And 90
     */
    DAYS_TO_SETTLEMENT_MUST_BE_BETWEEN_16_AND_90(0x1784L),

    /**
     * Instrument Not Allowed To This Market
     */
    INSTRUMENT_NOT_ALLOWED_TO_THIS_MARKET(0x1785L),

    /**
     * Instrument Not Allowed To This Market
     */
    INSTRUMENT_NOT_ALLOWED_TO_THIS_MARKET_006022(0x1786L),

    /**
     * Termo Price Should Be Greater Than Zero
     */
    TERMO_PRICE_SHOULD_BE_GREATER_THAN_ZERO(0x1787L),

    /**
     * Termo Messages Should Not Be Entered When Market Is Paused
     */
    TERMO_MESSAGES_SHOULD_NOT_BE_ENTERED_WHEN_MARKET_IS_PAUSED(0x1788L),

    /**
     * Termo Messages Should Not Be Entered When Market Is Pre Open
     */
    TERMO_MESSAGES_SHOULD_NOT_BE_ENTERED_WHEN_MARKET_IS_PRE_OPEN(0x1789L),

    /**
     * Termo Messages Should Not Be Entered When Market Is Pcp
     */
    TERMO_MESSAGES_SHOULD_NOT_BE_ENTERED_WHEN_MARKET_IS_PCP(0x178AL),

    /**
     * Termo Messages Should Not Be Entered When Market Is No Cancel
     */
    TERMO_MESSAGES_SHOULD_NOT_BE_ENTERED_WHEN_MARKET_IS_NO_CANCEL(0x178BL),

    /**
     * Termo Messages Should Not Be Entered When Market Is Reserved
     */
    TERMO_MESSAGES_SHOULD_NOT_BE_ENTERED_WHEN_MARKET_IS_RESERVED(0x178CL),

    /**
     * Termo Messages Should Not Be Entered When Market Is Forbidden
     */
    TERMO_MESSAGES_SHOULD_NOT_BE_ENTERED_WHEN_MARKET_IS_FORBIDDEN(0x178DL),

    /**
     * Termo Messages Should Not Be Entered When Market Is Pre Close
     */
    TERMO_MESSAGES_SHOULD_NOT_BE_ENTERED_WHEN_MARKET_IS_PRE_CLOSE(0x178EL),

    /**
     * Termo Messages Should Not Be Entered When Market Is Pre Open
     */
    TERMO_MESSAGES_SHOULD_NOT_BE_ENTERED_WHEN_MARKET_IS_PRE_OPEN_006031(0x178FL),

    /**
     * Not A Valid Termo Underlying Instrument
     */
    NOT_A_VALID_TERMO_UNDERLYING_INSTRUMENT(0x1790L),

    /**
     * Received A Null Admin Operation
     */
    RECEIVED_A_NULL_ADMINOPERATION(0x1791L),

    /**
     * First Trade Of Day For Underlying Termo Instrument
     */
    FIRST_TRADE_OF_DAY_FOR_UNDERLYING_TERMO_INSTRUMENT(0x1792L),

    /**
     * Termo Messages Should Not Be Entered When Market Is In Final Closing Call
     */
    TERMO_MESSAGES_SHOULD_NOT_BE_ENTERED_WHEN_MARKET_IS_IN_FINAL_CLOSING_CALL(0x1793L),

    /**
     * Invalid Cash Trade In Tvr
     */
    INVALID_CASH_TRADE_IN_TVR(0x1794L),

    /**
     * Only Buy Entry Request For Tvr Is Accepted
     */
    ONLY_BUY_ENTRY_REQUEST_FOR_TVR_IS_ACCEPTED(0x1795L),

    /**
     * There Is No Bid And Ask For Underlying Contract
     */
    THERE_IS_NO_BID_AND_ASK_FOR_UNDERLYING_CONTRACT(0x1796L),

    /**
     * Invalid Price
     */
    INVALID_PRICE(0x1797L),

    /**
     * Invalid Cash Trade In Tvr
     */
    INVALID_CASH_TRADE_IN_TVR_006040(0x1798L),

    /**
     * Invalid Cash Trade In Tvr
     */
    INVALID_CASH_TRADE_IN_TVR_006041(0x1799L),

    /**
     * Invalid Cash Trade In Tvr
     */
    INVALID_CASH_TRADE_IN_TVR_006042(0x179AL),

    /**
     * Invalid Cash Trade In Tvr
     */
    INVALID_CASH_TRADE_IN_TVR_006043(0x179BL),

    /**
     * Invalid Cash Trade In Tvr
     */
    INVALID_CASH_TRADE_IN_TVR_006044(0x179CL),

    /**
     * Order Rejected
     */
    ORDER_REJECTED(0x1B58L),

    /**
     * Fok Order Unmatchable In Market
     */
    FOK_ORDER_UNMATCHABLE_IN_MARKET(0x1B59L),

    /**
     * Orders May Not Be Entered While The Market Is Closed
     */
    ORDERS_MAY_NOT_BE_ENTERED_WHILE_THE_MARKET_IS_CLOSED(0x1B5AL),

    /**
     * Order Contract Is Unknown
     */
    ORDER_CONTRACT_IS_UNKNOWN_007005(0x1B5DL),

    /**
     * No Partial Match Found For This Fak Order
     */
    NO_PARTIAL_MATCH_FOUND_FOR_THIS_FAK_ORDER(0x1B5EL),

    /**
     * Maximum Quantity Depth For Any One Price Group Max May Not Exceed Integer Max Value
     */
    MAXIMUM_QUANTITY_DEPTH_FOR_ANY_ONE_PRICE_GROUP_MAX_MAY_NOT_EXCEED_INTEGERMAX_VALUE(0x1B60L),

    /**
     * Contract For This Order Contract Is Past Expiration Date And May No Longer Be Traded
     */
    CONTRACT_FOR_THIS_ORDER_CONTRACT_IS_PAST_EXPIRATION_DATE_AND_MAY_NO_LONGER_BE_TRADED(0x1B61L),

    /**
     * Invalid Spread Price
     */
    INVALID_SPREAD_PRICE(0x1B62L),

    /**
     * Maximum Number Of Working Orders For This Contract Has Been Exceeded
     */
    MAXIMUM_NUMBER_OF_WORKING_ORDERS_FOR_THIS_CONTRACT_HAS_BEEN_EXCEEDED(0x1B63L),

    /**
     * Order Would Overwrite Existing Order On Book
     */
    ORDER_WOULD_OVERWRITE_EXISTING_ORDER_ON_BOOK(0x1B64L),

    /**
     * Order Group Does Not Match Group Of Contract
     */
    ORDER_GROUP_DOES_NOT_MATCH_GROUP_OF_CONTRACT(0x1B65L),

    /**
     * Order Security Type Does Not Match Security Type Of Contract
     */
    ORDER_SECURITY_TYPE_DOES_NOT_MATCH_SECURITY_TYPE_OF_CONTRACT(0x1B66L),

    /**
     * Order Modify Has Different Side Than Existing Order
     */
    ORDER_MODIFY_HAS_DIFFERENT_SIDE_THAN_EXISTING_ORDER(0x1B67L),

    /**
     * Contract Is Not Eligible For Electronic Matching
     */
    CONTRACT_IS_NOT_ELIGIBLE_FOR_ELECTRONIC_MATCHING(0x1B69L),

    /**
     * Order Contract Is Not Gtc Or Gtd Eligible
     */
    ORDER_CONTRACT_IS_NOT_GTC_OR_GTD_ELIGIBLE(0x1B6AL),

    /**
     * No Trading Calendar Found On Or After Order Gtd Expire Date
     */
    NO_TRADING_CALENDAR_FOUND_ON_OR_AFTER_ORDER_GTD_EXPIRE_DATE(0x1B6CL),

    /**
     * Tag Expire Date 432 Beyond Instrument Expiration
     */
    TAG_EXPIREDATE_432_BEYOND_INSTRUMENT_EXPIRATION(0x1B6DL),

    /**
     * Tag Expire Date 432 Beyond Uds Combo Earliest Leg Expiration
     */
    TAG_EXPIREDATE_432_BEYOND_UDS_COMBO_EARLIEST_LEG_EXPIRATION(0x1B6EL),

    /**
     * Order Cannot Be Modified Or Cancelled While The Market Is In No Cancel
     */
    ORDER_CANNOT_BE_MODIFIED_OR_CANCELLED_WHILE_THE_MARKET_IS_IN_NO_CANCEL(0x1B70L),

    /**
     * Order Type Not Permitted While The Market Is Reserved
     */
    ORDER_TYPE_NOT_PERMITTED_WHILE_THE_MARKET_IS_RESERVED(0x1B73L),

    /**
     * Order Session Date Is In The Past
     */
    ORDER_SESSION_DATE_IS_IN_THE_PAST(0x1B74L),

    /**
     * Orders May Not Be Entered While The Market Is Forbidden
     */
    ORDERS_MAY_NOT_BE_ENTERED_WHILE_THE_MARKET_IS_FORBIDDEN(0x1B75L),

    /**
     * Quote Rejected Exchange Security Is Forbidden
     */
    QUOTE_REJECTED_EXCHANGE_SECURITY_IS_FORBIDDEN(0x1B76L),

    /**
     * Orders May Not Be Entered While The Market Is Preclosed
     */
    ORDERS_MAY_NOT_BE_ENTERED_WHILE_THE_MARKET_IS_PRECLOSED(0x1B77L),

    /**
     * Quote Rejected Exchange Security Is Preclosed
     */
    QUOTE_REJECTED_EXCHANGE_SECURITY_IS_PRECLOSED(0x1B78L),

    /**
     * Orders May Not Be Entered While The Market Is Open
     */
    ORDERS_MAY_NOT_BE_ENTERED_WHILE_THE_MARKET_IS_OPEN(0x1B79L),

    /**
     * Quote Rejected Exchange Security Is Forbidden
     */
    QUOTE_REJECTED_EXCHANGE_SECURITY_IS_FORBIDDEN_007034(0x1B7AL),

    /**
     * Rfq Rejected Instrument Exchange Is Open
     */
    RFQ_REJECTED_INSTRUMENT_EXCHANGE_IS_OPEN(0x1B7BL),

    /**
     * Time In Force 59 Not Valid For Order Type 40
     */
    TIME_IN_FORCE_59_NOT_VALID_FOR_ORDER_TYPE_40(0x1B7CL),

    /**
     * Good For Auction Order Not Allowed
     */
    GOOD_FOR_AUCTION_ORDER_NOT_ALLOWED(0x1B7DL),

    /**
     * On Close Order Not Allowed
     */
    ON_CLOSE_ORDER_NOT_ALLOWED(0x1B7EL),

    /**
     * Duplicate Client Order Id For This Session Contract
     */
    DUPLICATE_CLIENT_ORDER_ID_FOR_THIS_SESSIONCONTRACT(0x1B7FL),

    /**
     * Good For Auction Order Cancel Not Allowed
     */
    GOOD_FOR_AUCTION_ORDER_CANCEL_NOT_ALLOWED(0x1B80L),

    /**
     * On Close Order Cancel Not Allowed
     */
    ON_CLOSE_ORDER_CANCEL_NOT_ALLOWED(0x1B81L),

    /**
     * Good For Auction Order Modify Not Allowed
     */
    GOOD_FOR_AUCTION_ORDER_MODIFY_NOT_ALLOWED(0x1B82L),

    /**
     * On Close Order Modify Not Allowed
     */
    ON_CLOSE_ORDER_MODIFY_NOT_ALLOWED(0x1B83L),

    /**
     * Modify Of Order Participating In Top Not Allowed
     */
    MODIFY_OF_ORDER_PARTICIPATING_IN_TOP_NOT_ALLOWED(0x1B84L),

    /**
     * Cancel Of Order Participating In Top Not Allowed
     */
    CANCEL_OF_ORDER_PARTICIPATING_IN_TOP_NOT_ALLOWED(0x1B85L),

    /**
     * Order Type Duration Combination Invalid For Auction
     */
    ORDER_TYPE_DURATION_COMBINATION_INVALID_FOR_AUCTION(0x1B86L),

    /**
     * Order Type Duration Combination Invalid
     */
    ORDER_TYPE_DURATION_COMBINATION_INVALID(0x1B87L),

    /**
     * Quantity Attribute Not Allowed On Order During Auction
     */
    QUANTITY_ATTRIBUTE_NOT_ALLOWED_ON_ORDER_DURING_AUCTION(0x1B88L),

    /**
     * Order Entry Was Unsuccessful Error Message Is Not Possible To Send Orders With Validity Type Market On Auction With Minimum Quantity
     */
    ORDER_ENTRY_WAS_UNSUCCESSFUL_ERROR_MESSAGE_IS_NOT_POSSIBLE_TO_SEND_ORDERS_WITH_VALIDITY_TYPE_MARKET_ON_AUCTION_WITH_MINIMUM_QUANTITY(0x1B89L),

    /**
     * Max Floor 111 Not Valid For Time In Force 59
     */
    MAX_FLOOR_111_NOT_VALID_FOR_TIME_IN_FORCE_59(0x1B8AL),

    /**
     * Spread Orders May Not Be Entered While The Underlying Leg Market Is In Non Trading State
     */
    SPREAD_ORDERS_MAY_NOT_BE_ENTERED_WHILE_THE_UNDERLYING_LEG_MARKET_IS_IN_NON_TRADING_STATE(0x1B8FL),

    /**
     * Orders May Not Be Entered While The Market Is In Final Closing Call
     */
    ORDERS_MAY_NOT_BE_ENTERED_WHILE_THE_MARKET_IS_IN_FINAL_CLOSING_CALL(0x1B90L),

    /**
     * Quote Rejected Unknown Instrument
     */
    QUOTE_REJECTED_UNKNOWN_INSTRUMENT(0x1BBDL),

    /**
     * Quote Rejected Exchange Security Closed
     */
    QUOTE_REJECTED_EXCHANGE_SECURITY_CLOSED(0x1BBEL),

    /**
     * Quote Rejected Quote Exceeds Limit
     */
    QUOTE_REJECTED_QUOTE_EXCEEDS_LIMIT(0x1BBFL),

    /**
     * Quote Rejected Too Late To Enter
     */
    QUOTE_REJECTED_TOO_LATE_TO_ENTER(0x1BC0L),

    /**
     * Quote Rejected Unknown Quote
     */
    QUOTE_REJECTED_UNKNOWN_QUOTE(0x1BC1L),

    /**
     * Quote Rejected Duplicate Quote In Same Message
     */
    QUOTE_REJECTED_DUPLICATE_QUOTE_IN_SAME_MESSAGE(0x1BC2L),

    /**
     * Quote Rejected Invalid Bidask Spread
     */
    QUOTE_REJECTED_INVALID_BIDASK_SPREAD(0x1BC3L),

    /**
     * Quote Rejected Invalid Price
     */
    QUOTE_REJECTED_INVALID_PRICE(0x1BC4L),

    /**
     * Quote Rejected Not Authorized To Quote This Instrument
     */
    QUOTE_REJECTED_NOT_AUTHORIZED_TO_QUOTE_THIS_INSTRUMENT(0x1BC5L),

    /**
     * Quote Rejected Resting Cancelled Too Many Rejects
     */
    QUOTE_REJECTED_RESTING_CANCELLED_TOO_MANY_REJECTS(0x1BC6L),

    /**
     * Quote Rejected Duplicate Quote Different Id
     */
    QUOTE_REJECTED_DUPLICATE_QUOTE_DIFFERENT_ID(0x1BC7L),

    /**
     * Quote Rejected Resting Cancelled Quote Exceeds Limit
     */
    QUOTE_REJECTED_RESTING_CANCELLED_QUOTE_EXCEEDS_LIMIT(0x1BC8L),

    /**
     * Quote Rejected Resting Cancelled Duplicate Quote
     */
    QUOTE_REJECTED_RESTING_CANCELLED_DUPLICATE_QUOTE(0x1BC9L),

    /**
     * Quote Rejected Resting Cancelled Invalid Bidask Spread
     */
    QUOTE_REJECTED_RESTING_CANCELLED_INVALID_BIDASK_SPREAD(0x1BCAL),

    /**
     * Quote Rejected Resting Cancelled Invalid Price
     */
    QUOTE_REJECTED_RESTING_CANCELLED_INVALID_PRICE(0x1BCBL),

    /**
     * Quote Rejected Resting Cancelled Not Authorized To Quote This Instrument
     */
    QUOTE_REJECTED_RESTING_CANCELLED_NOT_AUTHORIZED_TO_QUOTE_THIS_INSTRUMENT(0x1BCCL),

    /**
     * Quote Rejected Unspecified Reason
     */
    QUOTE_REJECTED_UNSPECIFIED_REASON(0x1BCDL),

    /**
     * Quote Rejected Exchange Security Is In Pre Open
     */
    QUOTE_REJECTED_EXCHANGE_SECURITY_IS_IN_PRE_OPEN(0x1BCEL),

    /**
     * Quote Rejected Exchange Security Is In No Cancel
     */
    QUOTE_REJECTED_EXCHANGE_SECURITY_IS_IN_NO_CANCEL(0x1BCFL),

    /**
     * Quote Rejected Exchange Security Is Reserved
     */
    QUOTE_REJECTED_EXCHANGE_SECURITY_IS_RESERVED(0x1BD0L),

    /**
     * Contract Not Eligible For Negotiated Quote
     */
    CONTRACT_NOT_ELIGIBLE_FOR_NEGOTIATED_QUOTE(0x1BD1L),

    /**
     * Rlp Order Rejected Participant Not Authorized
     */
    RLP_ORDER_REJECTED_PARTICIPANT_NOT_AUTHORIZED(0x1BD2L),

    /**
     * Attempt To Modify The Order Type Fromto Rlp
     */
    ATTEMPT_TO_MODIFY_THE_ORDER_TYPE_FROMTO_RLP(0x1BD3L),

    /**
     * Invalid Field For Order With Order Type Tag 40 Equals W Rlp
     */
    INVALID_FIELD_FOR_ORDER_WITH_ORDER_TYPE_TAG_40_EQUALS_W_RLP(0x1BD4L),

    /**
     * Rlp Order Rejected Only One Order Is Allowed By Firm And Side
     */
    RLP_ORDER_REJECTED_ONLY_ONE_ORDER_IS_ALLOWED_BY_FIRM_AND_SIDE(0x1BD5L),

    /**
     * Invalid Field For Order With Routing Instruction Tag 35487 Equals 1 Retail Liquidity Taker
     */
    INVALID_FIELD_FOR_ORDER_WITH_ROUTING_INSTRUCTION_TAG_35487_EQUALS_1_RETAIL_LIQUIDITY_TAKER(0x1BD6L),

    /**
     * Invalid Field For Order With Order Type Tag 40 Equals P Pegged
     */
    INVALID_FIELD_FOR_ORDER_WITH_ORDER_TYPE_TAG_40_EQUALS_P_PEGGED(0x1BD7L),

    /**
     * Qty Is Not Multiple Of Minimum Execution Quantity For Pegged Order
     */
    QTY_IS_NOT_MULTIPLE_OF_MINIMUM_EXECUTION_QUANTITY_FOR_PEGGED_ORDER(0x1BD8L),

    /**
     * Account Is Mandatory For Pegged Order
     */
    ACCOUNT_IS_MANDATORY_FOR_PEGGED_ORDER(0x1BD9L),

    /**
     * Pegged Order Can Not Be Sent In Non Regular Session
     */
    PEGGED_ORDER_CAN_NOT_BE_SENT_IN_NON_REGULAR_SESSION(0x1BDAL),

    /**
     * Attempt To Modify The Order Type Fromto Pegged
     */
    ATTEMPT_TO_MODIFY_THE_ORDER_TYPE_FROMTO_PEGGED(0x1BDBL),

    /**
     * Order Rejected Pegged Orders Are Not Allowed For This Contract
     */
    ORDER_REJECTED_PEGGED_ORDERS_ARE_NOT_ALLOWED_FOR_THIS_CONTRACT(0x1BDCL),

    /**
     * Order Rejected Routing Instruction Tag 35487 Equals Broker Only 3 Not Allowed For This Group
     */
    ORDER_REJECTED_ROUTING_INSTRUCTION_TAG_35487_EQUALS_BROKER_ONLY_3_NOT_ALLOWED_FOR_THIS_GROUP(0x1BDDL),

    /**
     * Order Rejected Only Pegged Order With Routing Instruction Tag 35487 Equals Broker Only 3 Is Allowed For This Group
     */
    ORDER_REJECTED_ONLY_PEGGED_ORDER_WITH_ROUTING_INSTRUCTION_TAG_35487_EQUALS_BROKER_ONLY_3_IS_ALLOWED_FOR_THIS_GROUP(0x1BDEL),

    /**
     * Cross Order Suspended For The Participant Or Session
     */
    CROSS_ORDER_SUSPENDED_FOR_THE_PARTICIPANT_OR_SESSION(0x1BDFL),

    /**
     * Order Quantity Is Outside Of The Allowable Range Order Quantity Order Qty Contract Minimum Quantity For Cross Min Cross Qty
     */
    ORDER_QUANTITY_IS_OUTSIDE_OF_THE_ALLOWABLE_RANGE_ORDER_QUANTITY_ORDERQTY_CONTRACT_MINIMUM_QUANTITY_FOR_CROSS_MINCROSSQTY(0x1BE0L),

    /**
     * Bbt Messages Should Not Be Entered When Market Is Paused
     */
    BBT_MESSAGES_SHOULD_NOT_BE_ENTERED_WHEN_MARKET_IS_PAUSED(0x1BE1L),

    /**
     * Bbt Messages Should Not Be Entered When Market Is Pre Open
     */
    BBT_MESSAGES_SHOULD_NOT_BE_ENTERED_WHEN_MARKET_IS_PRE_OPEN(0x1BE2L),

    /**
     * Bbt Messages Should Not Be Entered When Market Is Pcp
     */
    BBT_MESSAGES_SHOULD_NOT_BE_ENTERED_WHEN_MARKET_IS_PCP(0x1BE3L),

    /**
     * Bbt Messages Should Not Be Entered When Market Is No Cancel
     */
    BBT_MESSAGES_SHOULD_NOT_BE_ENTERED_WHEN_MARKET_IS_NO_CANCEL(0x1BE4L),

    /**
     * Bbt Messages Should Not Be Entered When Market Is Reserved
     */
    BBT_MESSAGES_SHOULD_NOT_BE_ENTERED_WHEN_MARKET_IS_RESERVED(0x1BE5L),

    /**
     * Bbt Messages Should Not Be Entered When Market Is Forbidden
     */
    BBT_MESSAGES_SHOULD_NOT_BE_ENTERED_WHEN_MARKET_IS_FORBIDDEN(0x1BE6L),

    /**
     * Bbt Messages Should Not Be Entered When Market Is Pre Close
     */
    BBT_MESSAGES_SHOULD_NOT_BE_ENTERED_WHEN_MARKET_IS_PRE_CLOSE(0x1BE7L),

    /**
     * Invalid Field For Bbt Order
     */
    INVALID_FIELD_FOR_BBT_ORDER(0x1BE8L),

    /**
     * For Cancel On Behalf Must Be Informed Only The Action Target Session Id Or The Action Target Group Id
     */
    FOR_CANCEL_ON_BEHALF_MUST_BE_INFORMED_ONLY_THE_ACTIONTARGETSESSIONID_OR_THE_ACTIONTARGETGROUPID(0x1BE9L),

    /**
     * Action Target Group Id Invalid It Doesnt Exist Or It Is Disabled
     */
    ACTIONTARGETGROUPID_INVALID_IT_DOESNT_EXIST_OR_IT_IS_DISABLED(0x1BEAL),

    /**
     * Fix Session Is Blocked Due To Mass Cancel
     */
    FIX_SESSION_IS_BLOCKED_DUE_TO_MASS_CANCEL(0x1BEBL),

    /**
     * Action Target Group Id Must Be Informed
     */
    ACTIONTARGETGROUPID_MUST_BE_INFORMED(0x1BECL),

    /**
     * Fix Session Doesnt Belong To The Action Target Group Id
     */
    FIX_SESSION_DOESNT_BELONG_TO_THE_ACTIONTARGETGROUPID(0x1BEDL),

    /**
     * Technical Error Function Not Performed
     */
    TECHNICAL_ERROR_FUNCTION_NOT_PERFORMED(0x270FL),

    /**
     * Exercise Price Not Allowed
     */
    EXERCISE_PRICE_NOT_ALLOWED(0x1F46L),

    /**
     * No Positions Blocked
     */
    NO_POSITIONS_BLOCKED(0x1F47L),

    /**
     * Quantity Doesnt Match With The Original Request Quantity On Original Request Quantity On Original Request
     */
    QUANTITY_DOESNT_MATCH_WITH_THE_ORIGINAL_REQUEST_QUANTITY_ON_ORIGINAL_REQUEST_QUANTITY_ON_ORIGINAL_REQUEST(0x1F48L),

    /**
     * Exercise Must Be On Maturity Date
     */
    EXERCISE_MUST_BE_ON_MATURITY_DATE(0x1F4BL),

    /**
     * Function Not Available This Time
     */
    FUNCTION_NOT_AVAILABLE_THIS_TIME(0x1F4EL),

    /**
     * Blocking Quantity More Than 999999999
     */
    BLOCKING_QUANTITY_MORE_THAN_999999999(0x1F4FL),

    /**
     * Trade Does Not Belong To The Specified Firm Firm Id Xxx
     */
    TRADE_DOES_NOT_BELONG_TO_THE_SPECIFIED_FIRM_FIRM_ID_XXX(0x1F54L),

    /**
     * Blocking Qty More Than Available Quantity
     */
    BLOCKING_QTY_MORE_THAN_AVAILABLE_QUANTITY(0x1F55L),

    /**
     * There Arent Positions Available To Exercise
     */
    THERE_ARENT_POSITIONS_AVAILABLE_TO_EXERCISE(0x1F56L),

    /**
     * Total Qty Must Be The Sum Of All Alloc Qty
     */
    TOTAL_QTY_MUST_BE_THE_SUM_OF_ALL_ALLOCQTY(0x1F57L),

    /**
     * Trade Already Cancelled Or Does Not Exist Trade Id Xxx
     */
    TRADE_ALREADY_CANCELLED_OR_DOES_NOT_EXIST_TRADE_ID_XXX(0x1F58L),

    /**
     * Available Quantity To Block Is Zero
     */
    AVAILABLE_QUANTITY_TO_BLOCK_IS_ZERO(0x1F5BL),

    /**
     * Invalid Operation For Contract Type
     */
    INVALID_OPERATION_FOR_CONTRACT_TYPE(0x1F5CL),

    /**
     * Function Closed Or Suspended
     */
    FUNCTION_CLOSED_OR_SUSPENDED(0x1F64L),

    /**
     * Exercise Price Outside Required Moneyness
     */
    EXERCISE_PRICE_OUTSIDE_REQUIRED_MONEYNESS(0x1F67L),

    /**
     * Invalid Exercise Request Id To Cancel
     */
    INVALID_EXERCISE_REQUEST_ID_TO_CANCEL(0x1F68L),

    /**
     * Invalid Blocking Id To Unblock
     */
    INVALID_BLOCKING_ID_TO_UNBLOCK(0x1F7BL),

    /**
     * Invalid Quantity To Unblock
     */
    INVALID_QUANTITY_TO_UNBLOCK(0x1F7EL),

    /**
     * On Behalf Operation Not Allowed During Ccr Recovery
     */
    ON_BEHALF_OPERATION_NOT_ALLOWED_DURING_CCR_RECOVERY(0x1F7FL),

    /**
     * Problem Parsing Incoming Message
     */
    PROBLEM_PARSING_INCOMING_MESSAGE(0x1F81L),

    /**
     * Exercise Quantity Should Be Greater Than Zero
     */
    EXERCISE_QUANTITY_SHOULD_BE_GREATER_THAN_ZERO(0x1F82L),

    /**
     * System Initialization
     */
    SYSTEM_INITIALIZATION(0x7532L),

    /**
     * Line Busy
     */
    LINE_BUSY(0x7533L),

    /**
     * Message Or Atributes Are Invalid
     */
    MESSAGE_OR_ATRIBUTES_ARE_INVALID(0x7534L),

    /**
     * Internal Error
     */
    INTERNAL_ERROR(0x7535L),

    /**
     * Timeout Waiting Risk Evaluation
     */
    TIMEOUT_WAITING_RISK_EVALUATION(0x7536L),

    /**
     * Timeout Waiting Risk Evaluation Low Priority
     */
    TIMEOUT_WAITING_RISK_EVALUATION_LOW_PRIORITY(0x7537L),

    /**
     * Broker Negotiation Blocked
     */
    BROKER_NEGOTIATION_BLOCKED(0x753BL),

    /**
     * Broker Not Available
     */
    BROKER_NOT_AVAILABLE(0x753CL),

    /**
     * Brokers Capture Account Not Found
     */
    BROKERS_CAPTURE_ACCOUNT_NOT_FOUND(0x753DL),

    /**
     * Brokers Segment Negotiation Blocked
     */
    BROKERS_SEGMENT_NEGOTIATION_BLOCKED(0x753EL),

    /**
     * Broker Segment Not Available
     */
    BROKER_SEGMENT_NOT_AVAILABLE(0x753FL),

    /**
     * Brokers Segment Protected Mode Under Activation
     */
    BROKERS_SEGMENT_PROTECTED_MODE_UNDER_ACTIVATION(0x7540L),

    /**
     * Broker Pn Negotiation Blocked
     */
    BROKER_PN_NEGOTIATION_BLOCKED(0x7541L),

    /**
     * Broker Pn Not Available
     */
    BROKER_PN_NOT_AVAILABLE(0x7542L),

    /**
     * Broker Pn Protected Mode Under Activation
     */
    BROKER_PN_PROTECTED_MODE_UNDER_ACTIVATION(0x7543L),

    /**
     * Account Negotiation Blocked
     */
    ACCOUNT_NEGOTIATION_BLOCKED(0x7545L),

    /**
     * Account Not Available
     */
    ACCOUNT_NOT_AVAILABLE(0x7546L),

    /**
     * Accounts Protected Mode Under Activation
     */
    ACCOUNTS_PROTECTED_MODE_UNDER_ACTIVATION(0x7547L),

    /**
     * Account Mandatory On Dma Orders
     */
    ACCOUNT_MANDATORY_ON_DMA_ORDERS(0x7548L),

    /**
     * Transient Account Is Hierarchically Blocked On Protected Mode
     */
    TRANSIENT_ACCOUNT_IS_HIERARCHICALLY_BLOCKED_ON_PROTECTED_MODE(0x7549L),

    /**
     * Cross Orders Or Cross Forward Not Allowed While Account In Protected Mode
     */
    CROSSORDERS_OR_CROSSFORWARD_NOT_ALLOWED_WHILE_ACCOUNT_IN_PROTECTED_MODE(0x754AL),

    /**
     * Transient Account Not Allowed In Extended Hours
     */
    TRANSIENT_ACCOUNT_NOT_ALLOWED_IN_EXTENDED_HOURS(0x754BL),

    /**
     * Document Negotiation Blocked
     */
    DOCUMENT_NEGOTIATION_BLOCKED(0x754FL),

    /**
     * Document Not Available
     */
    DOCUMENT_NOT_AVAILABLE(0x7550L),

    /**
     * Documents Protected Mode Under Activation
     */
    DOCUMENTS_PROTECTED_MODE_UNDER_ACTIVATION(0x7551L),

    /**
     * Executor Document Cannot Use Default Broker Profile
     */
    EXECUTOR_DOCUMENT_CANNOT_USE_DEFAULT_BROKER_PROFILE(0x7552L),

    /**
     * Document In Blocked Profile
     */
    DOCUMENT_IN_BLOCKED_PROFILE(0x7553L),

    /**
     * Cross Orders Or Cross Forward Not Allowed While Document In Protected Mode
     */
    CROSSORDERS_OR_CROSSFORWARD_NOT_ALLOWED_WHILE_DOCUMENT_IN_PROTECTED_MODE(0x7554L),

    /**
     * Entering Trader Negotiation Blocked
     */
    ENTERING_TRADER_NEGOTIATION_BLOCKED(0x7559L),

    /**
     * Entering Trader Not Available
     */
    ENTERING_TRADER_NOT_AVAILABLE(0x755AL),

    /**
     * Entering Trader Blocked By Sfd Overflow
     */
    ENTERING_TRADER_BLOCKED_BY_SFD_OVERFLOW(0x755BL),

    /**
     * Non Dma Orders Must Provide Account While In Brokers Protected Mode
     */
    NON_DMA_ORDERS_MUST_PROVIDE_ACCOUNT_WHILE_IN_BROKERS_PROTECTED_MODE(0x755CL),

    /**
     * Entering Trader Not Authorized To Trade Accountless Orders
     */
    ENTERING_TRADER_NOT_AUTHORIZED_TO_TRADE_ACCOUNTLESS_ORDERS(0x755DL),

    /**
     * Entering Trader Cannot Trade On Behalf Of Other Firms Account
     */
    ENTERING_TRADER_CANNOT_TRADE_ON_BEHALF_OF_OTHER_FIRMS_ACCOUNT(0x755EL),

    /**
     * Symbol Not Available
     */
    SYMBOL_NOT_AVAILABLE(0x7562L),

    /**
     * Symbol Internal Data Corrupted
     */
    SYMBOL_INTERNAL_DATA_CORRUPTED(0x7563L),

    /**
     * Fix Message Type Does Not Support Operations On Such Symbol
     */
    FIX_MESSAGE_TYPE_DOES_NOT_SUPPORT_OPERATIONS_ON_SUCH_SYMBOL(0x7564L),

    /**
     * Symbols Underlying Not Found For Risk Aggregation
     */
    SYMBOLS_UNDERLYING_NOT_FOUND_FOR_RISK_AGGREGATION(0x7565L),

    /**
     * Symbols Risk Unit Matrix Not Available
     */
    SYMBOLS_RISK_UNIT_MATRIX_NOT_AVAILABLE(0x7566L),

    /**
     * Symbols Reference Price Missing Market Orders Not Allowed
     */
    SYMBOLS_REFERENCE_PRICE_MISSING_MARKET_ORDERS_NOT_ALLOWED(0x7567L),

    /**
     * Symbols Calculated Price Invalid
     */
    SYMBOLS_CALCULATED_PRICE_INVALID(0x7D38L),

    /**
     * Spreads Leg Not Available
     */
    SPREADS_LEG_NOT_AVAILABLE(0x756CL),

    /**
     * Spreads Leg Internal Data Corrupted
     */
    SPREADS_LEG_INTERNAL_DATA_CORRUPTED(0x756DL),

    /**
     * Unexpected Internal Error During Risk Evaluation
     */
    UNEXPECTED_INTERNAL_ERROR_DURING_RISK_EVALUATION(0x7576L),

    /**
     * Sfd Broker Pn Pn Document Aggregation Day Trade Cash Balance Stop Loss Not Configured
     */
    SFD_BROKER_PN_PN_DOCUMENT_AGGREGATION_DAY_TRADE_CASH_BALANCE_STOP_LOSS_NOT_CONFIGURED(0x75A1L),

    /**
     * Sdp Broker Pn Pn Document Aggregation Order Exceeded Cash Settlement Exposure
     */
    SDP_BROKER_PN_PN_DOCUMENT_AGGREGATION_ORDER_EXCEEDED_CASH_SETTLEMENT_EXPOSURE(0x75A2L),

    /**
     * Rmkt Broker Pn Pn Document Aggregation Order Quantity Exceeded Risk Increase
     */
    RMKT_BROKER_PN_PN_DOCUMENT_AGGREGATION_ORDER_QUANTITY_EXCEEDED_RISK_INCREASE(0x75A3L),

    /**
     * Sdp Broker Pn Pn Trader Aggregation Order Exceeded Cash Settlement Exposure
     */
    SDP_BROKER_PN_PN_TRADER_AGGREGATION_ORDER_EXCEEDED_CASH_SETTLEMENT_EXPOSURE(0x75A4L),

    /**
     * Spvd Broker Pn Pn Document Aggregation Order Exceeded Potential Short Uncovered Balance
     */
    SPVD_BROKER_PN_PN_DOCUMENT_AGGREGATION_ORDER_EXCEEDED_POTENTIAL_SHORT_UNCOVERED_BALANCE(0x75A5L),

    /**
     * Spvd Broker Pn Pn Trader Aggregation Order Exceeded Potential Short Uncovered Balance
     */
    SPVD_BROKER_PN_PN_TRADER_AGGREGATION_ORDER_EXCEEDED_POTENTIAL_SHORT_UNCOVERED_BALANCE(0x75A6L),

    /**
     * Rmse Broker Pn Pn Document Aggregation Order Exceeded Risk Increase At Extended Session
     */
    RMSE_BROKER_PN_PN_DOCUMENT_AGGREGATION_ORDER_EXCEEDED_RISK_INCREASE_AT_EXTENDED_SESSION(0x75A7L),

    /**
     * Rmse Broker Order Exceeded Risk Increase At Extended Session
     */
    RMSE_BROKER_ORDER_EXCEEDED_RISK_INCREASE_AT_EXTENDED_SESSION(0x75D6L),

    /**
     * Mkta Account Buy Not Allowed For Symbols Market
     */
    MKTA_ACCOUNT_BUY_NOT_ALLOWED_FOR_SYMBOLS_MARKET(0x75F9L),

    /**
     * Mkta Account Sell Not Allowed For Symbols Market
     */
    MKTA_ACCOUNT_SELL_NOT_ALLOWED_FOR_SYMBOLS_MARKET(0x75FAL),

    /**
     * Tmoc Account Maximum Order Size Exceeded For Single Order
     */
    TMOC_ACCOUNT_MAXIMUM_ORDER_SIZE_EXCEEDED_FOR_SINGLE_ORDER(0x75FCL),

    /**
     * Tmov Account Maximum Order Size Exceeded For Single Order
     */
    TMOV_ACCOUNT_MAXIMUM_ORDER_SIZE_EXCEEDED_FOR_SINGLE_ORDER(0x75FDL),

    /**
     * Spci Account Order Quantity Exceeded Short Position Per Instrument
     */
    SPCI_ACCOUNT_ORDER_QUANTITY_EXCEEDED_SHORT_POSITION_PER_INSTRUMENT(0x75FEL),

    /**
     * Spvi Account Order Quantity Exceeded Long Position Per Instrument
     */
    SPVI_ACCOUNT_ORDER_QUANTITY_EXCEEDED_LONG_POSITION_PER_INSTRUMENT(0x75FFL),

    /**
     * Sdp Account Order Exceeded Cash Settlement Exposure
     */
    SDP_ACCOUNT_ORDER_EXCEEDED_CASH_SETTLEMENT_EXPOSURE(0x7600L),

    /**
     * Rmkt Account Order Quantity Exceeded Risk Increase
     */
    RMKT_ACCOUNT_ORDER_QUANTITY_EXCEEDED_RISK_INCREASE(0x7602L),

    /**
     * Irmkt Account Order Quantity Exceeded Risk Increase Reducing Mode
     */
    IRMKT_ACCOUNT_ORDER_QUANTITY_EXCEEDED_RISK_INCREASE_REDUCING_MODE(0x7603L),

    /**
     * Spi Account Order Quantity Exceeded Long And Short Position Reducing Mode
     */
    SPI_ACCOUNT_ORDER_QUANTITY_EXCEEDED_LONG_AND_SHORT_POSITION_REDUCING_MODE(0x7604L),

    /**
     * Std Account Termo Not Allowed Protected Mode Enabled
     */
    STD_ACCOUNT_TERMO_NOT_ALLOWED_PROTECTED_MODE_ENABLED(0x7605L),

    /**
     * Spvd Account Order Exceeded Potential Short Uncovered Balance
     */
    SPVD_ACCOUNT_ORDER_EXCEEDED_POTENTIAL_SHORT_UNCOVERED_BALANCE(0x7607L),

    /**
     * Mkta Document Buy Sell Symbols Market Not Configured
     */
    MKTA_DOCUMENT_BUYSELL_SYMBOLS_MARKET_NOT_CONFIGURED(0x765CL),

    /**
     * Mkta Document Buy Not Allowed For Symbols Market
     */
    MKTA_DOCUMENT_BUY_NOT_ALLOWED_FOR_SYMBOLS_MARKET(0x765DL),

    /**
     * Mkta Document Sell Not Allowed For Symbols Market
     */
    MKTA_DOCUMENT_SELL_NOT_ALLOWED_FOR_SYMBOLS_MARKET(0x765EL),

    /**
     * Tmox Document Max
     */
    TMOX_DOCUMENT_MAX_BIDOFFER_QUANTITY_NOT_CONFIGURED(0x765FL),

    /**
     * Tmoc Document Max Bid Quantity Exceeded For Single Order
     */
    TMOC_DOCUMENT_MAX_BID_QUANTITY_EXCEEDED_FOR_SINGLE_ORDER(0x7660L),

    /**
     * Tmov Document Max Offer Quantity Exceeded For Single Order
     */
    TMOV_DOCUMENT_MAX_OFFER_QUANTITY_EXCEEDED_FOR_SINGLE_ORDER(0x7661L),

    /**
     * Spci Document Order Quantity Exceeded Max Bid Potential Balance
     */
    SPCI_DOCUMENT_ORDER_QUANTITY_EXCEEDED_MAX_BID_POTENTIAL_BALANCE(0x7662L),

    /**
     * Spvi Document Order Quantity Exceeded Max Offer Potential Balance
     */
    SPVI_DOCUMENT_ORDER_QUANTITY_EXCEEDED_MAX_OFFER_POTENTIAL_BALANCE(0x7663L),

    /**
     * Sdp Document Order Exceeded Max Financial Potential Balance Due
     */
    SDP_DOCUMENT_ORDER_EXCEEDED_MAX_FINANCIAL_POTENTIAL_BALANCE_DUE(0x7664L),

    /**
     * Std Document Order Quantity Exceeded Max Operations Forward Balance
     */
    STD_DOCUMENT_ORDER_QUANTITY_EXCEEDED_MAX_OPERATIONS_FORWARD_BALANCE(0x7665L),

    /**
     * Rmkt
     */
    RMKT_DOCUMENT_ORDER_QUANTITY_EXCEEDED_MAX_MARKET_RISK(0x7666L),

    /**
     * Irmkt Document Order Quantity Exceeded Max Incremental Market Risk
     */
    IRMKT_DOCUMENT_ORDER_QUANTITY_EXCEEDED_MAX_INCREMENTAL_MARKET_RISK(0x7667L),

    /**
     * Spi Document Order Quantity Exceeded Previous Potencial Balance
     */
    SPI_DOCUMENT_ORDER_QUANTITY_EXCEEDED_PREVIOUS_POTENCIAL_BALANCE(0x7668L),

    /**
     * Std Document Termo Not Allowed
     */
    STD_DOCUMENT_TERMO_NOT_ALLOWED_PROTECTED_MODE_ENABLED(0x7669L),

    /**
     * Sfd Document Day Trade Cash Balance Stop Loss Not Configured
     */
    SFD_DOCUMENT_DAY_TRADE_CASH_BALANCE_STOP_LOSS_NOT_CONFIGURED(0x766AL),

    /**
     * Spvd Document Order Exceeded Potential Short Uncovered Balance
     */
    SPVD_DOCUMENT_ORDER_EXCEEDED_POTENTIAL_SHORT_UNCOVERED_BALANCE_030315(0x766BL),

    /**
     * Rmse Document Order Exceeded Risk Increase At Extended Session
     */
    RMSE_DOCUMENT_ORDER_EXCEEDED_RISK_INCREASE_AT_EXTENDED_SESSION(0x766CL),

    /**
     * Rmse Document Order Exceeded Risk Increase Of Broker At Extended Session
     */
    RMSE_DOCUMENT_ORDER_EXCEEDED_RISK_INCREASE_OF_BROKER_AT_EXTENDED_SESSION(0x766DL),

    /**
     * Mkta Entering Trader Buy Sell Symbols Market Not Configured
     */
    MKTA_ENTERING_TRADER_BUYSELL_SYMBOLS_MARKET_NOT_CONFIGURED(0x76C0L),

    /**
     * Mkta Entering Trader Buy Not Allowed For Symbols Market
     */
    MKTA_ENTERING_TRADER_BUY_NOT_ALLOWED_FOR_SYMBOLS_MARKET(0x76C1L),

    /**
     * Mkta Entering
     */
    MKTA_ENTERING_TRADER_SELL_NOT_ALLOWED_FOR_SYMBOLS_MARKET(0x76C2L),

    /**
     * Tmox Entering Trader Max Bid Offer Quantity Not Configured
     */
    TMOX_ENTERING_TRADER_MAX_BIDOFFER_QUANTITY_NOT_CONFIGURED(0x76C3L),

    /**
     * Tmoc Entering Trader Max Bid Quantity Exceeded For Single Order
     */
    TMOC_ENTERING_TRADER_MAX_BID_QUANTITY_EXCEEDED_FOR_SINGLE_ORDER(0x76C4L),

    /**
     * Tmov Entering Trader Max Offer Quantity Exceeded For Si
     */
    TMOV_ENTERING_TRADER_MAX_OFFER_QUANTITY_EXCEEDED_FOR_SINGLE_ORDER(0x76C5L),

    /**
     * Spci Entering Trader Order Quantity Exceeded Max Bid Potential Balance
     */
    SPCI_ENTERING_TRADER_ORDER_QUANTITY_EXCEEDED_MAX_BID_POTENTIAL_BALANCE(0x76C6L),

    /**
     * Spvi Entering Trader Order Quantity Exceeded Max Offer Potential Balance
     */
    SPVI_ENTERING_TRADER_ORDER_QUANTITY_EXCEEDED_MAX_OFFER_POTENTIAL_BALANCE(0x76C7L),

    /**
     * Sdp Entering Trader Order Exceeded Max Financial Potential
     */
    SDP_ENTERING_TRADER_ORDER_EXCEEDED_MAX_FINANCIAL_POTENTIAL_BALANCE_DUE(0x76C8L),

    /**
     * Spvd Trader Order Exceeded Potential Short Uncovered Balance
     */
    SPVD_TRADER_ORDER_EXCEEDED_POTENTIAL_SHORT_UNCOVERED_BALANCE(0x76CFL),

    /**
     * Oms Unexpected Internal Error
     */
    OMS_UNEXPECTED_INTERNAL_ERROR(0x7724L),

    /**
     * Oms Invalid Session Or Symbol
     */
    OMS_INVALID_SESSION_OR_SYMBOL(0x7725L),

    /**
     * Oms Cl Ord Id Cannot Be Empty
     */
    OMS_CLORDID_CANNOT_BE_EMPTY(0x7726L),

    /**
     * Oms Cl Ord Id Is Duplicated
     */
    OMS_CLORDID_IS_DUPLICATED(0x7727L),

    /**
     * Oms Cl Ord Id Not Found
     */
    OMS_CLORDID_NOT_FOUND(0x7728L),

    /**
     * Oms Orig Cl Ord Id Cannot Be Empty
     */
    OMS_ORIGCLORDID_CANNOT_BE_EMPTY(0x7729L),

    /**
     * Oms Cross Id Cannot Be Empty
     */
    OMS_CROSSID_CANNOT_BE_EMPTY(0x772AL),

    /**
     * Oms Cl Ord Id Is Duplicated Within Cross Order
     */
    OMS_CLORDID_IS_DUPLICATED_WITHIN_CROSS_ORDER(0x772BL),

    /**
     * Oms Cross Order Modification Is Not Allowed
     */
    OMS_CROSS_ORDER_MODIFICATION_IS_NOT_ALLOWED(0x772CL),

    /**
     * Oms Order Id Not Found
     */
    OMS_ORDERID_NOT_FOUND(0x772DL),

    /**
     * Oms Order Id Cannot Be Empty
     */
    OMS_ORDERID_CANNOT_BE_EMPTY(0x772EL),

    /**
     * Oms Quote Req Id Cannot Be Empty
     */
    OMS_QUOTEREQID_CANNOT_BE_EMPTY(0x772FL),

    /**
     * Oms Quote Req Id Is Duplicated
     */
    OMS_QUOTEREQID_IS_DUPLICATED(0x7730L),

    /**
     * Oms Quote Req Id Not Found
     */
    OMS_QUOTEREQID_NOT_FOUND(0x7731L),

    /**
     * Oms Quote Id Cannot Be Empty
     */
    OMS_QUOTEID_CANNOT_BE_EMPTY(0x7732L),

    /**
     * Oms In
     */
    OMS_INFLIGHT_MODIFICATION_IS_NOT_ALLOWED(0x7739L),

    /**
     * Oms
     */
    OMS_SIDE_MODIFICATION_IS_NOT_ALLOWED(0x773AL),

    /**
     * Oms Entering Firm Modification Is Not Allowed
     */
    OMS_ENTERING_FIRM_MODIFICATION_IS_NOT_ALLOWED(0x773BL),

    /**
     * Oms Account Modification On Dma Order Is Not Allowed
     */
    OMS_ACCOUNT_MODIFICATION_ON_DMA_ORDER_IS_NOT_ALLOWED(0x773CL),

    /**
     * Oms Account Information Missing On Non
     */
    OMS_ACCOUNT_INFORMATION_MISSING_ON_NONDMA_ORDER(0x773DL),

    /**
     * Oms Entering Trader
     */
    OMS_ENTERING_TRADER_MODIFICATION_ON_NONDMA_ORDER_IS_NOT_ALLOWED(0x773EL),

    /**
     * Oms Received Execution Report Rejection For An Active Order
     */
    OMS_RECEIVED_EXECUTION_REPORT_REJECTION_FOR_AN_ACTIVE_ORDER(0x773FL),

    /**
     * Broker Negotiation Blocked
     */
    BROKER_NEGOTIATION_BLOCKED_LINE_CARRYING(0x7923L),

    /**
     * Broker Not Available
     */
    BROKER_NOT_AVAILABLE_LINE_CARRYING(0x7924L),

    /**
     * Brokers Capture Account Not Found
     */
    BROKERS_CAPTURE_ACCOUNT_NOT_FOUND_LINE_CARRYING(0x7925L),

    /**
     * Brokers Segment Negotiation Blocked
     */
    BROKERS_SEGMENT_NEGOTIATION_BLOCKED_LINE_CARRYING(0x7926L),

    /**
     * Broker Segment Not Available
     */
    BROKER_SEGMENT_NOT_AVAILABLE_LINE_CARRYING(0x7927L),

    /**
     * Brokers Segment Protected Mode Under Activation
     */
    BROKERS_SEGMENT_PROTECTED_MODE_UNDER_ACTIVATION_LINE_CARRYING(0x7928L),

    /**
     * Account Negotiation Blocked
     */
    ACCOUNT_NEGOTIATION_BLOCKED_LINE_CARRYING(0x792DL),

    /**
     * Account Not Available
     */
    ACCOUNT_NOT_AVAILABLE_LINE_CARRYING(0x792EL),

    /**
     * Accounts Protected Mode Under Activation
     */
    ACCOUNTS_PROTECTED_MODE_UNDER_ACTIVATION_LINE_CARRYING(0x792FL),

    /**
     * Account Mandatory On Dma Orders
     */
    ACCOUNT_MANDATORY_ON_DMA_ORDERS_LINE_CARRYING(0x7930L),

    /**
     * Transient Account Is Hierarchically Blocked On Protected Mode
     */
    TRANSIENT_ACCOUNT_IS_HIERARCHICALLY_BLOCKED_ON_PROTECTED_MODE_LINE_CARRYING(0x7931L),

    /**
     * Cross Orders Or Cross Forward Not Allowed While Account In Protected Mode
     */
    CROSSORDERS_OR_CROSSFORWARD_NOT_ALLOWED_WHILE_ACCOUNT_IN_PROTECTED_MODE_LINE_CARRYING(0x7932L),

    /**
     * Transient Account Not Allowed In Extended Hours
     */
    TRANSIENT_ACCOUNT_NOT_ALLOWED_IN_EXTENDED_HOURS_LINE_CARRYING(0x7933L),

    /**
     * Document Negotiation Blocked
     */
    DOCUMENT_NEGOTIATION_BLOCKED_LINE_CARRYING(0x7937L),

    /**
     * Document Not Available
     */
    DOCUMENT_NOT_AVAILABLE_LINE_CARRYING(0x7938L),

    /**
     * Documents Protected Mode Under Activation
     */
    DOCUMENTS_PROTECTED_MODE_UNDER_ACTIVATION_LINE_CARRYING(0x7939L),

    /**
     * Executor Document Cannot Use Default Broker Profile
     */
    EXECUTOR_DOCUMENT_CANNOT_USE_DEFAULT_BROKER_PROFILE_LINE_CARRYING(0x793AL),

    /**
     * Document In Blocked Profile
     */
    DOCUMENT_IN_BLOCKED_PROFILE_LINE_CARRYING(0x793BL),

    /**
     * Cross Orders Or Cross Forward Not Allowed While Document In Protected Mode
     */
    CROSSORDERS_OR_CROSSFORWARD_NOT_ALLOWED_WHILE_DOCUMENT_IN_PROTECTED_MODE_LINE_CARRYING(0x793CL),

    /**
     * Entering Trader Negotiation Blocked
     */
    ENTERING_TRADER_NEGOTIATION_BLOCKED_LINE_CARRYING(0x7941L),

    /**
     * Entering Trader Not Available
     */
    ENTERING_TRADER_NOT_AVAILABLE_LINE_CARRYING(0x7942L),

    /**
     * Entering Trader Blocked By Sfd Overflow
     */
    ENTERING_TRADER_BLOCKED_BY_SFD_OVERFLOW_LINE_CARRYING(0x7943L),

    /**
     * Non Dma Orders Must Provide Account While In Brokers Protected Mode
     */
    NON_DMA_ORDERS_MUST_PROVIDE_ACCOUNT_WHILE_IN_BROKERS_PROTECTED_MODE_LINE_CARRYING(0x7944L),

    /**
     * Entering Trader Not Authorized To Trade Accountless Orders
     */
    ENTERING_TRADER_NOT_AUTHORIZED_TO_TRADE_ACCOUNTLESS_ORDERS_LINE_CARRYING(0x7945L),

    /**
     * Entering Trader Cannot Trade On Behalf Of Other Firms Account
     */
    ENTERING_TRADER_CANNOT_TRADE_ON_BEHALF_OF_OTHER_FIRMS_ACCOUNT_LINE_CARRYING(0x7946L),

    /**
     * Symbol Not Available
     */
    SYMBOL_NOT_AVAILABLE_LINE_CARRYING(0x794AL),

    /**
     * Symbol Internal Data Corrupted
     */
    SYMBOL_INTERNAL_DATA_CORRUPTED_LINE_CARRYING(0x794BL),

    /**
     * Fix Message Type Does Not Support Operations On Such Symbol
     */
    FIX_MESSAGE_TYPE_DOES_NOT_SUPPORT_OPERATIONS_ON_SUCH_SYMBOL_LINE_CARRYING(0x794CL),

    /**
     * Symbols Underlying Not Found For Risk Aggregation
     */
    SYMBOLS_UNDERLYING_NOT_FOUND_FOR_RISK_AGGREGATION_LINE_CARRYING(0x794DL),

    /**
     * Symbols Risk Unit Matrix Not Available
     */
    SYMBOLS_RISK_UNIT_MATRIX_NOT_AVAILABLE_LINE_CARRYING(0x794EL),

    /**
     * Symbols Reference Price Missing Market Orders Not Allowed
     */
    SYMBOLS_REFERENCE_PRICE_MISSING_MARKET_ORDERS_NOT_ALLOWED_LINE_CARRYING(0x794FL),

    /**
     * Symbols Calculated Price Invalid
     */
    SYMBOLS_CALCULATED_PRICE_INVALID_LINE_CARRYING(0x7950L),

    /**
     * Spreads Leg Not Available
     */
    SPREADS_LEG_NOT_AVAILABLE_LINE_CARRYING(0x7954L),

    /**
     * Spreads Leg Internal Data Corrupted
     */
    SPREADS_LEG_INTERNAL_DATA_CORRUPTED_LINE_CARRYING(0x7955L),

    /**
     * Unexpected Internal Error During Risk Evaluation
     */
    UNEXPECTED_INTERNAL_ERROR_DURING_RISK_EVALUATION_LINE_CARRYING(0x795EL),

    /**
     * Mkta Account Buy Not Allowed For Symbols Market
     */
    MKTA_ACCOUNT_BUY_NOT_ALLOWED_FOR_SYMBOLS_MARKET_LINE_CARRYING(0x79E1L),

    /**
     * Mkta Account Sell Not Allowed For Symbols Market
     */
    MKTA_ACCOUNT_SELL_NOT_ALLOWED_FOR_SYMBOLS_MARKET_LINE_CARRYING(0x79E2L),

    /**
     * Tmoc Account Max Bid Quantity Exceeded For Single Order
     */
    TMOC_ACCOUNT_MAX_BID_QUANTITY_EXCEEDED_FOR_SINGLE_ORDER(0x79E4L),

    /**
     * Tmov Account Max Offer Quantity Exceeded For Single Order
     */
    TMOV_ACCOUNT_MAX_OFFER_QUANTITY_EXCEEDED_FOR_SINGLE_ORDER(0x79E5L),

    /**
     * Spci Account Order Quantity Exceeded Max Bid Potential Balance
     */
    SPCI_ACCOUNT_ORDER_QUANTITY_EXCEEDED_MAX_BID_POTENTIAL_BALANCE(0x79E6L),

    /**
     * Spvi Account Order Quantity Exceeded Max Offer Potential Balance
     */
    SPVI_ACCOUNT_ORDER_QUANTITY_EXCEEDED_MAX_OFFER_POTENTIAL_BALANCE(0x79E7L),

    /**
     * Sdp Account Order Exceeded Max Financial Potential Balance Due
     */
    SDP_ACCOUNT_ORDER_EXCEEDED_MAX_FINANCIAL_POTENTIAL_BALANCE_DUE(0x79E8L),

    /**
     * Rmkt Account Order Quantity Exceeded Max Market Risk
     */
    RMKT_ACCOUNT_ORDER_QUANTITY_EXCEEDED_MAX_MARKET_RISK(0x79EAL),

    /**
     * Irmkt Account Order Quantity Exceeded Max Incremental Market Risk
     */
    IRMKT_ACCOUNT_ORDER_QUANTITY_EXCEEDED_MAX_INCREMENTAL_MARKET_RISK(0x79EBL),

    /**
     * Spi Account Order Quantity Exceeded Previous Potencial Balance
     */
    SPI_ACCOUNT_ORDER_QUANTITY_EXCEEDED_PREVIOUS_POTENCIAL_BALANCE(0x79ECL),

    /**
     * Std Account Termo Not Allowed Protected Mode Enabled
     */
    STD_ACCOUNT_TERMO_NOT_ALLOWED_PROTECTED_MODE_ENABLED_LINE_CARRYING(0x79EDL),

    /**
     * Spvd Account Order Exceeded Potential Short Uncovered Balance
     */
    SPVD_ACCOUNT_ORDER_EXCEEDED_POTENTIAL_SHORT_UNCOVERED_BALANCE_LINE_CARRYING(0x79EFL),

    /**
     * Mkta Document Buy Sell Symbols Market Not Configured
     */
    MKTA_DOCUMENT_BUYSELL_SYMBOLS_MARKET_NOT_CONFIGURED_LINE_CARRYING(0x7A44L),

    /**
     * Mkta Document Buy Not Allowed For Symbols Market
     */
    MKTA_DOCUMENT_BUY_NOT_ALLOWED_FOR_SYMBOLS_MARKET_LINE_CARRYING(0x7A45L),

    /**
     * Mkta Document Sell Not Allowed For Symbols Market
     */
    MKTA_DOCUMENT_SELL_NOT_ALLOWED_FOR_SYMBOLS_MARKET_LINE_CARRYING(0x7A46L),

    /**
     * Tmox Document Maximum Order Size Not Configured
     */
    TMOX_DOCUMENT_MAXIMUM_ORDER_SIZE_NOT_CONFIGURED(0x7A47L),

    /**
     * Tmoc Document Maximum Order Size Exceeded For Single Order
     */
    TMOC_DOCUMENT_MAXIMUM_ORDER_SIZE_EXCEEDED_FOR_SINGLE_ORDER(0x7A48L),

    /**
     * Tmov Document Maximum Order Size Exceeded For Single Order
     */
    TMOV_DOCUMENT_MAXIMUM_ORDER_SIZE_EXCEEDED_FOR_SINGLE_ORDER(0x7A49L),

    /**
     * Spci Document Order Quantity Exceeded Short Position Per Instrument
     */
    SPCI_DOCUMENT_ORDER_QUANTITY_EXCEEDED_SHORT_POSITION_PER_INSTRUMENT(0x7A4AL),

    /**
     * Spvi Document Order Quantity Exceeded Long Position Per Instrument
     */
    SPVI_DOCUMENT_ORDER_QUANTITY_EXCEEDED_LONG_POSITION_PER_INSTRUMENT(0x7A4BL),

    /**
     * Sdp Document Order Exceeded Cash Settlement Exposure
     */
    SDP_DOCUMENT_ORDER_EXCEEDED_CASH_SETTLEMENT_EXPOSURE(0x7A4CL),

    /**
     * Std Document Order Quantity Exceeded Forward Contracts Exposure
     */
    STD_DOCUMENT_ORDER_QUANTITY_EXCEEDED_FORWARD_CONTRACTS_EXPOSURE(0x7A4DL),

    /**
     * Rmkt Document Order Quantity Exceeded Risk Increase
     */
    RMKT_DOCUMENT_ORDER_QUANTITY_EXCEEDED_RISK_INCREASE(0x7A4EL),

    /**
     * Irmkt Document Order Quantity Exceeded Risk Increase Reducing Mode
     */
    IRMKT_DOCUMENT_ORDER_QUANTITY_EXCEEDED_RISK_INCREASE_REDUCING_MODE(0x7A4FL),

    /**
     * Spi Document Order Quantity Exceeded Long And Short Position Reducing Mode
     */
    SPI_DOCUMENT_ORDER_QUANTITY_EXCEEDED_LONG_AND_SHORT_POSITION_REDUCING_MODE(0x7A50L),

    /**
     * Std Document Termo Not Allowed Protected Mode Enabled
     */
    STD_DOCUMENT_TERMO_NOT_ALLOWED_PROTECTED_MODE_ENABLED_LINE_CARRYING(0x7A51L),

    /**
     * Sfd Document Day Trade Cash Balance Stop Loss Not Configured
     */
    SFD_DOCUMENT_DAY_TRADE_CASH_BALANCE_STOP_LOSS_NOT_CONFIGURED_LINE_CARRYING(0x7A52L),

    /**
     * Spvd Document Order Exceeded Potential Short Uncovered Balance
     */
    SPVD_DOCUMENT_ORDER_EXCEEDED_POTENTIAL_SHORT_UNCOVERED_BALANCE_031315(0x7A53L),

    /**
     * Rmse Document Order Exceeded Risk Increase At Extended Session
     */
    RMSE_DOCUMENT_ORDER_EXCEEDED_RISK_INCREASE_AT_EXTENDED_SESSION_LINE_CARRYING(0x7A54L),

    /**
     * Rmse Document Order Exceeded Risk Increase Of Broker At Extended Session
     */
    RMSE_DOCUMENT_ORDER_EXCEEDED_RISK_INCREASE_OF_BROKER_AT_EXTENDED_SESSION_LINE_CARRYING(0x7A55L),

    /**
     * Mkta Entering Trader Buy Sell Symbols Market Not Configured
     */
    MKTA_ENTERING_TRADER_BUYSELL_SYMBOLS_MARKET_NOT_CONFIGURED_LINE_CARRYING(0x7AA8L),

    /**
     * Mkta Entering Trader Buy Not Allowed For Symbols Market
     */
    MKTA_ENTERING_TRADER_BUY_NOT_ALLOWED_FOR_SYMBOLS_MARKET_LINE_CARRYING(0x7AA9L),

    /**
     * Mkta Entering Trader Sell Not Allowed For Symbols Market
     */
    MKTA_ENTERING_TRADER_SELL_NOT_ALLOWED_FOR_SYMBOLS_MARKET_LINE_CARRYING(0x7AAAL),

    /**
     * Tmox Entering Trader Maximum Order Size Not Configured
     */
    TMOX_ENTERING_TRADER_MAXIMUM_ORDER_SIZE_NOT_CONFIGURED(0x7AABL),

    /**
     * Tmoc Entering Trader Maximum Order Size Exceeded For Single Order
     */
    TMOC_ENTERING_TRADER_MAXIMUM_ORDER_SIZE_EXCEEDED_FOR_SINGLE_ORDER(0x7AACL),

    /**
     * Tmov Entering Trader Maximum Order Size Exceeded For Single Order
     */
    TMOV_ENTERING_TRADER_MAXIMUM_ORDER_SIZE_EXCEEDED_FOR_SINGLE_ORDER(0x7AADL),

    /**
     * Spci Entering Trader Order Quantity Exceeded Short Position Per Instrument
     */
    SPCI_ENTERING_TRADER_ORDER_QUANTITY_EXCEEDED_SHORT_POSITION_PER_INSTRUMENT(0x7AAEL),

    /**
     * Spvi Entering Trader Order Quantity Exceeded Long Position Per Instrument
     */
    SPVI_ENTERING_TRADER_ORDER_QUANTITY_EXCEEDED_LONG_POSITION_PER_INSTRUMENT(0x7AAFL),

    /**
     * Sdp Entering Trader Order Exceeded Cash Settlement Exposure
     */
    SDP_ENTERING_TRADER_ORDER_EXCEEDED_CASH_SETTLEMENT_EXPOSURE(0x7AB0L),

    /**
     * Oms Unexpected Internal Error
     */
    OMS_UNEXPECTED_INTERNAL_ERROR_LINE_CARRYING(0x7B0CL),

    /**
     * Oms Invalid Session Or Symbol
     */
    OMS_INVALID_SESSION_OR_SYMBOL_LINE_CARRYING(0x7B0DL),

    /**
     * Oms Cl Ord Id Cannot Be Empty
     */
    OMS_CLORDID_CANNOT_BE_EMPTY_LINE_CARRYING(0x7B0EL),

    /**
     * Oms Cl Ord Id Is Duplicated
     */
    OMS_CLORDID_IS_DUPLICATED_LINE_CARRYING(0x7B0FL),

    /**
     * Oms Cl Ord Id Not Found
     */
    OMS_CLORDID_NOT_FOUND_LINE_CARRYING(0x7B10L),

    /**
     * Oms Orig Cl Ord Id Cannot Be Empty
     */
    OMS_ORIGCLORDID_CANNOT_BE_EMPTY_LINE_CARRYING(0x7B11L),

    /**
     * Oms Cross Id Cannot Be Empty
     */
    OMS_CROSSID_CANNOT_BE_EMPTY_LINE_CARRYING(0x7B12L),

    /**
     * Oms Cl Ord Id Is Duplicated Within Cross Order
     */
    OMS_CLORDID_IS_DUPLICATED_WITHIN_CROSS_ORDER_LINE_CARRYING(0x7B13L),

    /**
     * Oms Cross Order Modification Is Not Allowed
     */
    OMS_CROSS_ORDER_MODIFICATION_IS_NOT_ALLOWED_LINE_CARRYING(0x7B14L),

    /**
     * Oms Order Id Not Found
     */
    OMS_ORDERID_NOT_FOUND_LINE_CARRYING(0x7B15L),

    /**
     * Oms Order Id Cannot Be Empty
     */
    OMS_ORDERID_CANNOT_BE_EMPTY_LINE_CARRYING(0x7B16L),

    /**
     * Oms Quote Req Id Cannot Be Empty
     */
    OMS_QUOTEREQID_CANNOT_BE_EMPTY_LINE_CARRYING(0x7B17L),

    /**
     * Oms Quote Req Id Is Duplicated
     */
    OMS_QUOTEREQID_IS_DUPLICATED_LINE_CARRYING(0x7B18L),

    /**
     * Oms Quote Req Id Not Found
     */
    OMS_QUOTEREQID_NOT_FOUND_LINE_CARRYING(0x7B19L),

    /**
     * Oms Quote Id Cannot Be Empty
     */
    OMS_QUOTEID_CANNOT_BE_EMPTY_LINE_CARRYING(0x7B1AL),

    /**
     * Oms In Flight Modification Is Not Allowed
     */
    OMS_INFLIGHT_MODIFICATION_IS_NOT_ALLOWED_LINE_CARRYING(0x7B21L),

    /**
     * Oms Side Modification Is Not Allowed
     */
    OMS_SIDE_MODIFICATION_IS_NOT_ALLOWED_LINE_CARRYING(0x7B22L),

    /**
     * Oms Entering Firm Modification Is Not Allowed
     */
    OMS_ENTERING_FIRM_MODIFICATION_IS_NOT_ALLOWED_LINE_CARRYING(0x7B23L),

    /**
     * Oms Account Modification On Dma Order Is Not Allowed
     */
    OMS_ACCOUNT_MODIFICATION_ON_DMA_ORDER_IS_NOT_ALLOWED_LINE_CARRYING(0x7B24L),

    /**
     * Oms Account Information Missing On Non Dma Order
     */
    OMS_ACCOUNT_INFORMATION_MISSING_ON_NONDMA_ORDER_LINE_CARRYING(0x7B25L),

    /**
     * Oms Entering Trader Modification On Non Dma Order Is Not Allowed
     */
    OMS_ENTERING_TRADER_MODIFICATION_ON_NONDMA_ORDER_IS_NOT_ALLOWED_LINE_CARRYING(0x7B26L),

    /**
     * Oms Received Execution Report Rejection For An Active Order
     */
    OMS_RECEIVED_EXECUTION_REPORT_REJECTION_FOR_AN_ACTIVE_ORDER_LINE_CARRYING(0x7B27L),

    /**
     * Field Missing Or Incorrect
     */
    FIELD_MISSING_OR_INCORRECT(0x7D00L),

    /**
     * Li Ne Not Available Or Busy
     */
    LINE_NOT_AVAILABLE_OR_BUSY(0x7D01L),

    /**
     * Li Ne Internal Error
     */
    LINE_INTERNAL_ERROR(0x7D02L),

    /**
     * Li Ne Recovering Or Starting Up
     */
    LINE_RECOVERING_OR_STARTING_UP(0x7D03L),

    /**
     * Internal Gateway Error Message Forwarding Failure
     */
    INTERNAL_GATEWAY_ERROR_MESSAGE_FORWARDING_FAILURE(0x7D04L),

    /**
     * Invalid Quantity
     */
    INVALID_QUANTITY(0x7D05L),

    /**
     * Duplicate Order
     */
    DUPLICATE_ORDER(0x7D06L),

    /**
     * Missing Account Field
     */
    MISSING_ACCOUNT_FIELD(0x7D07L),

    /**
     * Unknown Account
     */
    UNKNOWN_ACCOUNT(0x7D08L),

    /**
     * Unknown Firm Id For Routing
     */
    UNKNOWN_FIRMID_FOR_ROUTING(0x7D09L),

    /**
     * Duplicate Firm Id
     */
    DUPLICATE_FIRMID(0x7D0AL),

    /**
     * Duplicate Sender Location
     */
    DUPLICATE_SENDER_LOCATION(0x7D0BL),

    /**
     * Duplicate Entering Trader
     */
    DUPLICATE_ENTERING_TRADER(0x7D0CL),

    /**
     * Firm Or Trader Is Missing In Non Dma Order
     */
    FIRM_OR_TRADER_IS_MISSING_IN_NONDMA_ORDER(0x7D0DL),

    /**
     * Firm Or Account Is Missing In Dma Order
     */
    FIRM_OR_ACCOUNT_IS_MISSING_IN_DMA_ORDER(0x7D0EL),

    /**
     * Same Participants On Both Sides Or Invalid Sides
     */
    SAME_PARTICIPANTS_ON_BOTH_SIDES_OR_INVALID_SIDES(0x7D0FL),

    /**
     * Buy Side And Sell Side Having Different Firm I Ds
     */
    BUY_SIDE_AND_SELL_SIDE_HAVING_DIFFERENT_FIRMIDS(0x7D10L),

    /**
     * Buy Side And Sell Side Trading Different Assets
     */
    BUY_SIDE_AND_SELL_SIDE_TRADING_DIFFERENT_ASSETS(0x7D11L),

    /**
     * Invalid Price
     */
    INVALID_PRICE_032018(0x7D12L),

    /**
     * Li Ne Overloaded
     */
    LINE_OVERLOADED(0x7D13L),

    /**
     * Li Ne Administratively Blocked
     */
    LINE_ADMINISTRATIVELY_BLOCKED(0x7D14L),

    /**
     * Invalid Price
     */
    INVALID_PRICE_032021(0x7D15L),

    /**
     * System Overloaded
     */
    SYSTEM_OVERLOADED(0x7D16L),

    /**
     * System Error
     */
    SYSTEM_ERROR(0x7D17L),

    /**
     * Throttle Limit Reached
     */
    THROTTLE_LIMIT_REACHED(0x80E8L),

    /**
     * Invalid Security Id
     */
    INVALID_SECURITY_ID(0x80E9L),

    /**
     * Unknown Market Segment Id
     */
    UNKNOWN_MARKET_SEGMENT_ID(0x80EAL),

    /**
     * Field Missing Or Incorrect
     */
    FIELD_MISSING_OR_INCORRECT_BINARY_GATEWAY(0x80EBL),

    /**
     * System Error
     */
    SYSTEM_ERROR_BINARY_GATEWAY(0x811AL);

    private static final OrdRejReason[] VALUES = values();

    private final long wire;

    OrdRejReason(long wire) {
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
    public static OrdRejReason get(long wire) {
        for (OrdRejReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
