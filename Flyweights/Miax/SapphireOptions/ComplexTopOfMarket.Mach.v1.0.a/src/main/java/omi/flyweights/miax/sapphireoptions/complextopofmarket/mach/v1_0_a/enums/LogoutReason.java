package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.enums;

/**
 * Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LogoutReason {

    /**
     * Graceful Logout (Done for now)
     */
    GRACEFUL_LOGOUT(' '),

    /**
     * Bad SesM Packet
     */
    BAD_SESM_PACKET('B'),

    /**
     * Timed out waiting for Login Packet
     */
    TIMED_OUT_WAITING_FOR_LOGIN_PACKET('L'),

    /**
     * Application terminating connection
     */
    APPLICATION_TERMINATING_CONNECTION('A');

    private static final LogoutReason[] BY_WIRE = new LogoutReason[256];

    static {
        for (LogoutReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LogoutReason(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static LogoutReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
