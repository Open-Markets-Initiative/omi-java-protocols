package omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.enums;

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
     * Opening Price
     */
    OPENING_PRICE('4'),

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
     * Trading Session VWAP
     */
    TRADING_SESSION_VWAP('9'),

    /**
     * Trade Volume
     */
    TRADE_VOLUME('B'),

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
     * Empty Book
     */
    EMPTY_BOOK('J'),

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
    THRESHOLD_LIMITS_AND_PRICE_BAND_VARIATION('g');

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
