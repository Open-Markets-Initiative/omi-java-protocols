package omi.flyweights.cme.globex.mdp3.sbe.v1_13.enums;

/**
 * Market Data entry type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MdEntryTypeBook {

    /**
     * Bid
     */
    BID('0'),

    /**
     * Offer
     */
    OFFER('1'),

    /**
     * Implied Bid
     */
    IMPLIED_BID('E'),

    /**
     * Implied Offer
     */
    IMPLIED_OFFER('F'),

    /**
     * Book Reset
     */
    BOOK_RESET('J'),

    /**
     * Market Best Offer
     */
    MARKET_BEST_OFFER('w'),

    /**
     * Market Best Bid
     */
    MARKET_BEST_BID('x');

    private static final MdEntryTypeBook[] BY_WIRE = new MdEntryTypeBook[256];

    static {
        for (MdEntryTypeBook value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MdEntryTypeBook(char wire) {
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
    public static MdEntryTypeBook get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
