package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_3_a.enums;

/**
 * Order status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderStatus {

    /**
     * Successfully Accepted
     */
    SUCCESSFULLY_ACCEPTED(' '),

    /**
     * Request cannot be completed
     */
    SAPPHIRE_CLOSED_FOR_TRADING_OF_THIS_PRODUCT('C'),

    /**
     * Buy Sell Limit Too Aggressive
     */
    BUY_SELL_LIMIT_TOO_AGGRESSIVE('F'),

    /**
     * Invalid Tif When Option Not Trading
     */
    INVALID_TIF_WHEN_OPTION_NOT_TRADING('I'),

    /**
     * Invalid Order Instruction When Option Not Trading
     */
    INVALID_ORDER_INSTRUCTION_WHEN_OPTION_NOT_TRADING('J'),

    /**
     * No A R Order To Cancel
     */
    NO_AR_ORDER_TO_CANCEL('K'),

    /**
     * Order Received While Not In Low
     */
    ORDER_RECEIVED_WHILE_NOT_IN_LOW('L'),

    /**
     * Invalid Client Order Id
     */
    INVALID_CLIENT_ORDER_ID('N'),

    /**
     * Invalid Product Id
     */
    INVALID_PRODUCT_ID('O'),

    /**
     * Invalid Price
     */
    INVALID_PRICE('P'),

    /**
     * Invalid Size
     */
    INVALID_SIZE('Q'),

    /**
     * Rejected Due To Order Protection
     */
    REJECTED_DUE_TO_ORDER_PROTECTION('R'),

    /**
     * Invalid Side
     */
    INVALID_SIDE('S'),

    /**
     * Invalid Target Client Order Id
     */
    INVALID_TARGET_CLIENT_ORDER_ID('T'),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('U'),

    /**
     * Invalid To Change
     */
    INVALID_TO_CHANGE('V'),

    /**
     * When product mismatches
     */
    INVALID_CANCEL_REQUEST('W'),

    /**
     * Not Permitted
     */
    NOT_PERMITTED('X'),

    /**
     * Invalid Tif
     */
    INVALID_TIF('2'),

    /**
     * Non Tradable Option
     */
    NON_TRADABLE_OPTION('4'),

    /**
     * Incompatible Order Type
     */
    INCOMPATIBLE_ORDER_TYPE('5'),

    /**
     * Invalid Order Instruction
     */
    INVALID_ORDER_INSTRUCTION('7'),

    /**
     * Invalid Mvp Ticks
     */
    INVALID_MVP_TICKS('0'),

    /**
     * Blocked By Occ Kill Switch
     */
    BLOCKED_BY_OCC_KILL_SWITCH('b'),

    /**
     * Duplicate Client Order Id
     */
    DUPLICATE_CLIENT_ORDER_ID('e'),

    /**
     * Invalid Liquidity Unit Type
     */
    INVALID_LIQUIDITY_UNIT_TYPE('g'),

    /**
     * Rejected Due To Single Side Liquidity Protection In Effect
     */
    REJECTED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_IN_EFFECT('s'),

    /**
     * Rejected Due To Slap Protection In Effect
     */
    REJECTED_DUE_TO_SLAP_PROTECTION_IN_EFFECT('u'),

    /**
     * Slap Code Specified For An Immediate Order
     */
    SLAP_CODE_SPECIFIED_FOR_AN_IMMEDIATE_ORDER('v'),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z'),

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
