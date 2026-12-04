package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * MDEntryType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MdEntryTypeOptional {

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
     * OpeningPrice
     */
    OPENING_PRICE('4'),

    /**
     * ClosingPrice
     */
    CLOSING_PRICE('5'),

    /**
     * HighPrice
     */
    HIGH_PRICE('7'),

    /**
     * LowPrice
     */
    LOW_PRICE('8'),

    /**
     * VWAP
     */
    VWAP('9'),

    /**
     * LastTradedPrice
     */
    LAST_TRADED_PRICE('g'),

    /**
     * NullMarket
     */
    NULL_MARKET('J'),

    /**
     * MDEntryType
     */
    NO_VALUE('0');

    private static final MdEntryTypeOptional[] BY_WIRE = new MdEntryTypeOptional[256];

    static {
        for (MdEntryTypeOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MdEntryTypeOptional(char wire) {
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
    public static MdEntryTypeOptional get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
