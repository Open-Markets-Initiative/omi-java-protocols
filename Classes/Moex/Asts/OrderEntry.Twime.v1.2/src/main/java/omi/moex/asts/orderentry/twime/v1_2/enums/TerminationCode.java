package omi.moex.asts.orderentry.twime.v1_2.enums;

import java.util.Optional;

/**
 * TerminationCode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TerminationCode {

    /**
     * Finished
     */
    FINISHED((short) 0, "Finished"),

    /**
     * UnspecifiedError
     */
    UNSPECIFIED_ERROR((short) 1, "UnspecifiedError"),

    /**
     * ReRequestOutOfBounds
     */
    RE_REQUEST_OUT_OF_BOUNDS((short) 2, "ReRequestOutOfBounds"),

    /**
     * ReRequestInProgress
     */
    RE_REQUEST_IN_PROGRESS((short) 3, "ReRequestInProgress"),

    /**
     * TooFastClient
     */
    TOO_FAST_CLIENT((short) 4, "TooFastClient"),

    /**
     * TooSlowClient
     */
    TOO_SLOW_CLIENT((short) 5, "TooSlowClient"),

    /**
     * MissedHeartbeat
     */
    MISSED_HEARTBEAT((short) 6, "MissedHeartbeat"),

    /**
     * InvalidMessage
     */
    INVALID_MESSAGE((short) 7, "InvalidMessage"),

    /**
     * TCPFailure
     */
    TCP_FAILURE((short) 8, "TCPFailure"),

    /**
     * InvalidSequenceNumber
     */
    INVALID_SEQUENCE_NUMBER((short) 9, "InvalidSequenceNumber"),

    /**
     * ServerShutdown
     */
    SERVER_SHUTDOWN((short) 10, "ServerShutdown"),

    /**
     * MustChangePassword
     */
    MUST_CHANGE_PASSWORD((short) 11, "MustChangePassword"),

    /**
     * NeedRelogin
     */
    NEED_RELOGIN((short) 12, "NeedRelogin");

    private final short wire;

    private final String description;

    TerminationCode(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<TerminationCode> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(FINISHED);
            case 1 -> Optional.of(UNSPECIFIED_ERROR);
            case 2 -> Optional.of(RE_REQUEST_OUT_OF_BOUNDS);
            case 3 -> Optional.of(RE_REQUEST_IN_PROGRESS);
            case 4 -> Optional.of(TOO_FAST_CLIENT);
            case 5 -> Optional.of(TOO_SLOW_CLIENT);
            case 6 -> Optional.of(MISSED_HEARTBEAT);
            case 7 -> Optional.of(INVALID_MESSAGE);
            case 8 -> Optional.of(TCP_FAILURE);
            case 9 -> Optional.of(INVALID_SEQUENCE_NUMBER);
            case 10 -> Optional.of(SERVER_SHUTDOWN);
            case 11 -> Optional.of(MUST_CHANGE_PASSWORD);
            case 12 -> Optional.of(NEED_RELOGIN);
            default -> Optional.empty();
        };
    }
}
