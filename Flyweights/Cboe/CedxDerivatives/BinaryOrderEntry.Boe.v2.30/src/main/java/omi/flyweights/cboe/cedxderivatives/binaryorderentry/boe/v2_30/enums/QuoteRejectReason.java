package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_30.enums;

/**
 * Reason for rejection of an entire Quote Up- date message by the matching engine. If an error is indicated, then no quotes were entered or updated. QuoteCnt will be 0. &lt;space&gt; = Success See Quote Reason Codes (§ 7.2, p. 197) for a list of possible quote reject codes. Additional reasons may be added in the future without warning.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteRejectReason {

    /**
     * Invalid ClearingFirm
     */
    INVALID_CLEARING_FIRM('C'),

    /**
     * Invalid WashId
     */
    INVALID_WASH_ID('D'),

    /**
     * Not enabled for quotes
     */
    NOT_ENABLED_FOR_QUOTES('F'),

    /**
     * Incorrect Data Center
     */
    INCORRECT_DATA_CENTER('I'),

    /**
     * Invalid QuoteCnt
     */
    INVALID_QUOTE_CNT('L'),

    /**
     * Symbols not on same matching engine
     */
    SYMBOLS_NOT_ON_SAME_MATCHING_ENGINE('M'),

    /**
     * Invalid PostingInstruction
     */
    INVALID_POSTING_INSTRUCTION('P'),

    /**
     * Invalid QuoteUpdateID
     */
    INVALID_QUOTE_UPDATE_ID('Q'),

    /**
     * Product Code does not match across quotes
     */
    PRODUCT_CODE_DOES_NOT_MATCH_ACROSS_QUOTES('R'),

    /**
     * Symbol not found
     */
    SYMBOL_NOT_FOUND('S'),

    /**
     * Symbol range unreachable
     */
    SYMBOL_RANGE_UNREACHABLE('U'),

    /**
     * Invalid WashPreventType
     */
    INVALID_WASH_PREVENT_TYPE('W'),

    /**
     * Admin
     */
    ADMIN('a'),

    /**
     * Invalid AccountType
     */
    INVALID_ACCOUNT_TYPE('b'),

    /**
     * Invalid Capacity
     */
    INVALID_CAPACITY('c'),

    /**
     * Risk Management Trading Firm Level
     */
    RISK_MANAGEMENT_TRADING_FIRM_LEVEL('f'),

    /**
     * Liquidity Provision quotes require active LPP registration for product
     */
    LIQUIDITY_PROVISION_QUOTES_REQUIRE_ACTIVE_LPP_REGISTRATION_FOR_PRODUCT('l'),

    /**
     * Invalid WashMethod
     */
    INVALID_WASH_METHOD('m'),

    /**
     * Exceed max notional value per order
     */
    EXCEED_MAX_NOTIONAL_VALUE_PER_ORDER('n'),

    /**
     * Invalid OpenClose
     */
    INVALID_OPEN_CLOSE('o'),

    /**
     * Invalid Side
     */
    INVALID_SIDE('s'),

    /**
     * Invalid EU Record Keeping info, such as OrderOrigination, AlgorithmicIndicator, LiquidityProvision,
     */
    INVALID_EU_RECORD_KEEPING_INFO_SUCH_AS_ORDER_ORIGINATION_ALGORITHMIC_INDICATOR_LIQUIDITY_PROVISION('v'),

    /**
     * Exceed max size per order
     */
    EXCEED_MAX_SIZE_PER_ORDER('x'),

    /**
     * Quote Received by Cboe During Replay
     */
    QUOTE_RECEIVED_BY_CBOE_DURING_REPLAY('y'),

    /**
     * Session End
     */
    SESSION_END('z');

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
