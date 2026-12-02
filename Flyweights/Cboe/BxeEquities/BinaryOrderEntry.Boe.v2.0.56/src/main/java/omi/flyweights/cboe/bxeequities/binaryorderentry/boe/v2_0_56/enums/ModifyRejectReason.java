package omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_56.enums;

/**
 * Reason for a modify rejection. See Reason Codes (§ 8, p. 110) for a list of possible reasons.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ModifyRejectReason {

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
     * Pending periodic auction (BXE and DXE only)
     */
    PENDING_PERIODIC_AUCTION('k'),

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
     * Routing Unavailable
     */
    ROUTING_UNAVAILABLE('R'),

    /**
     * Routing Order Would Trade Through an Away Destination
     */
    ROUTING_ORDER_WOULD_TRADE_THROUGH_AN_AWAY_DESTINATION('T'),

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
     * Large in Scale
     */
    LARGE_IN_SCALE('l'),

    /**
     * Market Access Risk Limit Exceeded
     */
    MARKET_ACCESS_RISK_LIMIT_EXCEEDED('m'),

    /**
     * Max Open Orders Count Exceeded
     */
    MAX_OPEN_ORDERS_COUNT_EXCEEDED('o'),

    /**
     * Static Collar Breach
     */
    STATIC_COLLAR_BREACH('p'),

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
     * MiFID II Double Cap related
     */
    MI_FID_II_DOUBLE_CAP_RELATED('v'),

    /**
     * Order Received by Cboe During Replay
     */
    ORDER_RECEIVED_BY_CBOE_DURING_REPLAY('y');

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
