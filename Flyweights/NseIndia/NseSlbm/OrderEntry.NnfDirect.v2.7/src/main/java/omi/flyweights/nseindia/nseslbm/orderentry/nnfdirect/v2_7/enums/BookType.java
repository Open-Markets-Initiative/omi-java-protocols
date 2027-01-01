package omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums;

/**
 * Type of order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BookType {

    /**
     * Normal market
     */
    REGULAR_LOT_ORDER((short) 1),

    /**
     * Normal market
     */
    SPECIAL_TERMS_ORDER((short) 2),

    /**
     * Normal market
     */
    STOP_LOSS_ORDER((short) 3),

    /**
     * Normal market
     */
    NEGOTIATED_ORDER((short) 4),

    /**
     * Odd lot market
     */
    ODD_LOT_ORDER((short) 5),

    /**
     * Spot market
     */
    SPOT_ORDER((short) 6),

    /**
     * Auction market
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
