package omi.flyweights.moex.asts.orderentry.twime.v1_2.enums;

/**
 * TerminationCode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TerminationCode {

    /**
     * Finished
     */
    FINISHED((short) 0),

    /**
     * UnspecifiedError
     */
    UNSPECIFIED_ERROR((short) 1),

    /**
     * ReRequestOutOfBounds
     */
    RE_REQUEST_OUT_OF_BOUNDS((short) 2),

    /**
     * ReRequestInProgress
     */
    RE_REQUEST_IN_PROGRESS((short) 3),

    /**
     * TooFastClient
     */
    TOO_FAST_CLIENT((short) 4),

    /**
     * TooSlowClient
     */
    TOO_SLOW_CLIENT((short) 5),

    /**
     * MissedHeartbeat
     */
    MISSED_HEARTBEAT((short) 6),

    /**
     * InvalidMessage
     */
    INVALID_MESSAGE((short) 7),

    /**
     * TCPFailure
     */
    TCP_FAILURE((short) 8),

    /**
     * InvalidSequenceNumber
     */
    INVALID_SEQUENCE_NUMBER((short) 9),

    /**
     * ServerShutdown
     */
    SERVER_SHUTDOWN((short) 10),

    /**
     * MustChangePassword
     */
    MUST_CHANGE_PASSWORD((short) 11),

    /**
     * NeedRelogin
     */
    NEED_RELOGIN((short) 12);

    private static final TerminationCode[] BY_WIRE = new TerminationCode[256];

    static {
        for (TerminationCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TerminationCode(short wire) {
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
    public static TerminationCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
