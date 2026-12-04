package omi.flyweights.cboe.edgxequities.multicastdepthofbook.pitch.v2_41_87.enums;

/**
 * A = Accepting Orders for Queuing, E = Early Trading (BYX, BZX, and EDGA only) (Effective 02/01/27), H = Halted, L = Late / Post-Market Trading (Effective 02/01/27), O = Overnight Trading (EDGX only) (Effective 02/01/27), P = Pre-Market Trading (Effective 02/01/27), Q = Quote-Only (Cboe listings), S = Exchange Specific Suspension, T = Trading (Effective 02/01/27, Regular Trading Hours).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Accepting Orders For Queuing
     */
    ACCEPTING_ORDERS_FOR_QUEUING('A'),

    /**
     * Effective 02/01/27
     */
    EARLY_TRADING_BYX_BZX_AND_EDGA_ONLY('E'),

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Effective 02/01/27
     */
    LATE_POST_MARKET_TRADING('L'),

    /**
     * Effective 02/01/27
     */
    OVERNIGHT_TRADING_EDGX_ONLY('O'),

    /**
     * Effective 02/01/27
     */
    PRE_MARKET_TRADING('P'),

    /**
     * Quote Only Cboe Listings
     */
    QUOTE_ONLY_CBOE_LISTINGS('Q'),

    /**
     * Exchange Specific Suspension
     */
    EXCHANGE_SPECIFIC_SUSPENSION('S'),

    /**
     * Effective 02/01/27, Regular Trading Hours
     */
    TRADING('T');

    private static final TradingStatus[] BY_WIRE = new TradingStatus[256];

    static {
        for (TradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingStatus(char wire) {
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
    public static TradingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
