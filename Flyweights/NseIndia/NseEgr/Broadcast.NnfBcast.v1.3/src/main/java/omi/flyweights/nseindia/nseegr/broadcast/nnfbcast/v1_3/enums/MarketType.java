package omi.flyweights.nseindia.nseegr.broadcast.nnfbcast.v1_3.enums;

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
     * Auction
     */
    AUCTION((short) 4);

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
