package omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.enums;

/**
 * '1' T Session, '2' T+1 Session
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SessionIndc {

    /**
     * T Session
     */
    T_SESSION((short) 1),

    /**
     * T 1 Session
     */
    T1_SESSION((short) 2);

    private static final SessionIndc[] VALUES = values();

    private final short wire;

    SessionIndc(short wire) {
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
    public static SessionIndc get(short wire) {
        for (SessionIndc value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
