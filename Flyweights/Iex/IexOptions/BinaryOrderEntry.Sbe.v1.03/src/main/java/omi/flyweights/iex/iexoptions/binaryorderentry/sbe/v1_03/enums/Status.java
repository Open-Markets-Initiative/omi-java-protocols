package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * status
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Status {

    /**
     * Success
     */
    SUCCESS((short) 0),

    /**
     * SessionLevelReject
     */
    SESSION_LEVEL_REJECT((short) 1),

    /**
     * LogoutRequested
     */
    LOGOUT_REQUESTED((short) 2),

    /**
     * Unknown
     */
    UNKNOWN((short) 3),

    /**
     * InvalidLogonId
     */
    INVALID_LOGON_ID((short) 4),

    /**
     * InvalidToken
     */
    INVALID_TOKEN((short) 5),

    /**
     * AlreadyLoggedIn
     */
    ALREADY_LOGGED_IN((short) 6),

    /**
     * LoginTimeout
     */
    LOGIN_TIMEOUT((short) 7),

    /**
     * InvalidPacketLength
     */
    INVALID_PACKET_LENGTH((short) 8),

    /**
     * InvalidMessage
     */
    INVALID_MESSAGE((short) 9),

    /**
     * JoinRevoked
     */
    JOIN_REVOKED((short) 10),

    /**
     * HeartbeatTimeout
     */
    HEARTBEAT_TIMEOUT((short) 11),

    /**
     * MessageOutOfSequence
     */
    MESSAGE_OUT_OF_SEQUENCE((short) 12),

    /**
     * InvalidSubsessionId
     */
    INVALID_SUBSESSION_ID((short) 13),

    /**
     * SubsessionNotJoined
     */
    SUBSESSION_NOT_JOINED((short) 14),

    /**
     * DenialOfService
     */
    DENIAL_OF_SERVICE((short) 15),

    /**
     * InvalidArgument
     */
    INVALID_ARGUMENT((short) 16),

    /**
     * AlreadyJoined
     */
    ALREADY_JOINED((short) 17);

    private static final Status[] BY_WIRE = new Status[256];

    static {
        for (Status value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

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
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
