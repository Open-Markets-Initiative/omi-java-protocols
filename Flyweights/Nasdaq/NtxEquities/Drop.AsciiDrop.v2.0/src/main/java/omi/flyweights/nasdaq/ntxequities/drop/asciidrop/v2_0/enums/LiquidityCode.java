package omi.flyweights.nasdaq.ntxequities.drop.asciidrop.v2_0.enums;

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
     * F = Added or Opening Trade (on NYSE)
     */
    ADDED_OR_OPENING_TRADE_ON_NYSE('F'),

    /**
     * G = Odd Lot or On-Close order (on NYSE)
     */
    ODD_LOT_OR_ON_CLOSE_ORDER_ON_NYSE('G'),

    /**
     * O = Opening Cross (billable)
     */
    OPENING_CROSS_BILLABLE('O'),

    /**
     * M = Opening Cross (non-billable)
     */
    OPENING_CROSS_NON_BILLABLE('M'),

    /**
     * C = Closing Cross (billable)
     */
    CLOSING_CROSS_BILLABLE('C'),

    /**
     * L = Closing Cross (non-billable)
     */
    CLOSING_CROSS_NON_BILLABLE('L'),

    /**
     * H = Halt/IPO Cross (billable)
     */
    HALT_IPO_CROSS_BILLABLE('H'),

    /**
     * K = Halt/IPO Cross (non-billable)
     */
    HALT_IPO_CROSS_NON_BILLABLE('K'),

    /**
     * I = Intraday and post-market crosses
     */
    INTRADAY_AND_POST_MARKET_CROSSES('I'),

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
     * m = Removed liquidity at a midpoint
     */
    REMOVED_LIQUIDITY_AT_A_MIDPOINT('m'),

    /**
     * k = Added liquidity via a midpoint order
     */
    ADDED_LIQUIDITY_VIA_A_MIDPOINT_ORDER('k');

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
