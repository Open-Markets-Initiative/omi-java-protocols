package omi.flyweights.cboe.edgaequities.multicastdepthofbook.spin.v2_41_87.enums;

/**
 * Accepted or reason for reject. All non-A status codes should be interpreted as a reject. A = Accepted, O = Out of range, S = Spin already in process.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpinResponseStatus {

    /**
     * Accepted
     */
    ACCEPTED('A'),

    /**
     * Out Of Range Sequence Requested Is Greater Than Sequence Available By The Next Spin
     */
    OUT_OF_RANGE_SEQUENCE_REQUESTED_IS_GREATER_THAN_SEQUENCE_AVAILABLE_BY_THE_NEXT_SPIN('O'),

    /**
     * Spin Already In Progress Only One Spin Can Be Running At A Time
     */
    SPIN_ALREADY_IN_PROGRESS_ONLY_ONE_SPIN_CAN_BE_RUNNING_AT_A_TIME('S');

    private static final SpinResponseStatus[] BY_WIRE = new SpinResponseStatus[256];

    static {
        for (SpinResponseStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SpinResponseStatus(char wire) {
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
    public static SpinResponseStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
