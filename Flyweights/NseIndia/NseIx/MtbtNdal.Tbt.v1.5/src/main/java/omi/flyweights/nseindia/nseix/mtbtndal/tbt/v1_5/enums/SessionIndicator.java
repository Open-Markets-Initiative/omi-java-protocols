package omi.flyweights.nseindia.nseix.mtbtndal.tbt.v1_5.enums;

/**
 * Trading session
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SessionIndicator {

    /**
     * T Session
     */
    T_SESSION((short) 1),

    /**
     * T 1 Session
     */
    T1_SESSION((short) 2);

    private static final SessionIndicator[] VALUES = values();

    private final short wire;

    SessionIndicator(short wire) {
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
    public static SessionIndicator get(short wire) {
        for (SessionIndicator value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
