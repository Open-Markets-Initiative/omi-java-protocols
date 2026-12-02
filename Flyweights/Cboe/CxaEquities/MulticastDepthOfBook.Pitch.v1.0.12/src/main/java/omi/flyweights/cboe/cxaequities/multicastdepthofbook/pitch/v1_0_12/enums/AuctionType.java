package omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.enums;

/**
 * Auction type.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionType {

    /**
     * Opening Intraday Auction
     */
    OPENING_INTRADAY_AUCTION('O'),

    /**
     * Closing Auction
     */
    CLOSING_AUCTION('C'),

    /**
     * Halt Auction Re Opening
     */
    HALT_AUCTION_RE_OPENING('H');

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
