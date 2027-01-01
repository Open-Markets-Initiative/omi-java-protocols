package omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.enums;

/**
 * This is a flag that indicates the reason why the request was rejected. Valid values:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Status {

    /**
     * Message was accepted
     */
    MESSAGE_WAS_ACCEPTED('0'),

    /**
     * Rejected due to an Invalid Source ID
     */
    REJECTED_DUE_TO_AN_INVALID_SOURCE_ID('1'),

    /**
     * Rejected due to invalid sequence range
     */
    REJECTED_DUE_TO_INVALID_SEQUENCE_RANGE('2'),

    /**
     * Rejected due to maximum sequence range (see threshold limits)
     */
    REJECTED_DUE_TO_MAXIMUM_SEQUENCE_RANGE_SEE_THRESHOLD_LIMITS('3'),

    /**
     * Rejected due to maximum request in a day
     */
    REJECTED_DUE_TO_MAXIMUM_REQUEST_IN_A_DAY('4'),

    /**
     * Rejected due to maximum number of refresh requests in a day
     */
    REJECTED_DUE_TO_MAXIMUM_NUMBER_OF_REFRESH_REQUESTS_IN_A_DAY('5'),

    /**
     * Rejected. Request message SeqNum TTL (Time to live) is too old. Use refresh to recover current state if necessary.
     */
    REJECTED_REQUEST_MESSAGE_SEQ_NUM_TTL_TIME_TO_LIVE_IS_TOO_OLD_USE_REFRESH_TO_RECOVER_CURRENT_STATE_IF_NECESSARY('6'),

    /**
     * Rejected due to an Invalid Channel ID
     */
    REJECTED_DUE_TO_AN_INVALID_CHANNEL_ID('7'),

    /**
     * Rejected due to an Invalid Product ID
     */
    REJECTED_DUE_TO_AN_INVALID_PRODUCT_ID('8'),

    /**
     * Rejected due to: 1) Invalid MsgType, or 2) Mismatch between MsgType and MsgSize
     */
    REJECTED_DUE_TO_1_INVALID_MSG_TYPE_OR_2_MISMATCH_BETWEEN_MSG_TYPE_AND_MSG_SIZE('9');

    private static final Status[] BY_WIRE = new Status[256];

    static {
        for (Status value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Status(char wire) {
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
    public static Status get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
