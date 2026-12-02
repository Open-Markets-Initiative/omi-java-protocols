package omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.enums;

/**
 * Order Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderStatus {

    /**
     * Successful
     */
    SUCCESSFUL(' '),

    /**
     * Duplicate Client Order Id
     */
    DUPLICATE_CLIENT_ORDER_ID('A'),

    /**
     * Not In Live Order Window
     */
    NOT_IN_LIVE_ORDER_WINDOW('B'),

    /**
     * Matching Engine Is Not Available
     */
    MATCHING_ENGINE_IS_NOT_AVAILABLE('C'),

    /**
     * Duplicate Order Check Rejected
     */
    DUPLICATE_ORDER_CHECK_REJECTED('D'),

    /**
     * Exceeded Test Symbol Throttle Or Test Symbol Not Allowed
     */
    EXCEEDED_TEST_SYMBOL_THROTTLE_OR_TEST_SYMBOL_NOT_ALLOWED('E'),

    /**
     * Iso Orders Not Allowed
     */
    ISO_ORDERS_NOT_ALLOWED('F'),

    /**
     * Invalid Self Trade Protection Group Or Its Use
     */
    INVALID_SELF_TRADE_PROTECTION_GROUP_OR_ITS_USE('G'),

    /**
     * Blocked By Meo User
     */
    BLOCKED_BY_MEO_USER('H'),

    /**
     * Invalid Mpid
     */
    INVALID_MPID('I'),

    /**
     * Invalid Price
     */
    INVALID_PRICE('J'),

    /**
     * Invalid Size
     */
    INVALID_SIZE('K'),

    /**
     * Blocked By Firm Over Miax Member Firm Portal Api Or By Helpdesk
     */
    BLOCKED_BY_FIRM_OVER_MIAX_MEMBER_FIRM_PORTAL_API_OR_BY_HELPDESK('L'),

    /**
     * Exceeded Max Allowed Size
     */
    EXCEEDED_MAX_ALLOWED_SIZE('M'),

    /**
     * Exceeded Max Notional Value
     */
    EXCEEDED_MAX_NOTIONAL_VALUE('N'),

    /**
     * Invalid Client Order Id
     */
    INVALID_CLIENT_ORDER_ID('O'),

    /**
     * Request Is Not Permitted For This Session
     */
    REQUEST_IS_NOT_PERMITTED_FOR_THIS_SESSION('P'),

    /**
     * Short Sale Orders Not Allowed
     */
    SHORT_SALE_ORDERS_NOT_ALLOWED('Q'),

    /**
     * Blocked By Cumulative Risk Metrics
     */
    BLOCKED_BY_CUMULATIVE_RISK_METRICS('R'),

    /**
     * Invalid Symbol Id
     */
    INVALID_SYMBOL_ID('S'),

    /**
     * Invalid Order Type
     */
    INVALID_ORDER_TYPE('T'),

    /**
     * Invalid Use Of Locate Required
     */
    INVALID_USE_OF_LOCATE_REQUIRED('U'),

    /**
     * Invalid Sell Short
     */
    INVALID_SELL_SHORT('V'),

    /**
     * Limit Order Price Protection
     */
    LIMIT_ORDER_PRICE_PROTECTION('W'),

    /**
     * Mpid Not Permitted
     */
    MPID_NOT_PERMITTED('X'),

    /**
     * Iso Attribute Not Compatible With The Order Type
     */
    ISO_ATTRIBUTE_NOT_COMPATIBLE_WITH_THE_ORDER_TYPE('Y'),

    /**
     * Undefined Reason
     */
    UNDEFINED_REASON('Z'),

    /**
     * Invalid Capacity
     */
    INVALID_CAPACITY('a'),

    /**
     * Invalid Time In Force
     */
    INVALID_TIME_IN_FORCE('b'),

    /**
     * Invalid Routing Instruction Or Its Use
     */
    INVALID_ROUTING_INSTRUCTION_OR_ITS_USE('c'),

    /**
     * Invalid Self Trade Protection Level
     */
    INVALID_SELF_TRADE_PROTECTION_LEVEL('d'),

    /**
     * Invalid Self Trade Protection Instruction Or Its Use
     */
    INVALID_SELF_TRADE_PROTECTION_INSTRUCTION_OR_ITS_USE('e'),

    /**
     * Invalid Attributable Value Or Use
     */
    INVALID_ATTRIBUTABLE_VALUE_OR_USE('f'),

    /**
     * Invalid Price Sliding And Reprice Frequency Value Or Use
     */
    INVALID_PRICE_SLIDING_AND_REPRICE_FREQUENCY_VALUE_OR_USE('g'),

    /**
     * Invalid Use Of Post Only Instruction
     */
    INVALID_USE_OF_POST_ONLY_INSTRUCTION('h'),

    /**
     * Invalid Use Of Display Instruction
     */
    INVALID_USE_OF_DISPLAY_INSTRUCTION('i'),

    /**
     * Invalid Value Or Use For Available When Locked Instruction
     */
    INVALID_VALUE_OR_USE_FOR_AVAILABLE_WHEN_LOCKED_INSTRUCTION('j'),

    /**
     * Market Order Price Protection
     */
    MARKET_ORDER_PRICE_PROTECTION('k'),

    /**
     * Invalid Routing Strategy Or Its Use
     */
    INVALID_ROUTING_STRATEGY_OR_ITS_USE('l'),

    /**
     * Invalid Value In Account Field
     */
    INVALID_VALUE_IN_ACCOUNT_FIELD('m'),

    /**
     * Invalid Value In Clearing Account Field
     */
    INVALID_VALUE_IN_CLEARING_ACCOUNT_FIELD('n'),

    /**
     * Invalid Trading Collar Dollar Value
     */
    INVALID_TRADING_COLLAR_DOLLAR_VALUE('o'),

    /**
     * Invalid For Current Symbol Trading Status Or Market State
     */
    INVALID_FOR_CURRENT_SYMBOL_TRADING_STATUS_OR_MARKET_STATE('p'),

    /**
     * Primary Exchange Ipo Not Complete Ipo In Progress
     */
    PRIMARY_EXCHANGE_IPO_NOT_COMPLETE_IPO_IN_PROGRESS('q'),

    /**
     * Invalid Use Of Min Qty Size Or Min Qty Exec Type Instruction
     */
    INVALID_USE_OF_MIN_QTY_SIZE_OR_MIN_QTY_EXEC_TYPE_INSTRUCTION('r'),

    /**
     * Invalid Use Of Order Type
     */
    INVALID_USE_OF_ORDER_TYPE('s'),

    /**
     * Invalid Max Floor Qty
     */
    INVALID_MAX_FLOOR_QTY('t'),

    /**
     * Invalid Display Range Qty
     */
    INVALID_DISPLAY_RANGE_QTY('u'),

    /**
     * Feature Not Available
     */
    FEATURE_NOT_AVAILABLE('v'),

    /**
     * Primary Listing Market Routing Not Supported
     */
    PRIMARY_LISTING_MARKET_ROUTING_NOT_SUPPORTED('w'),

    /**
     * Too Late For Primary Listing Market Order
     */
    TOO_LATE_FOR_PRIMARY_LISTING_MARKET_ORDER('x'),

    /**
     * Pac Orders Are Not Allowed Routing To Primary Listing Market Disabled
     */
    PAC_ORDERS_ARE_NOT_ALLOWED_ROUTING_TO_PRIMARY_LISTING_MARKET_DISABLED('y'),

    /**
     * Short Sale Exempt Orders Not Allowed
     */
    SHORT_SALE_EXEMPT_ORDERS_NOT_ALLOWED('z'),

    /**
     * Limit Price More Aggressive Than Market Impact Collar
     */
    LIMIT_PRICE_MORE_AGGRESSIVE_THAN_MARKET_IMPACT_COLLAR('0'),

    /**
     * Market Orders Not Allowed
     */
    MARKET_ORDERS_NOT_ALLOWED('1'),

    /**
     * Restricted Security Not Allowed
     */
    RESTRICTED_SECURITY_NOT_ALLOWED('2'),

    /**
     * Blocked By Order Rate Metrics
     */
    BLOCKED_BY_ORDER_RATE_METRICS('3'),

    /**
     * Average Daily Volume Protection
     */
    AVERAGE_DAILY_VOLUME_PROTECTION('4'),

    /**
     * Invalid Offset For Primary Peg Order
     */
    INVALID_OFFSET_FOR_PRIMARY_PEG_ORDER('5'),

    /**
     * Invalid Purge Group Specified
     */
    INVALID_PURGE_GROUP_SPECIFIED('6'),

    /**
     * Invalid Or Not Permitted Value In Locate Account Field
     */
    INVALID_OR_NOT_PERMITTED_VALUE_IN_LOCATE_ACCOUNT_FIELD('7'),

    /**
     * Blocked By Drop Copy Acod Event
     */
    BLOCKED_BY_DROP_COPY_ACOD_EVENT('8'),

    /**
     * Blocked By Drop Copy Acosf Event
     */
    BLOCKED_BY_DROP_COPY_ACOSF_EVENT('9'),

    /**
     * Invalid Use Of Cancel Order If Not A Nbbo Setter Or Cancel Order If Not A Nbbo Setter With Size Order Instruction
     */
    INVALID_USE_OF_CANCEL_ORDER_IF_NOT_A_NBBO_SETTER_OR_CANCEL_ORDER_IF_NOT_A_NBBO_SETTER_WITH_SIZE_ORDER_INSTRUCTION('!'),

    /**
     * Invalid Order Expiry Time
     */
    INVALID_ORDER_EXPIRY_TIME('@'),

    /**
     * Early Trading Session Restriction
     */
    EARLY_TRADING_SESSION_RESTRICTION('#'),

    /**
     * Late Trading Session Restriction
     */
    LATE_TRADING_SESSION_RESTRICTION('$'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final OrderStatus[] BY_WIRE = new OrderStatus[256];

    static {
        for (OrderStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderStatus(char wire) {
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
    public static OrderStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
