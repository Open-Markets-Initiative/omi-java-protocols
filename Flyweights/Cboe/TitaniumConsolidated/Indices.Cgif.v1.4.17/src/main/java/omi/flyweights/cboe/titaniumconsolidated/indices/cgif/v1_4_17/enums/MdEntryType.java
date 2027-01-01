package omi.flyweights.cboe.titaniumconsolidated.indices.cgif.v1_4_17.enums;

/**
 * Market Data Entry Type. 0 = Bid, 1 = Ask, 3 = Index Value, 5 = Close Value, 6 = Settlement / EDSP Price.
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
     * Index Value
     */
    INDEX_VALUE('3'),

    /**
     * Close Value
     */
    CLOSE_VALUE('5'),

    /**
     * Settlement / EDSP Price
     */
    SETTLEMENT('6');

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
