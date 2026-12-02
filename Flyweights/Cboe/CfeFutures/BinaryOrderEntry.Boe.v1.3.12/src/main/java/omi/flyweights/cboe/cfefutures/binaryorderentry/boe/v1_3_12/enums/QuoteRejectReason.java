package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums;

/**
 * Reason for rejection of an entire Quote Update message by the matching engine. If an error is indicated, then no quotes were entered or updated. QuoteCnt will be 0. &lt;space&gt; = Success See Quote Reason Codes for a list of possible quote reject codes. Additional reasons may be added in the future without warning.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteRejectReason {

    /**
     * Invalid EFID (ClearingFirm)
     */
    INVALID_EFID('C'),

    /**
     * Invalid WashId
     */
    INVALID_WASH_ID('D'),

    /**
     * Not enabled for quotes
     */
    NOT_ENABLED_FOR_QUOTES('F'),

    /**
     * Incorrect data center
     */
    INCORRECT_DATA_CENTER('I'),

    /**
     * Message rate threshold
     */
    MESSAGE_RATE_THRESHOLD('K'),

    /**
     * Invalid QuoteCnt
     */
    INVALID_QUOTE_CNT('L'),

    /**
     * Symbols not on same matching engine
     */
    SYMBOLS_NOT_ON_SAME_MATCHING_ENGINE('M'),

    /**
     * Invalid ManualOrderIndicator
     */
    INVALID_MANUAL_ORDER_INDICATOR('O'),

    /**
     * Invalid QuoteUpdateID
     */
    INVALID_QUOTE_UPDATE_ID('Q'),

    /**
     * Futures root does not match across quotes
     */
    FUTURES_ROOT_DOES_NOT_MATCH_ACROSS_QUOTES('R'),

    /**
     * Symbol not found
     */
    SYMBOL_NOT_FOUND('S'),

    /**
     * Invalid WashPreventType
     */
    INVALID_WASH_PREVENT_TYPE('W'),

    /**
     * Admin
     */
    ADMIN('a'),

    /**
     * Invalid Capacity
     */
    INVALID_CAPACITY('c'),

    /**
     * Invalid OEOID (Order Entry Operator Id)
     */
    INVALID_OEOID('e'),

    /**
     * Risk management EFID or Custom Group ID level
     */
    RISK_MANAGEMENT_EFID_OR_CUSTOM_GROUP_ID_LEVEL('f'),

    /**
     * Invalid CtiCode
     */
    INVALID_CTI_CODE('i'),

    /**
     * Invalid WashMethod
     */
    INVALID_WASH_METHOD('m'),

    /**
     * Exceedes max notional value per order
     */
    EXCEEDES_MAX_NOTIONAL_VALUE_PER_ORDER('n'),

    /**
     * Invalid Open/Close
     */
    INVALID_OPEN_CLOSE('o'),

    /**
     * Risk management product level
     */
    RISK_MANAGEMENT_PRODUCT_LEVEL('p'),

    /**
     * Invalid Remove
     */
    INVALID_REMOVE('r'),

    /**
     * Invalid Side
     */
    INVALID_SIDE('s'),

    /**
     * Symbol range unreachable
     */
    SYMBOL_RANGE_UNREACHABLE('u'),

    /**
     * Exceedes max size per order
     */
    EXCEEDES_MAX_SIZE_PER_ORDER('x'),

    /**
     * Quote received by CFE during replay
     */
    QUOTE_RECEIVED_BY_CFE_DURING_REPLAY('y'),

    /**
     * Invalid SizeModifier
     */
    INVALID_SIZE_MODIFIER('z');

    private static final QuoteRejectReason[] BY_WIRE = new QuoteRejectReason[256];

    static {
        for (QuoteRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuoteRejectReason(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static QuoteRejectReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
