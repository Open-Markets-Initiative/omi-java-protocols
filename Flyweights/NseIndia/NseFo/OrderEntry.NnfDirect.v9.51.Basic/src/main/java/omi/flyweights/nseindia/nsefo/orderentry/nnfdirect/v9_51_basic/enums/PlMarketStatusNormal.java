package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums;

/**
 * Status of the normal market
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PlMarketStatusNormal {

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

    private static final PlMarketStatusNormal[] VALUES = values();

    private final short wire;

    PlMarketStatusNormal(short wire) {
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
    public static PlMarketStatusNormal get(short wire) {
        for (PlMarketStatusNormal value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
