package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_38.enums;

/**
 * Reason for the mass cancel rejection
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MassCancelRejectReason {

    /**
     * Admin
     */
    ADMIN('A'),

    /**
     * Unknown Maturity Date
     */
    UNKNOWN_MATURITY_DATE('B'),

    /**
     * Unknown Product Name
     */
    UNKNOWN_PRODUCT_NAME('C'),

    /**
     * Duplicate Identifier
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
     * Order Rate Threshold Exceeded
     */
    ORDER_RATE_THRESHOLD_EXCEEDED('K'),

    /**
     * Liquidity Available Exceeds Order Size
     */
    LIQUIDITY_AVAILABLE_EXCEEDS_ORDER_SIZE('M'),

    /**
     * Ran Out Of Liquidity To Execute Against
     */
    RAN_OUT_OF_LIQUIDITY_TO_EXECUTE_AGAINST('N'),

    /**
     * Cl Ord Id Doesnt Match A Known Order
     */
    CL_ORD_ID_DOESNT_MATCH_A_KNOWN_ORDER('O'),

    /**
     * Cant Modify An Order That Is Pending Fill
     */
    CANT_MODIFY_AN_ORDER_THAT_IS_PENDING_FILL('P'),

    /**
     * User Requested
     */
    USER_REQUESTED('U'),

    /**
     * Would Wash
     */
    WOULD_WASH('V'),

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
     * Only Close Transactions Accepted
     */
    ONLY_CLOSE_TRANSACTIONS_ACCEPTED('c'),

    /**
     * Order Persisted
     */
    ORDER_PERSISTED('h'),

    /**
     * Risk Management Mpid Or Custom Group Id Level
     */
    RISK_MANAGEMENT_EFID_LEVEL_OR_CUSTOM_GROUP_ID_LEVEL('f'),

    /**
     * Market Access Risk Limit Exceeded
     */
    MARKET_ACCESS_RISK_LIMIT_EXCEEDED('m'),

    /**
     * Risk Management Configuration Is Insufficient
     */
    RISK_MANAGEMENT_CONFIGURATION_IS_INSUFFICIENT('n'),

    /**
     * Max Open Orders Count Exceeded
     */
    MAX_OPEN_ORDERS_COUNT_EXCEEDED('o'),

    /**
     * Risk Management Product Level
     */
    RISK_MANAGEMENT_PRODUCT_LEVEL('s'),

    /**
     * Limit Up Limit Down Luld
     */
    LIMIT_UP_LIMIT_DOWN_LULD('u'),

    /**
     * Order Received By Cfe During Replay
     */
    ORDER_RECEIVED_BY_CFE_DURING_REPLAY('y'),

    /**
     * Session End
     */
    SESSION_END('z');

    private static final MassCancelRejectReason[] BY_WIRE = new MassCancelRejectReason[256];

    static {
        for (MassCancelRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MassCancelRejectReason(char wire) {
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
    public static MassCancelRejectReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
