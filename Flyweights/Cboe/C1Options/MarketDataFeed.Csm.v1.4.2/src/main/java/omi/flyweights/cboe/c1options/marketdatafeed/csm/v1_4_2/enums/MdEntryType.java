package omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.enums;

/**
 * Side of book for this entry.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MdEntryType {

    /**
     * Bid
     */
    BID('0'),

    /**
     * Ask
     */
    ASK('1'),

    /**
     * Trade (LastSale)
     */
    TRADE('2'),

    /**
     * Index Value (Used only in Index Value messages)
     */
    INDEX_VALUE('3'),

    /**
     * Opening Price
     */
    OPENING_PRICE('4'),

    /**
     * Settlement value (Used only in Settlement messages)
     */
    SETTLEMENT_VALUE('6'),

    /**
     * High (Trading Session High Price)
     */
    HIGH('7'),

    /**
     * Low (Trading Session Low Price)
     */
    LOW('8');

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
