package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

/**
 * Market of the counter order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CounterOrderMktType {

    /**
     * Normal Market
     */
    NORMAL_MARKET((short) 1),

    /**
     * Odd Lot Market
     */
    ODD_LOT_MARKET((short) 2),

    /**
     * Spot Market
     */
    SPOT_MARKET((short) 3),

    /**
     * Auction Market
     */
    AUCTION_MARKET((short) 4);

    private static final CounterOrderMktType[] VALUES = values();

    private final short wire;

    CounterOrderMktType(short wire) {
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
    public static CounterOrderMktType get(short wire) {
        for (CounterOrderMktType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
