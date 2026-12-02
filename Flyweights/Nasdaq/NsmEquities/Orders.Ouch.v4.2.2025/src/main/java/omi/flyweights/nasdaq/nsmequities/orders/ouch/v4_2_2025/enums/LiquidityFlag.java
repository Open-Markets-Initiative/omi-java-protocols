package omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.enums;

/**
 * Liquidity flag the order would have received
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityFlag {

    /**
     * Added
     */
    ADDED('A'),

    /**
     * Removed
     */
    REMOVED('R'),

    /**
     * Opening Cross
     */
    OPENING('O'),

    /**
     * Opening Cross (imbalance-only)
     */
    OPENING_CROSS('M'),

    /**
     * Closing Cross
     */
    CLOSING('C'),

    /**
     * Closing Cross (imbalance-only)
     */
    CLOSING_CROSS('L'),

    /**
     * Halt/IPO Cross
     */
    HALT_IPO('H'),

    /**
     * Halt Cross
     */
    HALT('K'),

    /**
     * Non-displayed adding liquidity
     */
    NON_DISPLAYED('J'),

    /**
     * Passive Midpoint Execution
     */
    PASSIVE_MIDPOINT_EXECUTION('N'),

    /**
     * Added post-only
     */
    ADDED_POST_ONLY('W'),

    /**
     * Removed liquidity at a midpoint
     */
    REMOVED_AT_MIDPOINT('m'),

    /**
     * Added liquidity via a midpoint order
     */
    ADDED_VIA_MIDPOINT('k'),

    /**
     * Supplemental Order Execution
     */
    SUPPLEMENTAL('0'),

    /**
     * Displayed, liquidity-adding order improves the NBBO
     */
    IMPROVES_NBBO('7'),

    /**
     * Displayed, liquidity-adding order sets the QBBO while joining the NBBO
     */
    SETS_QBBO_WHILE_JOINING_NBBO('8'),

    /**
     * Retail designated execution that removed liquidity
     */
    RETAIL_DESIGNATED_REMOVED_LIQUIDITY('d'),

    /**
     * Retail designated execution that added displayed liquidity
     */
    RETAIL_DESIGNATED_ADDED_DISPLAYED_LIQUIDITY('e'),

    /**
     * Retail designated execution that added non-displayed liquidity
     */
    RETAIL_DESIGNATED_ADDED_NON_DISPLAYED_LIQUIDITY('f'),

    /**
     * RPI (Retail Price Improving) order provides liquidity
     */
    RPI_RETAIL_PRICE_IMPROVING('j'),

    /**
     * Retail Order removes RPI liquidity
     */
    RETAIL_ORDER_REMOVES_RPI_LIQUIDITY('r'),

    /**
     * Retail Order removes price improving non-displayed liquidity other than RPI liquidity
     */
    RETAIL_ORDER_REMOVES_OTHER_PRICE_IMPROVING_LIQUIDITY('t'),

    /**
     * Added displayed liquidity in a Group A symbol
     */
    ADDED_DISPLAYED_IN_GROUP_A('4'),

    /**
     * Removed liquidity in a Group A symbol
     */
    REMOVED_IN_GROUP_A('6'),

    /**
     * Added non-displayed mid-point liquidity in a Group A symbol
     */
    ADDED_NON_DISPLAYED_MID_POINT_IN_GROUP_A('g'),

    /**
     * Midpoint Extended Life Order execution
     */
    MIDPOINT('n'),

    /**
     * Extended Trading Close execution
     */
    EXTENDED_TRADING_CLOSE_EXECUTION('i'),

    /**
     * Added non-displayed liquidity via a Reserve order
     */
    ADDED_NON_DISPLAYED_LIQUIDITY_VIA_A_RESERVE_ORDER('u'),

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
