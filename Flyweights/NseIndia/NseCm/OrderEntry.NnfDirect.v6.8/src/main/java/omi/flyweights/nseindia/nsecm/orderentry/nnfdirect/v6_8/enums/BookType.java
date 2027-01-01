package omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_8.enums;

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
     * Odd Lot Order, in the Odd Lot Market
     */
    ODD_LOT_ORDER((short) 5),

    /**
     * Spot Order, in the Spot Market
     */
    SPOT_ORDER((short) 6),

    /**
     * Auction Order, in the Auction Market
     */
    AUCTION_ORDER((short) 7),

    /**
     * Call Auction1, in the first call auction market
     */
    CALL_AUCTION_1((short) 11),

    /**
     * Call Auction2, in the second call auction market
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
