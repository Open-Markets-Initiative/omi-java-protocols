package omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.enums;

/**
 * Type of auction.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionType {

    /**
     * Re Opening Auction
     */
    RE_OPENING_AUCTION('A'),

    /**
     * Closing Auction
     */
    CLOSING_AUCTION('C'),

    /**
     * Opening Auction
     */
    OPENING_AUCTION('O'),

    /**
     * Intra Day Auction
     */
    INTRA_DAY_AUCTION('K'),

    /**
     * Not An Auction Trade
     */
    NOT_AN_AUCTION_TRADE(' ');

    private static final AuctionType[] BY_WIRE = new AuctionType[256];

    static {
        for (AuctionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AuctionType(char wire) {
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
    public static AuctionType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
