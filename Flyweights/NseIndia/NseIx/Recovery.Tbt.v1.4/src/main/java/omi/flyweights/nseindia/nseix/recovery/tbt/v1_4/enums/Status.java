package omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.enums;

/**
 * '0' Preopen, '1' Open, '2' Closed, '3' Preopen-end, '4' PreClose, '5' PreClose-end
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Status {

    /**
     * Preopen
     */
    PREOPEN((short) 0),

    /**
     * Open
     */
    OPEN((short) 1),

    /**
     * Closed
     */
    CLOSED((short) 2),

    /**
     * Preopen End
     */
    PREOPEN_END((short) 3),

    /**
     * Pre Close
     */
    PRE_CLOSE((short) 4),

    /**
     * Pre Close End
     */
    PRE_CLOSE_END((short) 5);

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
