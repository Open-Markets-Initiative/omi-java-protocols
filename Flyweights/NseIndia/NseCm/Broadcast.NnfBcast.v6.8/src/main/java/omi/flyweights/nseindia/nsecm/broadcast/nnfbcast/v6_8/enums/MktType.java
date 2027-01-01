package omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_8.enums;

/**
 * Market type, five for Call Auction 1 and six for Call Auction 2.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MktType {

    /**
     * Call Auction One
     */
    CALL_AUCTION_ONE((short) 5),

    /**
     * Call Auction Two
     */
    CALL_AUCTION_TWO((short) 6);

    private static final MktType[] VALUES = values();

    private final short wire;

    MktType(short wire) {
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
    public static MktType get(short wire) {
        for (MktType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
