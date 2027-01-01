package omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.enums;

/**
 * Book type the order belongs to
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
     * Stop Loss Order
     */
    STOP_LOSS_ORDER((short) 3),

    /**
     * Negotiated Order
     */
    NEGOTIATED_ORDER((short) 4),

    /**
     * Odd Lot Order
     */
    ODD_LOT_ORDER((short) 5),

    /**
     * Spot Order
     */
    SPOT_ORDER((short) 6),

    /**
     * Auction Order
     */
    AUCTION_ORDER((short) 7),

    /**
     * Call Auction 1
     */
    CALL_AUCTION_1((short) 11),

    /**
     * Call Auction 2
     */
    CALL_AUCTION_2((short) 12);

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
