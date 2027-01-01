package omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_6.enums;

/**
 * Type of market.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketType {

    /**
     * Normal
     */
    NORMAL((short) 1),

    /**
     * Odd Lot
     */
    ODD_LOT((short) 2),

    /**
     * Spot
     */
    SPOT((short) 3),

    /**
     * Auction
     */
    AUCTION((short) 4),

    /**
     * Call Auction One
     */
    CALL_AUCTION_ONE((short) 5),

    /**
     * Call Auction Two
     */
    CALL_AUCTION_TWO((short) 6);

    private static final MarketType[] VALUES = values();

    private final short wire;

    MarketType(short wire) {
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
    public static MarketType get(short wire) {
        for (MarketType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
