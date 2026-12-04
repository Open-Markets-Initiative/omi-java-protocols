package omi.flyweights.cme.globex.streamlined.sbe.v5_9.enums;

/**
 * Indicates Market Data Entry Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MdEntryTypeIndices {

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
     * Index Value
     */
    INDEX_VALUE('3'),

    /**
     * Opening Value
     */
    OPENING_VALUE('4'),

    /**
     * Closing Price
     */
    CLOSING_PRICE('5'),

    /**
     * Settlement Price
     */
    SETTLEMENT_PRICE('6'),

    /**
     * Session High Price
     */
    SESSION_HIGH_PRICE('7'),

    /**
     * Session Low Price
     */
    SESSION_LOW_PRICE('8'),

    /**
     * Trade Volume
     */
    TRADE_VOLUME('e');

    private static final MdEntryTypeIndices[] BY_WIRE = new MdEntryTypeIndices[256];

    static {
        for (MdEntryTypeIndices value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MdEntryTypeIndices(char wire) {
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
    public static MdEntryTypeIndices get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
