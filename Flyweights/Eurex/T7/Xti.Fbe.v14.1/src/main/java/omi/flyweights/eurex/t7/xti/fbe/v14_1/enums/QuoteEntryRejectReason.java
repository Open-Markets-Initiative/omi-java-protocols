package omi.flyweights.eurex.t7.xti.fbe.v14_1.enums;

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
     * Bid value exceeds limit
     */
    BID_VALUE_EXCEEDS_LIMIT(0x78L),

    /**
     * Ask value exceeds limit
     */
    ASK_VALUE_EXCEEDS_LIMIT(0x79L),

    /**
     * Instrument cannot be traded by Business Unit
     */
    NOT_TRADEABLE_FOR_BUSINESS_UNIT(0x7AL),

    /**
     * Quantity exceeds trader specific limit
     */
    QUANTITY_LIMIT_EXCEEDED(0x7DL),

    /**
     * Value exceeds trader specific limit
     */
    VALUE_LIMIT_EXCEEDED(0x7EL),

    /**
     * Invalid quote spread
     */
    INVALID_QUOTE_SPREAD(0x7FL),

    /**
     * Instrument state does not allow processing
     */
    CANT_PROC_IN_CURR_INSTR_STATE(0x83L),

    /**
     * Invalid quote type
     */
    INVALID_QUOTE_TYPE(0x86L),

    /**
     * PWT Quote not allowed in current state
     */
    PWT_QUOTE_NOT_ALLOWED_IN_CURRENT_STATE(0x87L),

    /**
     * Standard Quote not allowed in current state
     */
    STANDARD_QUOTE_NOT_ALLOWED_IN_CURRENT_STATE(0x88L),

    /**
     * PWT Quote not allowed with crossed book
     */
    PWT_QUOTE_NOT_ALLOWED_WITH_CROSSED_BOOK(0x89L),

    /**
     * Ask side quote not allowed
     */
    ASK_SIDE_QUOTE_NOT_ALLOWED(0x8AL),

    /**
     * Ask side quote with qty not allowed
     */
    ASK_SIDE_QUOTE_WITH_QTY_NOT_ALLOWED(0x8BL),

    /**
     * Invalid change liquidity provision session
     */
    INVALID_CHANGE_LP_SESSION(0x8CL),

    /**
     * On-Book trading disabled for instrument type
     */
    ON_BOOK_TRADING_DISABLED_FOR_INSTRUMENT_TYPE(0x90L),

    /**
     * LP licence not assigned
     */
    LP_LICENCE_NOT_ASSIGNED(0x91L),

    /**
     * SP licence not assigned
     */
    SP_LICENCE_NOT_ASSIGNED(0x92L),

    /**
     * Liquidity provider protection bid side cancelled
     */
    LIQUIDITY_PROVIDER_PROTECTION_BID_SIDE_CANCELLED(0x93L),

    /**
     * Liquidity provider protection ask side cancelled
     */
    LIQUIDITY_PROVIDER_PROTECTION_ASK_SIDE_CANCELLED(0x94L),

    /**
     * Quantity exceeds instrument specific limit
     */
    QUANTITY_LIMIT_EXCEEDED_INSTRUMENT(0x95L),

    /**
     * Value exceeds instrument specific limit
     */
    VALUE_LIMIT_EXCEEDED_INSTRUMENT(0x96L),

    /**
     * Issuer is stopped
     */
    ISSUER_STOPPED(0x97L),

    /**
     * Rejection of matching quote as QRS order would be partially executed
     */
    PARTIAL_EXEC_OF_QRS_ORDER(0x98L),

    /**
     * Matching quote is not allowed in current instrument state
     */
    MATCHING_QUOTE_NOT_ALLOWED_IN_CURRENT_STATE(0x99L),

    /**
     * Quote entry outside quoting period not allowed
     */
    OUTSIDE_QUOTING_PERIOD(0x9BL),

    /**
     * Match price resulting from entry of the matching quote is not a valid price step
     */
    MATCH_PRICE_NOT_ON_PRICE_STEP(0x9CL),

    /**
     * Quantity exceeds transaction size limit
     */
    QUANTITY_LIMIT_EXCEEDS_TSL(0xA1L),

    /**
     * Invalid TradingSessionSubID for instrument
     */
    INVALID_TRADING_SESSION_SUB_ID_FOR_INSTRUMENT(0xA2L),

    /**
     * Too many orders and quotes in order book
     */
    TOO_MANY_ORDERS_AND_QUOTES_IN_ORDER_BOOK(0xA3L),

    /**
     * Instrument is an inactive cover
     */
    INACTIVE_COVER(0xA4L),

    /**
     * Indicative quote is not allowed in current state.
     */
    INDICATIVE_QUOTE_NOT_ALLOWED_IN_CURRENT_STATE(0xA5L),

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
