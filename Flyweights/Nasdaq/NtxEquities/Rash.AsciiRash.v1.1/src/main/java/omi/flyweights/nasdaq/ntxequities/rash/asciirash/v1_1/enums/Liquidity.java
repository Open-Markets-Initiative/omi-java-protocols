package omi.flyweights.nasdaq.ntxequities.rash.asciirash.v1_1.enums;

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
     * Added or Opening Trade (on NYSE)
     */
    ADDED_OR_OPENING_TRADE('F'),

    /**
     * Odd Lot or On-Close order (on NYSE)
     */
    ODD_LOT_OR_ON_CLOSE_ORDER('G'),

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
     * NYSE Other
     */
    NYSE_OTHER('E'),

    /**
     * Routed to PSX
     */
    ROUTED_TO_PSX('P'),

    /**
     * Opening Trade (on ARCA)
     */
    OPENING_TRADE('T'),

    /**
     * On-Close order (on ARCA)
     */
    ON_CLOSE_ORDER('Z'),

    /**
     * Routed to Nasdaq
     */
    ROUTED_TO_NASDAQ('Q'),

    /**
     * Removed liquidity at a midpoint
     */
    REMOVED_LIQUIDITY_AT_A_MIDPOINT('m'),

    /**
     * Added liquidity via a midpoint order
     */
    ADDED_LIQUIDITY_VIA_A_MIDPOINT_ORDER('k'),

    /**
     * RPI (Retail Price Improving) order provides liquidity, Retail Price Improvement Indicator (RPII)
     */
    RPI_ORDER_PROVIDES_LIQUIDITY_RETAIL_PRICE_IMPROVEMENT_INDICATOR('j'),

    /**
     * RMO Retail Order removes RPI liquidity
     */
    RMO_RETAIL_ORDER_REMOVES_RPI_LIQUIDITY('r'),

    /**
     * RMO Retail Order removes price improving non-displayed liquidity other than RPI liquidity
     */
    RMO_RETAIL_ORDER_REMOVES_PRICE_IMPROVING_NON_DISPLAYED_LIQUIDITY_OTHER_THAN_RPI_LIQUIDITY('t'),

    /**
     * RMO Retail Order removes non-RPI midpoint liquidity
     */
    RMO_RETAIL_ORDER_REMOVES_NON_RPI_MIDPOINT_LIQUIDITY('q'),

    /**
     * RPI order provides liquidity, executes against RMO order with notional ≥ $10,000
     */
    RPI_ORDER_PROVIDES_LIQUIDITY_EXECUTES_AGAINST_RMO_ORDER_WITH_NOTIONAL_10000('4'),

    /**
     * RMO order removes RPI liquidity, notional ≥ $10,000
     */
    RMO_ORDER_REMOVES_RPI_LIQUIDITY_NOTIONAL_10000('6'),

    /**
     * Displayed, liquidity-adding order improves the NBBO
     */
    DISPLAYED_LIQUIDITY_ADDING_ORDER_IMPROVES_THE_NBBO('7'),

    /**
     * Displayed, liquidity-adding order sets the NTXBBO while joining the NBBO
     */
    DISPLAYED_LIQUIDITY_ADDING_ORDER_SETS_THE_NTXBBO_WHILE_JOINING_THE_NBBO('8'),

    /**
     * Removed price improving non-displayed liquidity
     */
    REMOVED_PRICE_IMPROVING_NON_DISPLAYED_LIQUIDITY('p'),

    /**
     * Passive Midpoint Execution
     */
    PASSIVE_MIDPOINT_EXECUTION('N'),

    /**
     * RPI order provides liquidity, No RPII
     */
    RPI_ORDER_PROVIDES_LIQUIDITY_NO_RPII('1'),

    /**
     * Added non-displayed liquidity via a Reserve Order
     */
    ADDED_NON_DISPLAYED_LIQUIDITY_VIA_A_RESERVE_ORDER('u');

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
