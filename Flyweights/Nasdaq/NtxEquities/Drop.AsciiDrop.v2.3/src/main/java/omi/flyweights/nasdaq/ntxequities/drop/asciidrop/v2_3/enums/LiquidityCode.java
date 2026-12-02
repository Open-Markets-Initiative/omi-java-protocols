package omi.flyweights.nasdaq.ntxequities.drop.asciidrop.v2_3.enums;

/**
 * For execution messages, the liquidity code value.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityCode {

    /**
     * A = Added Liquidity
     */
    ADDED_LIQUIDITY('A'),

    /**
     * R = Reduced Liquidity
     */
    REDUCED_LIQUIDITY('R'),

    /**
     * J = Non-displayed and Added Liquidity
     */
    NON_DISPLAYED_AND_ADDED_LIQUIDITY('J'),

    /**
     * X = Routed
     */
    ROUTED('X'),

    /**
     * D = DOT Routed
     */
    DOT_ROUTED('D'),

    /**
     * F = Opening Trade (on NYSE)
     */
    OPENING_TRADE_ON_NYSE('F'),

    /**
     * G = On-Close order (on NYSE)
     */
    ON_CLOSE_ORDER_ON_NYSE('G'),

    /**
     * Y = Re-Routed by NYSE
     */
    RE_ROUTED_BY_NYSE('Y'),

    /**
     * S = Odd Lot Executions (on NYSE)
     */
    ODD_LOT_EXECUTIONS_ON_NYSE('S'),

    /**
     * U = Added Liquidity (on NYSE)
     */
    ADDED_LIQUIDITY_ON_NYSE('U'),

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
     * Q = Routed to Nasdaq
     */
    ROUTED_TO_NASDAQ('Q'),

    /**
     * m = Removed liquidity at a midpoint
     */
    REMOVED_LIQUIDITY_AT_A_MIDPOINT('m'),

    /**
     * k = Added liquidity via a midpoint order
     */
    ADDED_LIQUIDITY_VIA_A_MIDPOINT_ORDER('k'),

    /**
     * j = RPI (Retail Price Improving) order provides liquidity
     */
    RPI_RETAIL_PRICE_IMPROVING_ORDER_PROVIDES_LIQUIDITY('j'),

    /**
     * r = RMO Retail Order removes RPI liquidity
     */
    RMO_RETAIL_ORDER_REMOVES_RPI_LIQUIDITY('r'),

    /**
     * t = RMO Retail Order removes price improving non-displayed liquidity other than RPI liquidity
     */
    RMO_RETAIL_ORDER_REMOVES_PRICE_IMPROVING_NON_DISPLAYED_LIQUIDITY_OTHER_THAN_RPI_LIQUIDITY('t'),

    /**
     * q = RMO Retail Order removes non-RPI mid-point liquidity
     */
    RMO_RETAIL_ORDER_REMOVES_NON_RPI_MIDPOINT_LIQUIDITY('q'),

    /**
     * 7 = Displayed, liquidity-adding order improves the NBBO
     */
    DISPLAYED_LIQUIDITY_ADDING_ORDER_IMPROVES_THE_NBBO('7'),

    /**
     * 8 = Displayed, liquidity-adding order sets the NTXBBO while joining the NBBO
     */
    DISPLAYED_LIQUIDITY_ADDING_ORDER_SETS_THE_NTXBBO_WHILE_JOINING_THE_NBBO('8'),

    /**
     * p = Removed price improving non-displayed liquidity
     */
    REMOVED_PRICE_IMPROVING_NON_DISPLAYED_LIQUIDITY('p'),

    /**
     * N = Passive Midpoint Execution
     */
    PASSIVE_MIDPOINT_EXECUTION('N');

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
