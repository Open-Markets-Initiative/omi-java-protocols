package omi.flyweights.cme.brokertec.ustreasury.sbe.v10_1.enums;

/**
 * Indicates the type of Market Data entry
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
     * Close Price
     */
    CLOSE_PRICE('5'),

    /**
     * Trading Session High Price
     */
    HIGH_TRADE_PRICE('7'),

    /**
     * Trading Session Low Price
     */
    LOW_TRADE_PRICE('8'),

    /**
     * VWAP or VWAY
     */
    VWAP('9'),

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
    BOOK_RESET('J');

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
