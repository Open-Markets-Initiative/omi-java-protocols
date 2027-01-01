package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_56.enums;

/**
 * logonRejectCode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LogonRejectCode {

    /**
     * Unknown_Connection_Identifier
     */
    UNKNOWN_CONNECTION_IDENTIFIER((short) 1),

    /**
     * System_unavailable
     */
    SYSTEM_UNAVAILABLE((short) 2),

    /**
     * Invalid_sequence_number
     */
    INVALID_SEQUENCE_NUMBER((short) 3),

    /**
     * Client_session_already_logged_on
     */
    CLIENT_SESSION_ALREADY_LOGGED_ON((short) 4),

    /**
     * Client_session_disabled
     */
    CLIENT_SESSION_DISABLED((short) 5),

    /**
     * Invalid_Queueing_Indicator
     */
    INVALID_QUEUEING_INDICATOR((short) 6),

    /**
     * Invalid_Logon_format
     */
    INVALID_LOGON_FORMAT((short) 7);

    private static final LogonRejectCode[] BY_WIRE = new LogonRejectCode[256];

    static {
        for (LogonRejectCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LogonRejectCode(short wire) {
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
    public static LogonRejectCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
