package omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.enums;

/**
 * Cancel orders on logout/disconnection of session
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AutoCancel {

    /**
     * Do Not Cancel
     */
    DO_NOT_CANCEL((short) 0),

    /**
     * Conform To Users Configuration
     */
    CONFORM_TO_USERS_CONFIGURATION((short) 1);

    private static final AutoCancel[] BY_WIRE = new AutoCancel[256];

    static {
        for (AutoCancel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AutoCancel(short wire) {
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
    public static AutoCancel get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
