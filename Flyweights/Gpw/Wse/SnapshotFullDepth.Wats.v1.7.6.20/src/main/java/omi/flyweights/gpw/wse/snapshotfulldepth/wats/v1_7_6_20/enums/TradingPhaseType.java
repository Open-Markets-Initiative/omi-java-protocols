package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Type of matching algorithm
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingPhaseType {

    /**
     * Continuous price and time
     */
    CONTINUOUS_PRICE_TIME((short) 1),

    /**
     * Continuous time at reference price
     */
    CONTINUOUS_REF_PRICE_TIME((short) 2),

    /**
     * Trade at last
     */
    CONTINUOUS_LAST_AUCTION_TIME((short) 3),

    /**
     * Opening auction
     */
    AUCTION_OPENING((short) 4),

    /**
     * Block transaction, exact matching
     */
    BLOCK_EXACT_MATCHING((short) 5),

    /**
     * Trading disabled, no matching
     */
    NO_TRADING_CLOSED((short) 6),

    /**
     * Uncrossing
     */
    UNCROSSING((short) 7),

    /**
     * Closing auction
     */
    AUCTION_CLOSING((short) 8),

    /**
     * Intraday auction
     */
    AUCTION_INTRADAY((short) 9),

    /**
     * Volatility auction after static collars breach
     */
    AUCTION_VOLATILITY_STATIC((short) 10),

    /**
     * Volatility auction after dynamic collars breach
     */
    AUCTION_VOLATILITY_DYNAMIC((short) 11),

    /**
     * Additional volatility auction after static collar breach
     */
    AUCTION_EXTENDED_VOLATILITY_STATIC((short) 12),

    /**
     * Additional volatility auction after dynamic collar breach
     */
    AUCTION_EXTENDED_VOLATILITY_DYNAMIC((short) 13),

    /**
     * Early Monitoring
     */
    NO_TRADING_EARLY_MONITORING((short) 14),

    /**
     * Late Monitoring
     */
    NO_TRADING_LATE_MONITORING((short) 15),

    /**
     * Hybrid normal trading
     */
    HYBRID((short) 16),

    /**
     * Hybrid buy only phase
     */
    HYBRID_BUY_ONLY((short) 17),

    /**
     * Hybrid pre trade phase
     */
    HYBRID_PRE_TRADE((short) 18),

    /**
     * A phase triggered whenever an instrument’s changes its status from RegulatorySuspension or MarketOperationSuspension before entering into continuous phase
     */
    UNSUSPENSION_AUCTION((short) 19),

    /**
     * Initial public offering phase
     */
    IPO((short) 20),

    /**
     * Tender offer phase
     */
    TENDER_OFFER((short) 21),

    /**
     * Hybrid pre trade BuyOnly phase
     */
    HYBRID_PRE_TRADE_BUY_ONLY((short) 22),

    /**
     * Instrument distribution phase
     */
    DISTRIBUTION((short) 23);

    private static final TradingPhaseType[] BY_WIRE = new TradingPhaseType[256];

    static {
        for (TradingPhaseType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingPhaseType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TradingPhaseType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
