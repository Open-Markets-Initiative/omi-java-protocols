package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums;

/**
 * Reason for a cancel rejection. See Reason Codes (§ 7.1, p. 196) for a list of possible reasons.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelRejectReason {

    /**
     * Admin
     */
    ADMIN('A'),

    /**
     * Duplicate Identifier (e.g., ClOrdID)
     */
    DUPLICATE_IDENTIFIER('D'),

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Incorrect Data Center
     */
    INCORRECT_DATA_CENTER('I'),

    /**
     * Too late to cancel
     */
    TOO_LATE_TO_CANCEL('J'),

    /**
     * Order Rate Threshold Exceeded
     */
    ORDER_RATE_THRESHOLD_EXCEEDED('K'),

    /**
     * Price Exceeds Cross Range
     */
    PRICE_EXCEEDS_CROSS_RANGE('L'),

    /**
     * Liquidity Available Exceeds Order Size
     */
    LIQUIDITY_AVAILABLE_EXCEEDS_ORDER_SIZE('M'),

    /**
     * Ran Out of Liquidity to Execute Against
     */
    RAN_OUT_OF_LIQUIDITY_TO_EXECUTE_AGAINST('N'),

    /**
     * ClOrdID Doesn’t Match a Known Order
     */
    CL_ORD_ID_DOESNT_MATCH_A_KNOWN_ORDER('O'),

    /**
     * Can’t Modify an Order That is Pending Fill
     */
    CANT_MODIFY_AN_ORDER_THAT_IS_PENDING_FILL('P'),

    /**
     * Waiting For First Trade
     */
    WAITING_FOR_FIRST_TRADE('Q'),

    /**
     * User Requested
     */
    USER_REQUESTED('U'),

    /**
     * Would Wash
     */
    WOULD_WASH('V'),

    /**
     * Add Liquidity Only Order Would Remove
     */
    ADD_LIQUIDITY_ONLY_ORDER_WOULD_REMOVE('W'),

    /**
     * Order Expired
     */
    ORDER_EXPIRED('X'),

    /**
     * Symbol Not Supported
     */
    SYMBOL_NOT_SUPPORTED('Y'),

    /**
     * Unforeseen Reason
     */
    UNFORESEEN_REASON('Z'),

    /**
     * Risk Management Trading Firm Level
     */
    RISK_MANAGEMENT_TRADING_FIRM_LEVEL('f'),

    /**
     * Market Access Risk Limit Exceeded
     */
    MARKET_ACCESS_RISK_LIMIT_EXCEEDED('m'),

    /**
     * Max Open Orders Count Exceeded
     */
    MAX_OPEN_ORDERS_COUNT_EXCEEDED('o'),

    /**
     * Reserve Reload
     */
    RESERVE_RELOAD('r'),

    /**
     * Risk Management Symbol Level
     */
    RISK_MANAGEMENT_SYMBOL_LEVEL('s'),

    /**
     * Crossed Market
     */
    CROSSED_MARKET('x'),

    /**
     * Order Received by Cboe During Replay
     */
    ORDER_RECEIVED_BY_CBOE_DURING_REPLAY('y'),

    /**
     * Risk Management Trading Firm Group Level
     */
    RISK_MANAGEMENT_TRADING_FIRM_GROUP_LEVEL('+'),

    /**
     * Session End
     */
    SESSION_END('z');

    private static final CancelRejectReason[] BY_WIRE = new CancelRejectReason[256];

    static {
        for (CancelRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelRejectReason(char wire) {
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
    public static CancelRejectReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
