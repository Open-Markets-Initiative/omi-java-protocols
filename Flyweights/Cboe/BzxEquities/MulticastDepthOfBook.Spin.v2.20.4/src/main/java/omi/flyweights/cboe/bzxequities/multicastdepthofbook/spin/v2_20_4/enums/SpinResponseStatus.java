package omi.flyweights.cboe.bzxequities.multicastdepthofbook.spin.v2_20_4.enums;

/**
 * Accepted or reason for reject
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpinResponseStatus {

    /**
     * Accepted
     */
    ACCEPTED('A'),

    /**
     * Out Of Range Spin No Longer Available
     */
    OUT_OF_RANGE_SPIN_NO_LONGER_AVAILABLE('O'),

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
