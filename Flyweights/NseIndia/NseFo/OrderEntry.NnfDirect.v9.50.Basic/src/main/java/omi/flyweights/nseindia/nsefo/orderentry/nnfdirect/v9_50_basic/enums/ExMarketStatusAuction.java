package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums;

/**
 * Status of the auction market
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExMarketStatusAuction {

    /**
     * Pre Open
     */
    PRE_OPEN((short) 0),

    /**
     * Open
     */
    OPEN((short) 1),

    /**
     * Closed
     */
    CLOSED((short) 2),

    /**
     * Pre Open Ended
     */
    PRE_OPEN_ENDED((short) 3),

    /**
     * Postclose
     */
    POSTCLOSE((short) 4);

    private static final ExMarketStatusAuction[] VALUES = values();

    private final short wire;

    ExMarketStatusAuction(short wire) {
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
    public static ExMarketStatusAuction get(short wire) {
        for (ExMarketStatusAuction value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
