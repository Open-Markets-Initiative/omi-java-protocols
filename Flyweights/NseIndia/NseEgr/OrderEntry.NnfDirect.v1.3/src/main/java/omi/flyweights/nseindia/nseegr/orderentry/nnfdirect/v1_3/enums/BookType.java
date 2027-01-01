package omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.enums;

/**
 * This field should contain the type of order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BookType {

    /**
     * Regular Lot Order, in the Normal Market
     */
    REGULAR_LOT_ORDER((short) 1),

    /**
     * Special Terms Order, in the Normal Market
     */
    SPECIAL_TERMS_ORDER((short) 2),

    /**
     * Stop Loss Order, in the Normal Market
     */
    STOP_LOSS_ORDER((short) 3),

    /**
     * Auction Order, in the Auction Market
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
