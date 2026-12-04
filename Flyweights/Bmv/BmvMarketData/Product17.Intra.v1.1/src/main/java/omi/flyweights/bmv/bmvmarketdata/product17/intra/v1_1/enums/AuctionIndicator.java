package omi.flyweights.bmv.bmvmarketdata.product17.intra.v1_1.enums;

/**
 * "P" – Opening Auction "S" – Other Auctions " " – Continuous Market "N" – Not Applicable
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionIndicator {

    /**
     * Opening Auction
     */
    OPENING_AUCTION('P'),

    /**
     * Other Auctions
     */
    OTHER_AUCTIONS('S'),

    /**
     * Continuous Market
     */
    CONTINUOUS_MARKET(' '),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('N');

    private static final AuctionIndicator[] BY_WIRE = new AuctionIndicator[256];

    static {
        for (AuctionIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AuctionIndicator(char wire) {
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
    public static AuctionIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
