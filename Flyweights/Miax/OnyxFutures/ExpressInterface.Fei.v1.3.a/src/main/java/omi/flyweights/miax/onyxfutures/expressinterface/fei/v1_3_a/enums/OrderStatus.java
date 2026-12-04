package omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.enums;

/**
 * Status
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
     * Invalid Order Type
     */
    INVALID_ORDER_TYPE('C'),

    /**
     * Invalid Customer Order Handling Instruction
     */
    INVALID_CUSTOMER_ORDER_HANDLING_INSTRUCTION('E'),

    /**
     * Invalid Time In Force Or Its Use
     */
    INVALID_TIME_IN_FORCE_OR_ITS_USE('F'),

    /**
     * Invalid Self Trade Protection Level
     */
    INVALID_SELF_TRADE_PROTECTION_LEVEL('G'),

    /**
     * Invalid Self Trade Protection Instruction
     */
    INVALID_SELF_TRADE_PROTECTION_INSTRUCTION('H'),

    /**
     * Invalid Mpid
     */
    INVALID_MPID('I'),

    /**
     * Invalid Use Self Trade Protection Instruction
     */
    INVALID_USE_SELF_TRADE_PROTECTION_INSTRUCTION('K'),

    /**
     * Invalid Self Trade Protection Group
     */
    INVALID_SELF_TRADE_PROTECTION_GROUP('L'),

    /**
     * Invalid Use Self Trade Protection Group
     */
    INVALID_USE_SELF_TRADE_PROTECTION_GROUP('M'),

    /**
     * Invalid For Current Trading Status
     */
    INVALID_FOR_CURRENT_TRADING_STATUS('N'),

    /**
     * Invalid Client Order Id
     */
    INVALID_CLIENT_ORDER_ID('O'),

    /**
     * Invalid Price
     */
    INVALID_PRICE('P'),

    /**
     * Invalid Size
     */
    INVALID_SIZE('Q'),

    /**
     * Invalid Use Minimum Qty
     */
    INVALID_USE_MINIMUM_QTY('R'),

    /**
     * Invalid Instrument Id
     */
    INVALID_INSTRUMENT_ID('S'),

    /**
     * Invalid Use Order Type
     */
    INVALID_USE_ORDER_TYPE('U'),

    /**
     * Invalid Purge Group
     */
    INVALID_PURGE_GROUP('V'),

    /**
     * Invalid Order Expiry Date Or Its Use
     */
    INVALID_ORDER_EXPIRY_DATE_OR_ITS_USE('W'),

    /**
     * Blocked By User Mass Cancel
     */
    BLOCKED_BY_USER_MASS_CANCEL('Y'),

    /**
     * Blocked By Mfp Help Desk Mass Cancel
     */
    BLOCKED_BY_MFP_HELP_DESK_MASS_CANCEL('a'),

    /**
     * Blocked By Crm
     */
    BLOCKED_BY_CRM('b'),

    /**
     * Invalid Account
     */
    INVALID_ACCOUNT('c'),

    /**
     * Invalid Trading Collar
     */
    INVALID_TRADING_COLLAR('d'),

    /**
     * Invalid Operator Id
     */
    INVALID_OPERATOR_ID('g'),

    /**
     * Invalid Operator Location
     */
    INVALID_OPERATOR_LOCATION('h'),

    /**
     * Invalid Cti Code
     */
    INVALID_CTI_CODE('i'),

    /**
     * Invalid Text Memo
     */
    INVALID_TEXT_MEMO('j'),

    /**
     * Blocked By Drop Copy Acodacosf Event
     */
    BLOCKED_BY_DROP_COPY_ACODACOSF_EVENT('k'),

    /**
     * Daily Trading Limit Breach
     */
    DAILY_TRADING_LIMIT_BREACH('l'),

    /**
     * Trading Collar Protection
     */
    TRADING_COLLAR_PROTECTION('m'),

    /**
     * Duplicate Order Protection
     */
    DUPLICATE_ORDER_PROTECTION('n'),

    /**
     * Order Type Restriction
     */
    ORDER_TYPE_RESTRICTION('o'),

    /**
     * Restriction For Current Trading Session
     */
    RESTRICTION_FOR_CURRENT_TRADING_SESSION('p'),

    /**
     * Product Restriction
     */
    PRODUCT_RESTRICTION('q'),

    /**
     * Customer Order For Regulated Account
     */
    CUSTOMER_ORDER_FOR_REGULATED_ACCOUNT('r'),

    /**
     * Firm Order For Segregated Account
     */
    FIRM_ORDER_FOR_SEGREGATED_ACCOUNT('s'),

    /**
     * Order Not Allowed When Eth Clearing Not Enabled
     */
    ORDER_NOT_ALLOWED_WHEN_ETH_CLEARING_NOT_ENABLED('t'),

    /**
     * No Mbbo For Market Order With Protection Or Market Limit Order
     */
    NO_MBBO_FOR_MARKET_ORDER_WITH_PROTECTION_OR_MARKET_LIMIT_ORDER('u'),

    /**
     * Invalid Display Range Qty
     */
    INVALID_DISPLAY_RANGE_QTY('v'),

    /**
     * Invalid Max Floor Qty
     */
    INVALID_MAX_FLOOR_QTY('w'),

    /**
     * Invalid Use Of Reserve Order Replenishment Timing Instruction
     */
    INVALID_USE_OF_RESERVE_ORDER_REPLENISHMENT_TIMING_INSTRUCTION('x'),

    /**
     * Invalid Order Type For Reserve Order
     */
    INVALID_ORDER_TYPE_FOR_RESERVE_ORDER('y'),

    /**
     * Undefined Reason
     */
    UNDEFINED_REASON('Z'),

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
