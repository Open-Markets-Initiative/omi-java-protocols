package omi.iex.iexoptions.marketdata.sbe.v1_04.enums;

import java.util.Optional;

/**
 * status
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StatusRetransmissionStatusType {

    /**
     * Success
     */
    SUCCESS((short) 0, "Success"),

    /**
     * InvalidChannelId
     */
    INVALID_CHANNEL_ID((short) 1, "InvalidChannelId"),

    /**
     * InvalidFeed
     */
    INVALID_FEED((short) 2, "InvalidFeed"),

    /**
     * InvalidLogonId
     */
    INVALID_LOGON_ID((short) 3, "InvalidLogonId"),

    /**
     * InvalidRequestId
     */
    INVALID_REQUEST_ID((short) 4, "InvalidRequestId"),

    /**
     * InvalidPacketLength
     */
    INVALID_PACKET_LENGTH((short) 5, "InvalidPacketLength"),

    /**
     * InvalidMessage
     */
    INVALID_MESSAGE((short) 6, "InvalidMessage"),

    /**
     * InvalidSeqNumRange
     */
    INVALID_SEQ_NUM_RANGE((short) 7, "InvalidSeqNumRange"),

    /**
     * DenialOfService
     */
    DENIAL_OF_SERVICE((short) 8, "DenialOfService"),

    /**
     * MaxDailyRequestsExceeded
     */
    MAX_DAILY_REQUESTS_EXCEEDED((short) 9, "MaxDailyRequestsExceeded"),

    /**
     * MaxSeqNumRangeExceeded
     */
    MAX_SEQ_NUM_RANGE_EXCEEDED((short) 10, "MaxSeqNumRangeExceeded"),

    /**
     * SeqNumTTLExpired
     */
    SEQ_NUM_TTL_EXPIRED((short) 11, "SeqNumTTLExpired"),

    /**
     * InternalError
     */
    INTERNAL_ERROR((short) 12, "InternalError");

    private final short wire;

    private final String description;

    StatusRetransmissionStatusType(short wire, String description) {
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
    public static Optional<StatusRetransmissionStatusType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(SUCCESS);
            case 1 -> Optional.of(INVALID_CHANNEL_ID);
            case 2 -> Optional.of(INVALID_FEED);
            case 3 -> Optional.of(INVALID_LOGON_ID);
            case 4 -> Optional.of(INVALID_REQUEST_ID);
            case 5 -> Optional.of(INVALID_PACKET_LENGTH);
            case 6 -> Optional.of(INVALID_MESSAGE);
            case 7 -> Optional.of(INVALID_SEQ_NUM_RANGE);
            case 8 -> Optional.of(DENIAL_OF_SERVICE);
            case 9 -> Optional.of(MAX_DAILY_REQUESTS_EXCEEDED);
            case 10 -> Optional.of(MAX_SEQ_NUM_RANGE_EXCEEDED);
            case 11 -> Optional.of(SEQ_NUM_TTL_EXPIRED);
            case 12 -> Optional.of(INTERNAL_ERROR);
            default -> Optional.empty();
        };
    }
}
