package omi.flyweights.eurex.t7.edci.fbe.v15_0.enums;

/**
 * Defines the UserStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UserStatus {

    /**
     * Forced user logout by exchange
     */
    USER_FORCED_LOGOUT((short) 7),

    /**
     * Admission to trading suspended
     */
    USER_STOPPED((short) 10),

    /**
     * Suspension revoked
     */
    USER_RELEASED((short) 11),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final UserStatus[] BY_WIRE = new UserStatus[256];

    static {
        for (UserStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    UserStatus(short wire) {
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
    public static UserStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
