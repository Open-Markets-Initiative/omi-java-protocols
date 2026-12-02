package omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.enums;

/**
 * Reason for rejection of an entire Quote Update message by the matching engine. If an error is indicated, then no quotes were entered or updated. QuoteCnt will be 0.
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
     * Invalid Session Eligibility
     */
    INVALID_SESSION_ELIGIBILITY('E'),

    /**
     * Not Enabled For Quotes
     */
    NOT_ENABLED_FOR_QUOTES('F'),

    /**
     * Incorrect Data Center
     */
    INCORRECT_DATA_CENTER('I'),

    /**
     * Invalid Quote Cnt
     */
    INVALID_QUOTE_CNT('L'),

    /**
     * Symbols Not On Same Matching Engine
     */
    SYMBOLS_NOT_ON_SAME_MATCHING_ENGINE('M'),

    /**
     * Invalid Posting Instruction
     */
    INVALID_POSTING_INSTRUCTION('P'),

    /**
     * Invalid Quote Update Id
     */
    INVALID_QUOTE_UPDATE_ID('Q'),

    /**
     * Risk Root Does Not Match Across Quotes
     */
    RISK_ROOT_DOES_NOT_MATCH_ACROSS_QUOTES('R'),

    /**
     * Symbol Not Found
     */
    SYMBOL_NOT_FOUND('S'),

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
     * Risk Management Efid Or Custom Group Id Level
     */
    RISK_MANAGEMENT_EFID_OR_CUSTOM_GROUP_ID_LEVEL('f'),

    /**
     * Invalid Wash Method
     */
    INVALID_WASH_METHOD('m'),

    /**
     * Invalid Open Close
     */
    INVALID_OPEN_CLOSE('o'),

    /**
     * Risk Management Risk Root Level
     */
    RISK_MANAGEMENT_RISK_ROOT_LEVEL('p'),

    /**
     * Invalid Remove
     */
    INVALID_REMOVE('r'),

    /**
     * Invalid Side
     */
    INVALID_SIDE('s'),

    /**
     * Symbol Range Unreachable
     */
    SYMBOL_RANGE_UNREACHABLE('u'),

    /**
     * Quote Received By Cboe During Replay
     */
    QUOTE_RECEIVED_BY_CBOE_DURING_REPLAY('y'),

    /**
     * Message unable to be sent to Matching Engine
     */
    MESSAGE_UNABLE_TO_BE_SENT_TO_MATCHING_ENGINE('U');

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
