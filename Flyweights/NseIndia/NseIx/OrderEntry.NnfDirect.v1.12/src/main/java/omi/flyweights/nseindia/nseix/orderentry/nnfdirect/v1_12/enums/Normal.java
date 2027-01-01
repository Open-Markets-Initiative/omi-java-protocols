package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

/**
 * Status of the normal market
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Normal {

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

    private static final Normal[] VALUES = values();

    private final short wire;

    Normal(short wire) {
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
    public static Normal get(short wire) {
        for (Normal value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
