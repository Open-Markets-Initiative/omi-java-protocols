package omi.flyweights.txse.txseequities.feed.rake.v1_1.enums;

/**
 * Enum ExcessAuctionSide. Side with surplus Auction-Only volume.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ExcessAuctionSide {

    /**
     * Buy and sell Auction-Only interest are balanced (equal volume on each side), or no Auction-Only interest is currently in the book.
     */
    EQUAL((byte) 0),

    /**
     * Buy interest exceeds sell interest.
     */
    BUY((byte) 1),

    /**
     * Sell interest exceeds buy interest.
     */
    SELL((byte) 2);

    private static final ExcessAuctionSide[] BY_WIRE = new ExcessAuctionSide[256];

    static {
        for (ExcessAuctionSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    ExcessAuctionSide(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ExcessAuctionSide get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
