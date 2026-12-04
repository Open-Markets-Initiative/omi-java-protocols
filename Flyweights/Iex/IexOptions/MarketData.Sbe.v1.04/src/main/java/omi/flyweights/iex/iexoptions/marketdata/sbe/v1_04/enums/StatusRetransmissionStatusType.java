package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.enums;

/**
 * status
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StatusRetransmissionStatusType {

    /**
     * Success
     */
    SUCCESS((short) 0),

    /**
     * InvalidChannelId
     */
    INVALID_CHANNEL_ID((short) 1),

    /**
     * InvalidFeed
     */
    INVALID_FEED((short) 2),

    /**
     * InvalidLogonId
     */
    INVALID_LOGON_ID((short) 3),

    /**
     * InvalidRequestId
     */
    INVALID_REQUEST_ID((short) 4),

    /**
     * InvalidPacketLength
     */
    INVALID_PACKET_LENGTH((short) 5),

    /**
     * InvalidMessage
     */
    INVALID_MESSAGE((short) 6),

    /**
     * InvalidSeqNumRange
     */
    INVALID_SEQ_NUM_RANGE((short) 7),

    /**
     * DenialOfService
     */
    DENIAL_OF_SERVICE((short) 8),

    /**
     * MaxDailyRequestsExceeded
     */
    MAX_DAILY_REQUESTS_EXCEEDED((short) 9),

    /**
     * MaxSeqNumRangeExceeded
     */
    MAX_SEQ_NUM_RANGE_EXCEEDED((short) 10),

    /**
     * SeqNumTTLExpired
     */
    SEQ_NUM_TTL_EXPIRED((short) 11),

    /**
     * InternalError
     */
    INTERNAL_ERROR((short) 12);

    private static final StatusRetransmissionStatusType[] BY_WIRE = new StatusRetransmissionStatusType[256];

    static {
        for (StatusRetransmissionStatusType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    StatusRetransmissionStatusType(short wire) {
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
    public static StatusRetransmissionStatusType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
