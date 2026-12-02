package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums;

/**
 * Reason for a modify rejection. See ‘Section 8 – Reason Codes’ for a list of possible reasons.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ModifyRejectReason {

    /**
     * Admin
     */
    ADMIN('A'),

    /**
     * Unknown maturity date
     */
    UNKNOWN_MATURITY_DATE('B'),

    /**
     * Unknown product name
     */
    UNKNOWN_PRODUCT_NAME('C'),

    /**
     * Duplicate identifier (e.g., ClOrdID)
     */
    DUPLICATE_IDENTIFIER('D'),

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Incorrect data center
     */
    INCORRECT_DATA_CENTER('I'),

    /**
     * Too late to cancel
     */
    TOO_LATE_TO_CANCEL('J'),

    /**
     * Order rate threshold exceeded
     */
    ORDER_RATE_THRESHOLD_EXCEEDED('K'),

    /**
     * Liquidity available exceeds order size
     */
    LIQUIDITY_AVAILABLE_EXCEEDS_ORDER_SIZE('M'),

    /**
     * Ran out of liquidity to execute against
     */
    RAN_OUT_OF_LIQUIDITY_TO_EXECUTE_AGAINST('N'),

    /**
     * ClOrdID doesn’t match a known order
     */
    CL_ORD_ID_DOESNT_MATCH_A_KNOWN_ORDER('O'),

    /**
     * can’t modify an order that is pending
     */
    CANT_MODIFY_AN_ORDER_THAT_IS_PENDING('P'),

    /**
     * User requested
     */
    USER_REQUESTED('U'),

    /**
     * Would wash
     */
    WOULD_WASH('V'),

    /**
     * Order expired
     */
    ORDER_EXPIRED('X'),

    /**
     * Symbol not supported
     */
    SYMBOL_NOT_SUPPORTED('Y'),

    /**
     * Unforeseen reason
     */
    UNFORESEEN_REASON('Z'),

    /**
     * Order persisted
     */
    ORDER_PERSISTED('h'),

    /**
     * Risk management EFID level or custom group ID level
     */
    RISK_MANAGEMENT_EFID_LEVEL_OR_CUSTOM_GROUP_ID_LEVEL('f'),

    /**
     * Market access risk limit exceeded
     */
    MARKET_ACCESS_RISK_LIMIT_EXCEEDED('m'),

    /**
     * Risk management configuration is insufficient
     */
    RISK_MANAGEMENT_CONFIGURATION_IS_INSUFFICIENT('n'),

    /**
     * Max open orders count exceeded
     */
    MAX_OPEN_ORDERS_COUNT_EXCEEDED('o'),

    /**
     * Risk management product level
     */
    RISK_MANAGEMENT_PRODUCT_LEVEL('s'),

    /**
     * Order received by CFE during replay
     */
    ORDER_RECEIVED_BY_CFE_DURING_REPLAY('y'),

    /**
     * Session end
     */
    SESSION_END('z');

    private static final ModifyRejectReason[] BY_WIRE = new ModifyRejectReason[256];

    static {
        for (ModifyRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ModifyRejectReason(char wire) {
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
    public static ModifyRejectReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
