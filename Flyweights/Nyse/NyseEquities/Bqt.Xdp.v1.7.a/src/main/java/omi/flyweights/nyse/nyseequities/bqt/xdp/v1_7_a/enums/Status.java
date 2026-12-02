package omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.enums;

/**
 * The reason why the request was rejected.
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
    INVALID_SEQUENCE_RANGE('2'),

    /**
     * Rejected due to maximum sequence range (see threshold limits)
     */
    MAXIMUM_SEQUENCE_RANGE('3'),

    /**
     * Rejected due to maximum request in a day
     */
    MAXIMUM_REQUEST_IN_A_DAY('4'),

    /**
     * Rejected due to maximum number of refresh requests in a day
     */
    MAXIMUM_REFRESH_REQUESTS_IN_A_DAY('5'),

    /**
     * Rejected. Request message SeqNum TTL (Time to live) is too old. Use refresh to recover current state if necessary.
     */
    OLD_SEQ_NUM_TTL('6'),

    /**
     * Rejected due to an Invalid Channel ID
     */
    INVALID_CHANNEL_ID('7'),

    /**
     * Rejected due to an Invalid Product ID
     */
    INVALID_PRODUCT_ID('8'),

    /**
     * Rejected due to: 1) Invalid MsgType, or 2) Mismatch between MsgType and MsgSize
     */
    INVALID_MSG_TYPE_OR_MISMATCH_BETWEEN_MSG_TYPE_AND_MSG_SIZE('9');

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
