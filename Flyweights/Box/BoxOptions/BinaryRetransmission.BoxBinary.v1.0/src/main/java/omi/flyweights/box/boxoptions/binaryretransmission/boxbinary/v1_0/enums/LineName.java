package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

/**
 * Specific line name for which market data retransmission is being requested
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LineName {

    /**
     * Top Of Book
     */
    TOP_OF_BOOK('1'),

    /**
     * Market Depth
     */
    MARKET_DEPTH('5'),

    /**
     * Complex
     */
    COMPLEX('C'),

    /**
     * Auction
     */
    AUCTION('P'),

    /**
     * Dictionary
     */
    DICTIONARY('D'),

    /**
     * Snapshot Top Of Book
     */
    SNAPSHOT_TOP_OF_BOOK('T'),

    /**
     * Snapshot Of Market Depth
     */
    SNAPSHOT_OF_MARKET_DEPTH('M');

    private static final LineName[] BY_WIRE = new LineName[256];

    static {
        for (LineName value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LineName(char wire) {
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
    public static LineName get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
