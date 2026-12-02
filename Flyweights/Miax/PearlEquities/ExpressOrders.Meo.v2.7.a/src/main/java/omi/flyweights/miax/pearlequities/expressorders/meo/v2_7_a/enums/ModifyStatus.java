package omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_a.enums;

/**
 * Modify Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ModifyStatus {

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
     * Cannot Find Order With Target Client Order Id
     */
    CANNOT_FIND_ORDER_WITH_TARGET_CLIENT_ORDER_ID('D'),

    /**
     * Exceeded Test Symbol Throttle Or Test Symbol Not Allowed
     */
    EXCEEDED_TEST_SYMBOL_THROTTLE_OR_TEST_SYMBOL_NOT_ALLOWED('E'),

    /**
     * Order Is Routed
     */
    ORDER_IS_ROUTED('F'),

    /**
     * Short Sale Orders Not Allowed
     */
    SHORT_SALE_ORDERS_NOT_ALLOWED('G'),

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
     * Specified Mpid Does Not Match Target Order
     */
    SPECIFIED_MPID_DOES_NOT_MATCH_TARGET_ORDER('Q'),

    /**
     * Blocked By Cumulative Risk Metrics
     */
    BLOCKED_BY_CUMULATIVE_RISK_METRICS('R'),

    /**
     * Invalid Symbol Id
     */
    INVALID_SYMBOL_ID('S'),

    /**
     * Invalid Target Client Order Id
     */
    INVALID_TARGET_CLIENT_ORDER_ID('T'),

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
     * Undefined Reason
     */
    UNDEFINED_REASON('Z'),

    /**
     * Invalid Min Qty Modification
     */
    INVALID_MIN_QTY_MODIFICATION('a'),

    /**
     * Invalid To Change Max Floor Qty
     */
    INVALID_TO_CHANGE_MAX_FLOOR_QTY('b'),

    /**
     * Modification Request Is Sent To Another Market And Pending Completion
     */
    MODIFICATION_REQUEST_IS_SENT_TO_ANOTHER_MARKET_AND_PENDING_COMPLETION('c'),

    /**
     * Not Allowed Order Is Already Pending Modification
     */
    NOT_ALLOWED_ORDER_IS_ALREADY_PENDING_MODIFICATION('d'),

    /**
     * Invalid For Current Symbol Trading Status Or Market State
     */
    INVALID_FOR_CURRENT_SYMBOL_TRADING_STATUS_OR_MARKET_STATE('p'),

    /**
     * Invalid Max Floor Qty
     */
    INVALID_MAX_FLOOR_QTY('t'),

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
     * Invalid Order Expiry Time
     */
    INVALID_ORDER_EXPIRY_TIME('@'),

    /**
     * Invalid Time In Force
     */
    INVALID_TIME_IN_FORCE('#'),

    /**
     * Early Trading Session Restriction
     */
    EARLY_TRADING_SESSION_RESTRICTION('$'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final ModifyStatus[] BY_WIRE = new ModifyStatus[256];

    static {
        for (ModifyStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ModifyStatus(char wire) {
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
    public static ModifyStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
