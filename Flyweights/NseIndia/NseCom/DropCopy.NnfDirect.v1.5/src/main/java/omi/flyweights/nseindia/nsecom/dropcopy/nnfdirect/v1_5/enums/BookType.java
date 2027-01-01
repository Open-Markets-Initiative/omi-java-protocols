package omi.flyweights.nseindia.nsecom.dropcopy.nnfdirect.v1_5.enums;

/**
 * Book the order belongs to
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
     * Stop Loss Mit Order
     */
    STOP_LOSS_MIT_ORDER((short) 3),

    /**
     * Negotiated Order Not Used
     */
    NEGOTIATED_ORDER_NOT_USED((short) 4),

    /**
     * Odd Lot Order Not Used
     */
    ODD_LOT_ORDER_NOT_USED((short) 5),

    /**
     * Spot Order Not Used
     */
    SPOT_ORDER_NOT_USED((short) 6),

    /**
     * Auction Order Not Used
     */
    AUCTION_ORDER_NOT_USED((short) 7);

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
