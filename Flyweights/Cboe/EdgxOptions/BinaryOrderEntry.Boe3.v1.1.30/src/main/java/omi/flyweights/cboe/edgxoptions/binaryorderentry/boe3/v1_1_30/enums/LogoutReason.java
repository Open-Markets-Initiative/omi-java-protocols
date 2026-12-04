package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums;

/**
 * reason for the logout
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LogoutReason {

    /**
     * User Requested
     */
    USER_REQUESTED('U'),

    /**
     * End Of Day
     */
    END_OF_DAY('E'),

    /**
     * Administrative
     */
    ADMINISTRATIVE('A'),

    /**
     * Protocol Violation
     */
    PROTOCOL_VIOLATION('!');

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
