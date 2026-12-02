package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * Liquidity flag the order would have received.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityFlag {

    /**
     * Added
     */
    ADDED('A'),

    /**
     * Closing Cross
     */
    CLOSING('C'),

    /**
     * Retail designated execution that added displayed liquidity
     */
    RETAIL_DESIGNATED('e'),

    /**
     * Halt/IPO Cross
     */
    HALT_IPO('H'),

    /**
     * After hours closing cross
     */
    AFTER_HOURS_CLOSING('i'),

    /**
     * Non-displayed adding liquidity
     */
    NON_DISPLAYED_ADDING_LIQUIDITY('J'),

    /**
     * RPI (Retail Price Improving) order provides liquidity
     */
    RPI_ORDER_PROVIDES_LIQUIDITY('j'),

    /**
     * Added liquidity via a midpoint order
     */
    ADDED_LIQUIDITY_VIA_A_MIDPOINT_ORDER('k'),

    /**
     * Halt Cross
     */
    HALT_CROSS('K'),

    /**
     * Closing Cross (imbalance-only)
     */
    CLOSING_CROSS('L'),

    /**
     * Opening Cross (imbalance-only)
     */
    OPENING_CROSS('M'),

    /**
     * Removed liquidity at a midpoint
     */
    REMOVED_LIQUIDITY_AT_A_MIDPOINT('m'),

    /**
     * Passive midpoint execution
     */
    PASSIVE_MIDPOINT_EXECUTION('N'),

    /**
     * Midpoint Extended Life Order execution
     */
    MIDPOINT_EXTENDED_LIFE_ORDER_EXECUTION('n'),

    /**
     * Opening Cross
     */
    OPENING('O'),

    /**
     * Removed price improving non-displayed liquidity
     */
    REMOVED_PRICE_IMPROVING_NON_DISPLAYED_LIQUIDITY('p'),

    /**
     * RMO Retail Order removes non-RPI midpoint liquidity
     */
    RMO_RETAIL_ORDER_REMOVES_NON_RPI_MIDPOINT_LIQUIDITY('q'),

    /**
     * Removed
     */
    REMOVED('R'),

    /**
     * Retail Order removes RPI liquidity
     */
    RETAIL_ORDER_REMOVES_RPI_LIQUIDITY('r'),

    /**
     * Retail Order removes price improving non-displayed liquidity other than RPI liquidity
     */
    RETAIL_ORDER_REMOVES_PRICE_IMPROVING_NON_DISPLAYED_LIQUIDITY_OTHER_THAN_RPI_LIQUIDITY('t'),

    /**
     * Added non-displayed liquidity via a Reserve order
     */
    ADDED_NON_DISPLAYED_LIQUIDITY_VIA_A_RESERVE_ORDER('u'),

    /**
     * Supplemental order execution
     */
    SUPPLEMENTAL('0'),

    /**
     * Displayed, liquidity-adding order improves the NBBO
     */
    DISPLAYED_LIQUIDITY_ADDING_ORDER_IMPROVES_THE_NBBO('7'),

    /**
     * Displayed, liquidity-adding order sets the QBBO while joining the NBBO
     */
    DISPLAYED_LIQUIDITY_ADDING_ORDER_SETS_THE_QBBO_WHILE_JOINING_THE_NBBO('8'),

    /**
     * RPI order provides liquidity, No RPII
     */
    RPI_ORDER_PROVIDES_LIQUIDITY_NO_RPII('1'),

    /**
     * Added in the pre-market
     */
    ADDED_IN_THE_PRE_MARKET('2'),

    /**
     * Removed in the pre-market
     */
    REMOVED_IN_THE_PRE_MARKET('3'),

    /**
     * Displayed, liquidity-adding order improves the NBBO in the pre-market
     */
    DISPLAYED_LIQUIDITY_ADDING_ORDER_IMPROVES_THE_NBBO_IN_THE_PRE_MARKET('5'),

    /**
     * Non-displayed adding liquidity in the pre-market
     */
    NON_DISPLAYED_ADDING_LIQUIDITY_IN_THE_PRE_MARKET('9');

    private static final LiquidityFlag[] BY_WIRE = new LiquidityFlag[256];

    static {
        for (LiquidityFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LiquidityFlag(char wire) {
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
    public static LiquidityFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
