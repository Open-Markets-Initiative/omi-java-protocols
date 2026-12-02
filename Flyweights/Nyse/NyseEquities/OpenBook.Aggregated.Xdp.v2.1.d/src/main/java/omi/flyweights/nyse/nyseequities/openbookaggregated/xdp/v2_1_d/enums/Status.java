package omi.flyweights.nyse.nyseequities.openbookaggregated.xdp.v2_1_d.enums;

/**
 * The reason why the request was rejected.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Status {

    /**
     * Message Was Accepted
     */
    MESSAGE_WAS_ACCEPTED('0'),

    /**
     * Rejected Due To An Invalid Source Id
     */
    REJECTED_DUE_TO_AN_INVALID_SOURCE_ID('1'),

    /**
     * Rejected Due To Maximum Sequence Range See Threshold Limits
     */
    REJECTED_DUE_TO_MAXIMUM_SEQUENCE_RANGE_SEE_THRESHOLD_LIMITS('3'),

    /**
     * Rejected Due To Maximum Request In A Day
     */
    REJECTED_DUE_TO_MAXIMUM_REQUEST_IN_A_DAY('4'),

    /**
     * Rejected Due To Maximum Number Of Refresh Requests In A Day
     */
    REJECTED_DUE_TO_MAXIMUM_NUMBER_OF_REFRESH_REQUESTS_IN_A_DAY('5'),

    /**
     * Rejected Request Message Seq Num Ttl Time To Live Is Too Old Use Refresh To Recover Current State If Necessary
     */
    REJECTED_REQUEST_MESSAGE_SEQ_NUM_TTL_TIME_TO_LIVE_IS_TOO_OLD_USE_REFRESH_TO_RECOVER_CURRENT_STATE_IF_NECESSARY('6'),

    /**
     * Rejected Due To An Invalid Channel Id
     */
    REJECTED_DUE_TO_AN_INVALID_CHANNEL_ID('7'),

    /**
     * Rejected Due To An Invalid Product Id
     */
    REJECTED_DUE_TO_AN_INVALID_PRODUCT_ID('8'),

    /**
     * Rejected Due To 1 Invalid Msg Type Or 2 Mismatch Between Msg Type And Msg Size
     */
    REJECTED_DUE_TO_1_INVALID_MSG_TYPE_OR_2_MISMATCH_BETWEEN_MSG_TYPE_AND_MSG_SIZE('9'),

    /**
     * Rejected Due To Invalid Sequence Range
     */
    REJECTED_DUE_TO_INVALID_SEQUENCE_RANGE('2');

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
