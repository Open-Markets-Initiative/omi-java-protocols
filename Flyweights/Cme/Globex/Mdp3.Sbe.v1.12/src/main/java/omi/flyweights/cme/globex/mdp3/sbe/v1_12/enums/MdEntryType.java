package omi.flyweights.cme.globex.mdp3.sbe.v1_12.enums;

/**
 * Market Data entry type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MdEntryType {

    /**
     * Bid
     */
    BID('0'),

    /**
     * Offer
     */
    OFFER('1'),

    /**
     * Trade
     */
    TRADE('2'),

    /**
     * Open Price
     */
    OPEN_PRICE('4'),

    /**
     * Settlement Price
     */
    SETTLEMENT_PRICE('6'),

    /**
     * Trading Session High Price
     */
    TRADING_SESSION_HIGH_PRICE('7'),

    /**
     * Trading Session Low Price
     */
    TRADING_SESSION_LOW_PRICE('8'),

    /**
     * Trading Session Volume Weighted Average Price
     */
    VWAP('9'),

    /**
     * Cleared Volume
     */
    CLEARED_VOLUME('B'),

    /**
     * Open Interest
     */
    OPEN_INTEREST('C'),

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
     * Session High Bid
     */
    SESSION_HIGH_BID('N'),

    /**
     * Session Low Offer
     */
    SESSION_LOW_OFFER('O'),

    /**
     * Fixing Price
     */
    FIXING_PRICE('W'),

    /**
     * Electronic Volume
     */
    ELECTRONIC_VOLUME('e'),

    /**
     * Threshold Limits and Price Band Variation
     */
    THRESHOLD_LIMITSAND_PRICE_BAND_VARIATION('g'),

    /**
     * Market Best Offer
     */
    MARKET_BEST_OFFER('w'),

    /**
     * Market Best Bid
     */
    MARKET_BEST_BID('x');

    private static final MdEntryType[] BY_WIRE = new MdEntryType[256];

    static {
        for (MdEntryType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MdEntryType(char wire) {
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
    public static MdEntryType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
