package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_e.enums;

/**
 * Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Status {

    /**
     * Request accepted successfully; Cancel successful; Order Protection reset successful; Single Side Protection Reset Request successful
     */
    SUCCESSFUL(' '),

    /**
     * Liquidity Protection Reset Response; Invalid Security ID scope in the Single Side Liquidity Protection Reset Response
     */
    ARM_2_UNDERLYING_LEVEL_PROTECTION_IS_IN_EFFECT('A'),

    /**
     * Liquidity Mass Cancel Response; Cannot reset while not in LOW in the Liquidity Protection Reset Response; Invalid Security ID in the Single Side Liquidity Protection Reset Response; Sapphire closed for trading of this strategy (request cannot be completed) in the Complex Binary Order Response
     */
    CANNOT_CANCEL_WHILE_NOT_IN_LOW('C'),

    /**
     * Single Side Liquidity Protection Reset Response
     */
    SINGLE_SIDE_PROTECTION_IS_NOT_ENABLED_FOR_THE_SPECIFIED_MPID('E'),

    /**
     * Liquidity Protection Reset Response
     */
    ARM_2_FIRM_LEVEL_PROTECTION_IS_IN_EFFECT('F'),

    /**
     * Complex Binary Order Response
     */
    COMPLEX_FEATURE_DISABLED('G'),

    /**
     * Complex Binary Order Response
     */
    INVALID_STRATEGY_ID('I'),

    /**
     * Liquidity Mass Cancel Response; Outside Price Range for Strategy in the Complex Binary Order Response
     */
    MASS_CANCEL_SCOPE_CONTAINS_INVALID_VALUE('J'),

    /**
     * Complex Binary Order Response
     */
    NOT_IN_LOW('K'),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('M'),

    /**
     * Liquidity Mass Cancel Response
     */
    ALL_ORDERS_HAVE_ALREADY_BEEN_CANCELED('N'),

    /**
     * Complex Binary Order Response
     */
    INVALID_PRICE('P'),

    /**
     * Complex Binary Order Response
     */
    REJECTED_DUE_TO_ORDER_PROTECTION('R'),

    /**
     * Single Side Liquidity Protection Reset Response and Complex Binary Order Response
     */
    INVALID_SIDE('S'),

    /**
     * Complex Binary Order Response
     */
    INVALID_TIME_IN_FORCE('T'),

    /**
     * Invalid Underlying
     */
    INVALID_UNDERLYING('U'),

    /**
     * Complex Binary Order Response
     */
    INVALID_SIZE('V'),

    /**
     * Complex Binary Order Response
     */
    REQUEST_IS_NOT_PERMITTED('X'),

    /**
     * Complex Binary Order Response
     */
    REJECTED_DUE_TO_SINGLE_SIDE_LIQUIDITY_PROTECTION_IN_EFFECT('Y'),

    /**
     * Complex Binary Order Response
     */
    BLOCKED_BY_OCC_KILL_SWITCH('b'),

    /**
     * Complex Binary Order Response
     */
    REJECTED_DUE_TO_STOCK_CLEARING_ACCOUNT_UNDERLYING_MPID_OR_DTC_ACCOUNT_NUMBER_NOT_CONFIGURED('7'),

    /**
     * Complex Binary Order Response
     */
    INVALID_SELL_SHORT_INDICATOR('8'),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final Status[] BY_WIRE = new Status[256];

    static {
        for (Status value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Status(char wire) {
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
    public static Status get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
