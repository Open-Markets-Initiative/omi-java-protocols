package omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums;

/**
 * Type of auction that produced the trade.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionType {

    /**
     * Closing Auction
     */
    CLOSING_AUCTION('C'),

    /**
     * Opening Auction
     */
    OPENING_AUCTION('O'),

    /**
     * Volatility Auction
     */
    VOLATILITY_AUCTION('A'),

    /**
     * Re Opening Auction
     */
    RE_OPENING_AUCTION('E'),

    /**
     * Intra Day Auction
     */
    INTRA_DAY_AUCTION('K'),

    /**
     * Futures Close Out Auction
     */
    FUTURES_CLOSE_OUT_AUCTION('L'),

    /**
     * End Of Day Volume Auction Call
     */
    END_OF_DAY_VOLUME_AUCTION_CALL('D');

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
