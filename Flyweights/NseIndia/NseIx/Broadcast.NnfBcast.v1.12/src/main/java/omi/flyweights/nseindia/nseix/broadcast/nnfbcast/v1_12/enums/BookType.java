package omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.enums;

/**
 * Type of order of the underlying asset
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BookType {

    /**
     * Regular Lot Order
     */
    REGULAR_LOT_ORDER((short) 1),

    /**
     * Special Terms Order
     */
    SPECIAL_TERMS_ORDER((short) 2),

    /**
     * Stop Loss Or Mit Order
     */
    STOP_LOSS_OR_MIT_ORDER((short) 3),

    /**
     * Negotiated Order Or Nlt
     */
    NEGOTIATED_ORDER_OR_NLT((short) 4),

    /**
     * Not used
     */
    ODD_LOT_ORDER((short) 5),

    /**
     * Not used
     */
    SPOT_ORDER((short) 6),

    /**
     * Not used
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
