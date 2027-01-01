package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the QuoteEntryRejectReason values.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteEntryRejectReason {

    /**
     * Unknown security
     */
    UNKNOWN_SECURITY(0x1L),

    /**
     * Duplicate quote
     */
    DUPLICATE_QUOTE(0x6L),

    /**
     * Invalid price
     */
    INVALID_PRICE(0x8L),

    /**
     * Reference price not available
     */
    NO_REFERENCE_PRICE_AVAILABLE(0x10L),

    /**
     * Single sided quotes not allowed
     */
    NO_SINGLE_SIDED_QUOTES(0x64L),

    /**
     * Invalid usage of quoting model
     */
    INVALID_QUOTING_MODEL(0x67L),

    /**
     * Invalid size
     */
    INVALID_SIZE(0x6AL),

    /**
     * Invalid underlying leg price
     */
    INVALID_UNDERLYING_PRICE(0x6BL),

    /**
     * Bid price not reasonable
     */
    BID_PRICE_NOT_REASONABLE(0x6CL),

    /**
     * Ask price not reasonable
     */
    ASK_PRICE_NOT_REASONABLE(0x6DL),

    /**
     * Bid price exceeds extended price range
     */
    BID_PRICE_EXCEEDS_RANGE(0x6EL),

    /**
     * Ask price exceeds extended price range
     */
    ASK_PRICE_EXCEEDS_RANGE(0x6FL),

    /**
     * Instrument state freeze
     */
    INSTRUMENT_STATE_FREEZE(0x73L),

    /**
     * Deletion already pending
     */
    DELETION_ALREADY_PENDING(0x74L),

    /**
     * Fuse Box violation on session level
     */
    PRE_TRADE_RISK_SESSION_LIMIT_EXCEEDED(0x75L),

    /**
     * Fuse Box violation on BU level
     */
    PRE_TRADE_RISK_BU_LIMIT_EXCEEDED(0x76L),

    /**
     * Instrument state does not allow processing
     */
    CANT_PROC_IN_CURR_INSTR_STATE(0x83L),

    /**
     * Location id is not set
     */
    LOCATION_ID_NOT_SET(0x84L),

    /**
     * Client code is not set
     */
    CLIENT_CODE_NOT_SET(0x85L),

    /**
     * Client code cannot be modified
     */
    CLIENT_CANNOT_BE_MODIFIED(0x86L),

    /**
     * Client type not set
     */
    CLIENT_TYPE_NOT_SET(0x87L),

    /**
     * Invalid value in client code for client type own
     */
    INVALID_CLIENT_CODE_FOR_CLIENT_TYPE_OWN(0x88L),

    /**
     * Own client type orders are not allowed for 4L/6L instrument id
     */
    OWN_CLIENT_TYPE_NOT_ALLOWED(0x89L),

    /**
     * Message tag not set
     */
    MESSAGE_TAG_NOT_SET(0x8AL),

    /**
     * Price beyond circuit limit
     */
    PRICE_BEYOND_CIRCUIT_LIMIT(0x8BL),

    /**
     * Quantity not a multiple of lot size
     */
    QUANTITY_NOT_A_MULTIPLE_OF_LOT_SIZE(0x8CL),

    /**
     * Quotes not allowed in RRM
     */
    QUOTES_NOT_ALLOWED_IN_RRM(0x8DL),

    /**
     * Amount exceeds TVL
     */
    AMOUNT_EXCEEDS_TVL(0x8EL),

    /**
     * Quotes not allowed in auction
     */
    QUOTES_NOT_ALLOWED_IN_AUCTION(0x8FL),

    /**
     * Client code debarred
     */
    CLIENT_CODE_DEBARRED(0x90L),

    /**
     * Price not a multiple of tick size
     */
    PRICE_NOT_MULTIPLE_OF_TICK_SIZE(0x91L),

    /**
     * Quotes not allowed in post closing
     */
    QUOTES_NOT_ALLOWED_IN_POST_CLOSING(0x92L),

    /**
     * Participant code cannot be modified
     */
    PARTICIPANT_CODE_CANNOT_BE_MODIFIED(0x93L),

    /**
     * Client type cannot be modified
     */
    CLIENT_TYPE_CANNOT_BE_MODIFIED(0x94L),

    /**
     * Quoting not allowed
     */
    QUOTING_NOT_ALLOWED(0x95L),

    /**
     * Invalid participant code
     */
    INVALID_PARTICIPANT_CODE(0x96L),

    /**
     * Price band not set
     */
    PRICE_BAND_NOT_SET(0x97L),

    /**
     * Tick size not set
     */
    TICK_SIZE_NOT_SET(0x98L),

    /**
     * Client type not allowed
     */
    CLIENT_TYPE_NOT_ALLOWED(0x99L),

    /**
     * Value less than 5000
     */
    INVALID_VALUE(0x9AL),

    /**
     * Client Code not allowed to trade in Trading Restriction Window- PIT
     */
    CLIENT_CODE_NOT_ALLOWED_TO_TRADE_IN_TRADING_RESTRICTION_WINDOW_PIT(0x9BL),

    /**
     * Deactivated vide SEBI cir dtd 29-07-22
     */
    DEACTIVATED_VIDE_SEBI_CIR_DTD_290722(0x9CL),

    /**
     * Bid price not in LPP range
     */
    BID_PRICE_NOT_IN_LPP_RANGE(0x9DL),

    /**
     * Ask price not in LPP range
     */
    ASK_PRICE_NOT_IN_LPP_RANGE(0x9EL),

    /**
     * Price Level Quantity Exceeded
     */
    PRICE_LEVEL_QUANTITY_EXCEEDED(0x9FL),

    /**
     * No Value
     */
    NO_VALUE(0xFFFFFFFFL);

    private static final QuoteEntryRejectReason[] VALUES = values();

    private final long wire;

    QuoteEntryRejectReason(long wire) {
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
    public static QuoteEntryRejectReason get(long wire) {
        for (QuoteEntryRejectReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
