package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Auction type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AuctionOrigin {

    /**
     * No Auction
     */
    NO_AUCTION((short) 0),

    /**
     * Manual Auction
     */
    MANUAL_AUCTION((short) 100),

    /**
     * Opening Auction Is Extended
     */
    OPENING_AUCTION_IS_EXTENDED((short) 101),

    /**
     * Closing Auction Is Extended
     */
    CLOSING_AUCTION_IS_EXTENDED((short) 102),

    /**
     * Volatility Auction
     */
    VOLATILITY_AUCTION((short) 103),

    /**
     * Other
     */
    OTHER((short) 200);

    private static final AuctionOrigin[] BY_WIRE = new AuctionOrigin[256];

    static {
        for (AuctionOrigin value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AuctionOrigin(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static AuctionOrigin get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
