package omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.enums;

/**
 * Status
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
     * Cannot Find Order With Target Client Order Id
     */
    CANNOT_FIND_ORDER_WITH_TARGET_CLIENT_ORDER_ID('D'),

    /**
     * Invalid Customer Order Handling Instruction
     */
    INVALID_CUSTOMER_ORDER_HANDLING_INSTRUCTION('E'),

    /**
     * Invalid For Time In Force
     */
    INVALID_FOR_TIME_IN_FORCE('F'),

    /**
     * Invalid Mpid
     */
    INVALID_MPID('I'),

    /**
     * Mpid Does Not Match Target Order
     */
    MPID_DOES_NOT_MATCH_TARGET_ORDER('J'),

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
     * Invalid Instrument Id
     */
    INVALID_INSTRUMENT_ID('S'),

    /**
     * Invalid Target Client Order Id
     */
    INVALID_TARGET_CLIENT_ORDER_ID('T'),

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
     * Invalid Operator Id
     */
    INVALID_OPERATOR_ID('g'),

    /**
     * Invalid Operator Location
     */
    INVALID_OPERATOR_LOCATION('h'),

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
     * Invalid To Change Or Use Of Max Floor Qty
     */
    INVALID_TO_CHANGE_OR_USE_OF_MAX_FLOOR_QTY('w'),

    /**
     * Undefined Reason
     */
    UNDEFINED_REASON('Z'),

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
