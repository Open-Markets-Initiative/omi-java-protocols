package omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_1.enums;

/**
 * See Liquidity Flags.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Liquidity {

    /**
     * Added
     */
    ADDED('A'),

    /**
     * Removed
     */
    REMOVED('R'),

    /**
     * Non-displayed and added liquidity
     */
    NON_DISPLAYED_AND_ADDED_LIQUIDITY('J'),

    /**
     * Routed
     */
    ROUTED('X'),

    /**
     * DOT
     */
    DOT('D'),

    /**
     * Opening Trade (on NYSE)
     */
    OPENING_TRADE('F'),

    /**
     * On-Close order (on NYSE)
     */
    ON_CLOSE_ORDER('G'),

    /**
     * Opening Cross
     */
    OPENING_CROSS('O'),

    /**
     * Opening Cross (imbalance-only)
     */
    OPENING_CROSS_IMBALANCE_ONLY('M'),

    /**
     * Closing Cross
     */
    CLOSING_CROSS('C'),

    /**
     * Closing Cross (imbalance-only)
     */
    CLOSING_CROSS_IMBALANCE_ONLY('L'),

    /**
     * Halt/IPO Cross
     */
    HALT_IPO_CROSS('H'),

    /**
     * Halt Cross
     */
    HALT_CROSS('K'),

    /**
     * Re-Routed by NYSE
     */
    RE_ROUTED_BY_NYSE('Y'),

    /**
     * Odd Lot Execution (on NYSE)
     */
    ODD_LOT_EXECUTION('S'),

    /**
     * Added Liquidity (on NYSE)
     */
    ADDED_LIQUIDITY('U'),

    /**
     * Routed to BX
     */
    ROUTED_TO_BX('B'),

    /**
     * NYSE Other
     */
    NYSE_OTHER('E'),

    /**
     * Routed to PSX
     */
    ROUTED_TO_PSX('P'),

    /**
     * Executed in Open, Close, or Re-open on ARCA
     */
    EXECUTED_IN_OPEN_CLOSE_OR_RE_OPEN_ON_ARCA('T'),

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
    REMOVED_LIQUIDITY_AT_A_MIDPOINT('m'),

    /**
     * Added liquidity via a midpoint order
     */
    ADDED_LIQUIDITY_VIA_A_MIDPOINT_ORDER('k'),

    /**
     * Supplemental order execution
     */
    SUPPLEMENTAL_ORDER_EXECUTION('0'),

    /**
     * Displayed, liquidity-adding order improves the NBBO
     */
    DISPLAYED_LIQUIDITY_ADDING_ORDER_IMPROVES_THE_NBBO('7'),

    /**
     * Displayed, liquidity-adding order sets the QBBO while joining the NBBO
     */
    DISPLAYED_LIQUIDITY_ADDING_ORDER_SETS_THE_QBBO_WHILE_JOINING_THE_NBBO('8'),

    /**
     * Retail designated execution that removed liquidity
     */
    RETAIL_DESIGNATED_EXECUTION_THAT_REMOVED_LIQUIDITY('d'),

    /**
     * Retail designated execution that added displayed liquidity
     */
    RETAIL_DESIGNATED_EXECUTION_THAT_ADDED_DISPLAYED_LIQUIDITY('e'),

    /**
     * Retail designated execution that added non-displayed liquidity
     */
    RETAIL_DESIGNATED_EXECUTION_THAT_ADDED_NON_DISPLAYED_LIQUIDITY('f'),

    /**
     * RPI (Retail Price Improving) order provides liquidity
     */
    RPI_ORDER_PROVIDES_LIQUIDITY('j'),

    /**
     * Retail Order removes RPI liquidity
     */
    RETAIL_ORDER_REMOVES_RPI_LIQUIDITY('r'),

    /**
     * Retail Order removes price improving non-displayed liquidity other than RPI liquidity
     */
    RETAIL_ORDER_REMOVES_PRICE_IMPROVING_NON_DISPLAYED_LIQUIDITY_OTHER_THAN_RPI_LIQUIDITY('t'),

    /**
     * Added displayed liquidity in a Group A symbol
     */
    ADDED_DISPLAYED_LIQUIDITY_IN_A_GROUP_A_SYMBOL('4'),

    /**
     * Added non-displayed liquidity in a Group A symbol; Displayed, liquidity-adding order improves the NBBO in the pre-market
     */
    ADDED_NON_DISPLAYED_GROUP_A_OR_PRE_MARKET_IMPROVES_NBBO('5'),

    /**
     * Removed liquidity in a Group A symbol
     */
    REMOVED_LIQUIDITY_IN_A_GROUP_A_SYMBOL('6'),

    /**
     * Added non-displayed mid-point liquidity in a Group A symbol
     */
    ADDED_NON_DISPLAYED_MID_POINT_LIQUIDITY_IN_A_GROUP_A_SYMBOL('g'),

    /**
     * Midpoint Extended Life Order execution
     */
    MIDPOINT_EXTENDED_LIFE_ORDER_EXECUTION('n'),

    /**
     * MIDP Order executed on away NMS protected market center
     */
    MIDP_ORDER_EXECUTED_ON_AWAY_NMS_PROTECTED_MARKET_CENTER('v'),

    /**
     * MIDP Order executed on off-exchange venue
     */
    MIDP_ORDER_EXECUTED_ON_OFF_EXCHANGE_VENUE('w'),

    /**
     * Extended Trading Close execution
     */
    EXTENDED_TRADING_CLOSE_EXECUTION('i'),

    /**
     * Contra Midpoint Only
     */
    CONTRA_MIDPOINT_ONLY('o'),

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
     * Non-displayed adding liquidity in the pre-market
     */
    NON_DISPLAYED_ADDING_LIQUIDITY_IN_THE_PRE_MARKET('9');

    private static final Liquidity[] BY_WIRE = new Liquidity[256];

    static {
        for (Liquidity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Liquidity(char wire) {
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
    public static Liquidity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
