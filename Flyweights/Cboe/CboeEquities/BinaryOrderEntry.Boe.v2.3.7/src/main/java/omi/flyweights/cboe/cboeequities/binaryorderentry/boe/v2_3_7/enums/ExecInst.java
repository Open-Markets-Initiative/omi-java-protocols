package omi.flyweights.cboe.cboeequities.binaryorderentry.boe.v2_3_7.enums;

/**
 * Defines the ExecInst values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecInst {

    /**
     * Intermarket Sweep
     */
    INTERMARKET_SWEEP('f'),

    /**
     * Market Peg
     */
    MARKET_PEG('P'),

    /**
     * Market Marker Peg
     */
    MARKET_MARKER_PEG('Q'),

    /**
     * Primary Peg
     */
    PRIMARY_PEG('R'),

    /**
     * Supplemental Peg Order
     */
    SUPPLEMENTAL_PEG_ORDER('U'),

    /**
     * Midpoint Peg
     */
    MIDPOINT_PEG('M'),

    /**
     * Midpoint Peg But No Match On Nbbo Lock
     */
    MIDPOINT_PEG_BUT_NO_MATCH_ON_NBBO_LOCK('m'),

    /**
     * Alternate Midpoint
     */
    ALTERNATE_MIDPOINT('L'),

    /**
     * Late
     */
    LATE('r'),

    /**
     * Listing Market Opening
     */
    LISTING_MARKET_OPENING('o'),

    /**
     * Listing Market Close
     */
    LISTING_MARKET_CLOSE('c'),

    /**
     * Both Listing Market Open And Close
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
