package omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums;

/**
 * Start or end of the outage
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
     * Preopen extended
     */
    PREOPEN_EXTENDED((short) 4);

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
