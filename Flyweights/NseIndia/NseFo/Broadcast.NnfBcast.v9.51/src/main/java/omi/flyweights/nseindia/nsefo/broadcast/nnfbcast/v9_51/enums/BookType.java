package omi.flyweights.nseindia.nsefo.broadcast.nnfbcast.v9_51.enums;

/**
 * Book the orders belong to
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BookType {

    /**
     * Normal Market
     */
    REGULAR_LOT_ORDER((short) 1),

    /**
     * Normal Market
     */
    SPECIAL_TERMS_ORDER((short) 2),

    /**
     * Normal Market
     */
    STOP_LOSS_MIT_ORDER((short) 3),

    /**
     * Normal Market, not used
     */
    NEGOTIATED_ORDER((short) 4),

    /**
     * Odd Lot Market, not used
     */
    ODD_LOT_ORDER((short) 5),

    /**
     * Spot Market, not used
     */
    SPOT_ORDER((short) 6),

    /**
     * Auction Market, not used
     */
    AUCTION_ORDER((short) 7);

    private static final BookType[] VALUES = values();

    private final short wire;

    BookType(short wire) {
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
    public static BookType get(short wire) {
        for (BookType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
