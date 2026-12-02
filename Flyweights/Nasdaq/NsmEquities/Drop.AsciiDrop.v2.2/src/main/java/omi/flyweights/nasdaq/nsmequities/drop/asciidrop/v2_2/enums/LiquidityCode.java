package omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_2.enums;

/**
 * For execution messages, the liquidity code value.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityCode {

    /**
     * A = Added
     */
    ADDED('A'),

    /**
     * R = Removed
     */
    REMOVED('R'),

    /**
     * X = Routed
     */
    ROUTED('X'),

    /**
     * D = DOT
     */
    DOT('D'),

    /**
     * F = Opening Trade (on NYSE)
     */
    OPENING_TRADE_ON_NYSE('F'),

    /**
     * G = On-Close order (on NYSE)
     */
    ON_CLOSE_ORDER_ON_NYSE('G'),

    /**
     * O = Opening Cross
     */
    OPENING_CROSS('O'),

    /**
     * M = Opening Cross (imbalance-only)
     */
    OPENING_CROSS_IMBALANCE_ONLY('M'),

    /**
     * C = Closing Cross
     */
    CLOSING_CROSS('C'),

    /**
     * L = Closing Cross (imbalance-only)
     */
    CLOSING_CROSS_IMBALANCE_ONLY('L'),

    /**
     * H = Halt/IPO Cross
     */
    HALT_IPO_CROSS('H'),

    /**
     * K = Halt Cross
     */
    HALT_CROSS('K'),

    /**
     * J = Non-displayed adding liquidity
     */
    NON_DISPLAYED_ADDING_LIQUIDITY('J'),

    /**
     * Y = Re-Routed by NYSE
     */
    RE_ROUTED_BY_NYSE('Y'),

    /**
     * S = Odd Lot Execution (on NYSE)
     */
    ODD_LOT_EXECUTION_ON_NYSE('S'),

    /**
     * U = Added Liquidity (On NYSE)
     */
    ADDED_LIQUIDITY_ON_NYSE('U'),

    /**
     * B = Routed to BX
     */
    ROUTED_TO_BX('B'),

    /**
     * E = NYSE Other
     */
    NYSE_OTHER('E'),

    /**
     * P = Routed to PSX
     */
    ROUTED_TO_PSX('P'),

    /**
     * T = Opening Trade (on ARCA)
     */
    OPENING_TRADE_ON_ARCA('T'),

    /**
     * Z = On-Close order (on ARCA)
     */
    ON_CLOSE_ORDER_ON_ARCA('Z'),

    /**
     * W = Added post-only (not currently available)
     */
    ADDED_POST_ONLY_NOT_CURRENTLY_AVAILABLE('W'),

    /**
     * m = Removed liquidity at a midpoint
     */
    REMOVED_LIQUIDITY_AT_A_MIDPOINT('m'),

    /**
     * k = Added liquidity via a midpoint order
     */
    ADDED_LIQUIDITY_VIA_A_MIDPOINT_ORDER('k'),

    /**
     * 0 = Supplemental order execution
     */
    SUPPLEMENTAL_ORDER_EXECUTION('0'),

    /**
     * 7 = Displayed, liquidity-adding order improves the NBBO
     */
    DISPLAYED_LIQUIDITY_ADDING_ORDER_IMPROVES_THE_NBBO('7'),

    /**
     * 8 = Displayed, liquidity-adding order sets the QBBO while joining the NBBO
     */
    DISPLAYED_LIQUIDITY_ADDING_ORDER_SETS_THE_QBBO_WHILE_JOINING_THE_NBBO('8'),

    /**
     * d = Retail designated execution that removed liquidity (not currently available)
     */
    RETAIL_DESIGNATED_EXECUTION_THAT_REMOVED_LIQUIDITY_NOT_CURRENTLY_AVAILABLE('d'),

    /**
     * e = Retail designated execution that added displayed liquidity
     */
    RETAIL_DESIGNATED_EXECUTION_THAT_ADDED_DISPLAYED_LIQUIDITY('e'),

    /**
     * f = Retail designated execution that added non-displayed liquidity (not currently available)
     */
    RETAIL_DESIGNATED_EXECUTION_THAT_ADDED_NON_DISPLAYED_LIQUIDITY_NOT_CURRENTLY_AVAILABLE('f'),

    /**
     * j = RPI order that provides liquidity
     */
    RPI_ORDER_THAT_PROVIDES_LIQUIDITY('j'),

    /**
     * r = Retail order that removes RPI liquidity
     */
    RETAIL_ORDER_THAT_REMOVES_RPI_LIQUIDITY('r'),

    /**
     * t = Retail order that removes price improving non-displayed liquidity other than RPI liquidity
     */
    RETAIL_ORDER_THAT_REMOVES_PRICE_IMPROVING_NON_DISPLAYED_LIQUIDITY_OTHER_THAN_RPI_LIQUIDITY('t'),

    /**
     * 4 = Added displayed liquidity in a Group A symbol
     */
    ADDED_DISPLAYED_LIQUIDITY_IN_A_GROUP_A_SYMBOL('4'),

    /**
     * 5 = Added non-displayed liquidity in a Group A symbol
     */
    ADDED_NON_DISPLAYED_LIQUIDITY_IN_A_GROUP_A_SYMBOL('5'),

    /**
     * 6 = Liquidity Removing Order in a Group A symbol
     */
    LIQUIDITY_REMOVING_ORDER_IN_A_GROUP_A_SYMBOL('6'),

    /**
     * g = Added non-displayed midpoint liquidity in a Group A symbol
     */
    ADDED_NON_DISPLAYED_MIDPOINT_LIQUIDITY_IN_A_GROUP_A_SYMBOL('g'),

    /**
     * a = Added displayed liquidity in a SCIP Symbol
     */
    ADDED_DISPLAYED_LIQUIDITY_IN_A_SCIP_SYMBOL('a'),

    /**
     * x = Displayed, liquidity-adding order improves the NBBO in a SCIP Symbol
     */
    DISPLAYED_LIQUIDITY_ADDING_ORDER_IMPROVES_THE_NBBO_IN_A_SCIP_SYMBOL('x'),

    /**
     * y = Displayed, liquidity-adding order set the QBBO while joining the NBBO in a SCIP Symbol
     */
    DISPLAYED_LIQUIDITY_ADDING_ORDER_SET_THE_QBBO_WHILE_JOINING_THE_NBBO_IN_A_SCIP_SYMBOL('y'),

    /**
     * b = Displayed, liquidity-adding order improves the NBBO in pilot symbol during specified LULD Pricing Pilot timeframe
     */
    DISPLAYED_LIQUIDITY_ADDING_ORDER_IMPROVES_THE_NBBO_IN_PILOT_SYMBOL_DURING_SPECIFIED_LULD_PRICING_PILOT_TIMEFRAME('b'),

    /**
     * c = Added displayed liquidity in a pilot symbol during specified LULD Pricing Pilot timeframe
     */
    ADDED_DISPLAYED_LIQUIDITY_IN_A_PILOT_SYMBOL_DURING_SPECIFIED_LULD_PRICING_PILOT_TIMEFRAME('c'),

    /**
     * h = Removed liquidity in a pilot symbol during specified LULD Pricing Pilot timeframe
     */
    REMOVED_LIQUIDITY_IN_A_PILOT_SYMBOL_DURING_SPECIFIED_LULD_PRICING_PILOT_TIMEFRAME('h'),

    /**
     * N = Halt Cross, orders entered in pilot symbols during the LULD Trading Pause
     */
    HALT_CROSS_ORDERS_ENTERED_IN_PILOT_SYMBOLS_DURING_THE_LULD_TRADING_PAUSE('N');

    private static final LiquidityCode[] BY_WIRE = new LiquidityCode[256];

    static {
        for (LiquidityCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LiquidityCode(char wire) {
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
    public static LiquidityCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
