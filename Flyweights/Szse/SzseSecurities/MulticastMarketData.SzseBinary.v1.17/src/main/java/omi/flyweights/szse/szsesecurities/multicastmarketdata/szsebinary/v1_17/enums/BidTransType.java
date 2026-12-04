package omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums;

/**
 * Bid transaction type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum BidTransType {

    /**
     * Bid Reservation Declaration
     */
    BID_RESERVATION_DECLARATION(1),

    /**
     * Bid Initiation Declaration
     */
    BID_INITIATION_DECLARATION(2),

    /**
     * Bid Price Declaration
     */
    BID_PRICE_DECLARATION(3);

    private static final BidTransType[] VALUES = values();

    private final int wire;

    BidTransType(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static BidTransType get(int wire) {
        for (BidTransType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
