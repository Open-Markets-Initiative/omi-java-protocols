package omi.flyweights.nyse.nyseequities.openbook.ultra.v2_1_k.enums;

/**
 * The reason why the request was rejected.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RejectReason {

    /**
     * Request Accepted
     */
    REQUEST_ACCEPTED('0'),

    /**
     * Rejected Due To Permissions
     */
    REJECTED_DUE_TO_PERMISSIONS('1'),

    /**
     * Invalid Sequence Range Eg Low High
     */
    INVALID_SEQUENCE_RANGE_EG_LOW_HIGH('2'),

    /**
     * Exceeded Max Sequence Range 1000
     */
    EXCEEDED_MAX_SEQUENCE_RANGE_1000('3'),

    /**
     * Exceeded Max Retrans Requests In A Day
     */
    EXCEEDED_MAX_RETRANS_REQUESTS_IN_A_DAY('4'),

    /**
     * Exceeded Max Refresh Requests In A Day
     */
    EXCEEDED_MAX_REFRESH_REQUESTS_IN_A_DAY('5'),

    /**
     * Rejected Requested Seqnum 1000000 Packets In The Past Use Refresh To Recover Current State If Necessary
     */
    REJECTED_REQUESTED_SEQNUM_1000000_PACKETS_IN_THE_PAST_USE_REFRESH_TO_RECOVER_CURRENT_STATE_IF_NECESSARY('6');

    private static final RejectReason[] BY_WIRE = new RejectReason[256];

    static {
        for (RejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RejectReason(char wire) {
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
    public static RejectReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
