package omi.flyweights.eurex.t7.eti.fbe.v15_0.enums;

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
     * Invalid underlying price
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
     * Entitlement not assigned for underlying
     */
    ENTITLEMENT_NOT_ASSIGNED_FOR_UNDERLYING(0x77L),

    /**
     * Instrument is currently not tradeable on book
     */
    CURRENTLY_NOT_TRADEABLE_ON_BOOK(0x7CL),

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
     * Book-or-Cancel quote type
     */
    BOOK_OR_CANCEL(0x80L),

    /**
     * Instrument state does not allow processing
     */
    CANT_PROC_IN_CURR_INSTR_STATE(0x83L),

    /**
     * Invalid quote type
     */
    INVALID_QUOTE_TYPE(0x86L),

    /**
     * Trading indication running for trader
     */
    TRADING_INDICATION_RUNNING_FOR_TRADER(0x8FL),

    /**
     * On-Book trading disabled for instrument type
     */
    ON_BOOK_TRADING_DISABLED_FOR_INSTRUMENT_TYPE(0x90L),

    /**
     * Liquidity provider protection bid side cancelled
     */
    LIQUIDITY_PROVIDER_PROTECTION_BID_SIDE_CANCELLED(0x93L),

    /**
     * Liquidity provider protection ask side cancelled
     */
    LIQUIDITY_PROVIDER_PROTECTION_ASK_SIDE_CANCELLED(0x94L),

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
     * Too many orders and quotes in order book
     */
    TOO_MANY_ORDERS_AND_QUOTES_IN_ORDER_BOOK(0xA3L),

    /**
     * Contract cannot be traded due to insufficient eligibility
     */
    CONTRACT_CANNOT_BE_TRADED_DUE_TO_INSUFFICIENT_ELIGIBILITY(0xA6L),

    /**
     * the VF underlying price timed out, rejection of quote
     */
    UNDERLYING_PRICE_TIMEOUT(0xA7L),

    /**
     * the BU is suspended due to an ARP level 3 soft breach
     */
    BU_SUSPEND_ARP_LEVEL_3_SOFT_BREACH(0xA8L),

    /**
     * incoming quote pair rejected due to no clearing product assignment
     */
    NO_CLEARING_PRODUCT_ASSIGNMENT(0xA9L),

    /**
     * Value exceeds Product specific limit
     */
    VALUE_LIMIT_EXCEEDED_PRODUCT(0xAAL),

    /**
     * D-2 Order Cancellation
     */
    D2_ORDER_CANCELLATION(0xABL),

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
