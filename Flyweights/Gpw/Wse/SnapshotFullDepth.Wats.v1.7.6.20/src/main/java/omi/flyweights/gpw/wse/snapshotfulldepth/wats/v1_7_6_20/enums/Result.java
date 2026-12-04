package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * see the LoginResult description
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Result {

    /**
     * Successful login
     */
    OK((short) 1),

    /**
     * Authorization failure
     */
    INVALID_TOKEN((short) 2),

    /**
     * Already logged in
     */
    ALREADY_LOGGED_IN((short) 3),

    /**
     * Login is currently unavailable due to reasons such as service unavailability
     */
    LOGIN_NOT_ALLOWED((short) 4),

    /**
     * Other errors
     */
    OTHER((short) 5);

    private static final Result[] BY_WIRE = new Result[256];

    static {
        for (Result value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Result(short wire) {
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
    public static Result get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
