package omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v26_1_2.enums;

/**
 * Status of the replay request.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReplayStatus {

    /**
     * Request Accepted
     */
    REQUEST_ACCEPTED('A'),

    /**
     * Request Limit Reached
     */
    REQUEST_LIMIT_REACHED('D'),

    /**
     * Out Of Range
     */
    OUT_OF_RANGE('O'),

    /**
     * Replay Unavailable
     */
    REPLAY_UNAVAILABLE('U'),

    /**
     * Concurrent Limit Reached
     */
    CONCURRENT_LIMIT_REACHED('c'),

    /**
     * Failed Other
     */
    FAILED_OTHER('e');

    private static final ReplayStatus[] BY_WIRE = new ReplayStatus[256];

    static {
        for (ReplayStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReplayStatus(char wire) {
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
    public static ReplayStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
