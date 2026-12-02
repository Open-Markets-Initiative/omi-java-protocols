package omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_14.enums;

/**
 * Execution instruction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecInst {

    /**
     * Intermarket Sweep Directed Or Book Post Only
     */
    INTERMARKET_SWEEP_DIRECTED_OR_BOOK_POST_ONLY('f'),

    /**
     * Market Peg Peg Buy Sell To Nbbo Offer Bid
     */
    MARKET_PEG_PEG_BUY_SELL_TO_NBBO_OFFER_BID('P'),

    /**
     * See Cboe Titanium U.S. Equities Market Maker Specification
     */
    MARKET_MAKER_PEG('Q'),

    /**
     * Primary Peg Peg Buy Sell To Nbb Bid Offer
     */
    PRIMARY_PEG_PEG_BUY_SELL_TO_NBB_BID_OFFER('R'),

    /**
     * Supplemental Peg Order
     */
    SUPPLEMENTAL_PEG_ORDER('U'),

    /**
     * Midpoint Peg To Nbbo Midpoint
     */
    MIDPOINT_PEG_TO_NBBO_MIDPOINT('M'),

    /**
     * Midpoint Peg To Nbbo Midpoint But Do Not Match When Nbbo Is Locked
     */
    MIDPOINT_PEG_TO_NBBO_MIDPOINT_BUT_DO_NOT_MATCH_WHEN_NBBO_IS_LOCKED('m'),

    /**
     * Alternate Midpoint Less Aggressive Of Midpoint And 1 Tick Inside Nbbo
     */
    ALTERNATE_MIDPOINT_LESS_AGGRESSIVE_OF_MIDPOINT_AND_1_TICK_INSIDE_NBBO('L'),

    /**
     * EDGA and EDGX
     */
    MIDPOINT_DISCRETIONARY_ORDER('d'),

    /**
     * EDGA and EDGX
     */
    MIDPOINT_DISCRETIONARY_ORDER_WITH_QUOTE_DEPLETION_PROTECTION('e'),

    /**
     * BZX; see the Cboe Titanium U.S. Equities Auction Process Specification
     */
    LATE_FOR_USE_WITH_AUCTION_ONLY_ORDERS('r'),

    /**
     * BZX and EDGX
     */
    LISTING_MARKET_OPENING_FOR_ROOC_ROUT_STRATEGY_ONLY('o'),

    /**
     * BZX and EDGX
     */
    LISTING_MARKET_CLOSE_FOR_ROOC_ROUT_STRATEGY_ONLY('c'),

    /**
     * BZX and EDGX; for ROOC RoutStrategy strategy only; also eligible for participation in halt auctions
     */
    BOTH_LISTING_MARKET_OPEN_AND_CLOSE('a');

    private static final ExecInst[] BY_WIRE = new ExecInst[256];

    static {
        for (ExecInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExecInst(char wire) {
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
    public static ExecInst get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
