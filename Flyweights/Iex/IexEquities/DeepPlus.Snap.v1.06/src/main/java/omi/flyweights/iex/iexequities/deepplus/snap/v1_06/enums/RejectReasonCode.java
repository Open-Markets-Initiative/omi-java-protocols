package omi.flyweights.iex.iexequities.deepplus.snap.v1_06.enums;

/**
 * Reason the Snapshot Request was rejected
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RejectReasonCode {

    /**
     * The Authentication Token was not valid
     */
    AUTHENTICATION_FAILURE('A'),

    /**
     * Incorrect Channel Id in the Snapshot Request
     */
    INCORRECT_CHANNEL_ID('C'),

    /**
     * A Snapshot Request is already active on this connection
     */
    SNAPSHOT_REQUEST_ALREADY_ACTIVE('E'),

    /**
     * The per channel daily Snapshot Request quota has been exceeded
     */
    QUOTA_EXCEEDED('Q'),

    /**
     * No snapshot at or above the requested Minimum Sequence Number is available
     */
    SNAPSHOT_NOT_YET_AVAILABLE('R'),

    /**
     * Incorrect Session Id in the Snapshot Request
     */
    INCORRECT_SESSION_ID('S'),

    /**
     * The message was not recognized by the server
     */
    UNKNOWN_MESSAGE('U');

    private static final RejectReasonCode[] BY_WIRE = new RejectReasonCode[256];

    static {
        for (RejectReasonCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RejectReasonCode(char wire) {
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
    public static RejectReasonCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
