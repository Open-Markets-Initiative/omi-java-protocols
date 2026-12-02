package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * Liquidity flag the order received. See Appendix E
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityFlag {

    /**
     * Order added liquidity
     */
    ORDER_ADDED_LIQUIDITY('A'),

    /**
     * Order removed liquidity
     */
    ORDER_REMOVED_LIQUIDITY('R'),

    /**
     * Order added hidden liquidity
     */
    ORDER_ADDED_HIDDEN_LIQUIDITY('a'),

    /**
     * Order removed hidden liquidity
     */
    ORDER_REMOVED_HIDDEN_LIQUIDITY('r'),

    /**
     * Order added hidden liquidity at-the-touch
     */
    ORDER_ADDED_HIDDEN_LIQUIDITY_AT_THE_TOUCH('d'),

    /**
     * Order removed hidden liquidity at-the-touch
     */
    ORDER_REMOVED_HIDDEN_LIQUIDITY_AT_THE_TOUCH('D'),

    /**
     * Order added GEF liquidity
     */
    ORDER_ADDED_GEF_LIQUIDITY('g'),

    /**
     * Order removed GEF liquidity
     */
    ORDER_REMOVED_GEF_LIQUIDITY('G'),

    /**
     * Market On Close
     */
    MARKET_ON_CLOSE('C'),

    /**
     * Displayed, liquidity-adding order improves the NBBO
     */
    DISPLAYED_LIQUIDITY_ADDING_ORDER_IMPROVES_THE_NBBO('S'),

    /**
     * Opening/Closing Auction
     */
    OPENING_CLOSING_AUCTION('O'),

    /**
     * Last Sale Trading Session (TSX/TSXV)
     */
    LAST_SALE_TRADING_SESSION('E'),

    /**
     * M-ELO
     */
    M_ELO('L'),

    /**
     * CXD PureStream rate-based execution
     */
    CXD_PURE_STREAM_RATE_BASED_EXECUTION('P'),

    /**
     * CXD PureStream LS mid-point block removed liquidity
     */
    CXD_PURE_STREAM_LS_MIDPOINT_BLOCK_REMOVED_LIQUIDITY('M'),

    /**
     * XFT
     */
    XFT('F');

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
