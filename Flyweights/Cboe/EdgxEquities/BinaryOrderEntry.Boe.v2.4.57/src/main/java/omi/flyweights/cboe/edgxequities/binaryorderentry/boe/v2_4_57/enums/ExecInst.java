package omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_57.enums;

/**
 * Defines the ExecInst values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecInst {

    /**
     * Intermarket Sweep (Directed or Book/Post only)
     */
    INTERMARKET_SWEEP('f'),

    /**
     * Market Peg (peg Buy [Sell] to NBBO Offer [Bid])
     */
    MARKET_PEG('P'),

    /**
     * Market Maker Peg (see Cboe Titanium U.S. Equities Market Maker Specification)
     */
    MARKET_MAKER_PEG('Q'),

    /**
     * Primary Peg (peg Buy [Sell] to NBB Bid [Offer])
     */
    PRIMARY_PEG('R'),

    /**
     * Supplemental Peg Order
     */
    SUPPLEMENTAL_PEG_ORDER('U'),

    /**
     * Midpoint (peg to NBBO Midpoint)
     */
    MIDPOINT('M'),

    /**
     * Midpoint (peg to NBBO Midpoint, but do not match when NBBO is locked)
     */
    MIDPOINT_PEG_BUT_NO_MATCH_ON_NBBO_LOCK('m'),

    /**
     * Alternate Midpoint (less aggressive of midpoint and 1 tick inside NBBO) EDGA and EDGX:
     */
    ALTERNATE_MIDPOINT('L'),

    /**
     * Midpoint Discretionary Order
     */
    MIDPOINT_DISCRETIONARY_ORDER('d'),

    /**
     * Midpoint Discretionary Order with Quote Depletion Protection BZX:
     */
    MIDPOINT_DISCRETIONARY_ORDER_WITH_QUOTE_DEPLETION_PROTECTION('e'),

    /**
     * Late (for use with Auction Only orders); see the Cboe Titanium U.S. Equities Auction Process Specification BZX and EDGX:
     */
    LATE('r'),

    /**
     * Listing Market Opening (for ROOC RoutStrategy only)
     */
    LISTING_MARKET_OPENING('o'),

    /**
     * Listing Market Close (for ROOC RoutStrategy only)
     */
    LISTING_MARKET_CLOSE('c'),

    /**
     * Both Listing Market Open and Close (for ROOC RoutStrategy strategy only; also eligible for participation in halt auctions)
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
