package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums;

/**
 * Whether the outage is starting or ending
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OutageStatus {

    /**
     * End Of Outage
     */
    END_OF_OUTAGE((short) 0),

    /**
     * Start Of Outage
     */
    START_OF_OUTAGE((short) 1);

    private static final OutageStatus[] VALUES = values();

    private final short wire;

    OutageStatus(short wire) {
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
    public static OutageStatus get(short wire) {
        for (OutageStatus value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
