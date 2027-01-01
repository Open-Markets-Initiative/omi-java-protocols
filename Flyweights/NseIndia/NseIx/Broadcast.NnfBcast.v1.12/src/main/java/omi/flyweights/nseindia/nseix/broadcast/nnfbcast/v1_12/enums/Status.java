package omi.flyweights.nseindia.nseix.broadcast.nnfbcast.v1_12.enums;

/**
 * Status of the security in this market
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Status {

    /**
     * Preopen
     */
    PREOPEN((short) 1),

    /**
     * Open
     */
    OPEN((short) 2),

    /**
     * Suspended
     */
    SUSPENDED((short) 3),

    /**
     * Price Discovery
     */
    PRICE_DISCOVERY((short) 4),

    /**
     * Preclose
     */
    PRECLOSE((short) 5);

    private static final Status[] VALUES = values();

    private final short wire;

    Status(short wire) {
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
    public static Status get(short wire) {
        for (Status value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
