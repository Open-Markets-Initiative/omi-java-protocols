package omi.flyweights.cboe.neoequities.gaprequestproxy.pitch.v1_0_14.enums;

/**
 * Accepted or reason for reject. All non-A status codes should be interpreted as a reject.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GapResponseStatus {

    /**
     * Accepted
     */
    ACCEPTED('A'),

    /**
     * Out Of Range Ahead Of Sequence Or Too Far Behind
     */
    OUT_OF_RANGE_AHEAD_OF_SEQUENCE_OR_TOO_FAR_BEHIND('O'),

    /**
     * Daily Gap Request Allocation Exhausted
     */
    DAILY_GAP_REQUEST_ALLOCATION_EXHAUSTED('D'),

    /**
     * Minute Gap Request Allocation Exhausted
     */
    MINUTE_GAP_REQUEST_ALLOCATION_EXHAUSTED('M'),

    /**
     * Second Gap Request Allocation Exhausted
     */
    SECOND_GAP_REQUEST_ALLOCATION_EXHAUSTED('S'),

    /**
     * Count Request Limit For One Gap Request Exceeded
     */
    COUNT_REQUEST_LIMIT_FOR_ONE_GAP_REQUEST_EXCEEDED('C'),

    /**
     * Invalid Unit Specified In Request
     */
    INVALID_UNIT_SPECIFIED_IN_REQUEST('I'),

    /**
     * Unit Is Currently Unavailable
     */
    UNIT_IS_CURRENTLY_UNAVAILABLE('U');

    private static final GapResponseStatus[] BY_WIRE = new GapResponseStatus[256];

    static {
        for (GapResponseStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    GapResponseStatus(char wire) {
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
    public static GapResponseStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
