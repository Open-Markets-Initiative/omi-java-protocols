package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_38.enums;

/**
 * Reason for the quote rejection
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteRejectReason {

    /**
     * Invalid Efid
     */
    INVALID_EFID('C'),

    /**
     * Invalid Wash Id
     */
    INVALID_WASH_ID('D'),

    /**
     * Not Enabled For Quotes
     */
    NOT_ENABLED_FOR_QUOTES('F'),

    /**
     * Incorrect Data Center
     */
    INCORRECT_DATA_CENTER('I'),

    /**
     * Order Rate Threshold Exceeded
     */
    MESSAGE_RATE_THRESHOLD('K'),

    /**
     * Invalid Quote Cnt
     */
    INVALID_QUOTE_CNT('L'),

    /**
     * Symbols Not On Same Matching Engine
     */
    SYMBOLS_NOT_ON_SAME_MATCHING_ENGINE('M'),

    /**
     * Invalid Manual Order Indicator
     */
    INVALID_MANUAL_ORDER_INDICATOR('O'),

    /**
     * Invalid Quote Update Id
     */
    INVALID_QUOTE_UPDATE_ID('Q'),

    /**
     * Futures Root Does Not Match Across Quotes
     */
    FUTURES_ROOT_DOES_NOT_MATCH_ACROSS_QUOTES('R'),

    /**
     * Symbol Not Found
     */
    SYMBOL_NOT_FOUND('S'),

    /**
     * Symbol Range Unreachable
     */
    SYMBOL_RANGE_UNREACHABLE('U'),

    /**
     * Invalid Wash Prevent Type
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
     * Close Only
     */
    CLOSE_ONLY('d'),

    /**
     * Invalid Oeoid
     */
    INVALID_OEOID('e'),

    /**
     * Risk Management Mpid Or Custom Group Id Level
     */
    RISK_MANAGEMENT_EFID_OR_CUSTOM_GROUP_ID_LEVEL('f'),

    /**
     * Invalid Cti Code
     */
    INVALID_CTI_CODE('i'),

    /**
     * Invalid Wash Method
     */
    INVALID_WASH_METHOD('m'),

    /**
     * Exceeds Max Notional Value Per Order
     */
    EXCEEDS_MAX_NOTIONAL_VALUE_PER_ORDER('n'),

    /**
     * Invalid Open Close
     */
    INVALID_OPEN_CLOSE('o'),

    /**
     * Invalid Remove
     */
    INVALID_REMOVE('r'),

    /**
     * Invalid Side
     */
    INVALID_SIDE('s'),

    /**
     * Limit Up Limit Down Luld
     */
    LIMIT_UP_LIMIT_DOWN_LULD('u'),

    /**
     * Exceeds Max Size Per Order
     */
    EXCEEDS_MAX_SIZE_PER_ORDER('x'),

    /**
     * Order Received By Cfe During Replay
     */
    QUOTE_RECEIVED_BY_CFE_DURING_REPLAY('y'),

    /**
     * Invalid Size Modifier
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
