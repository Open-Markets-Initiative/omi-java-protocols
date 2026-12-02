package omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.enums;

/**
 * Status of the snapshot request.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SnapshotStatus {

    /**
     * Request Accepted
     */
    REQUEST_ACCEPTED('A'),

    /**
     * Out Of Range
     */
    OUT_OF_RANGE('O'),

    /**
     * Snapshot Unavailable
     */
    SNAPSHOT_UNAVAILABLE('U'),

    /**
     * Valid Segment Or Symbol Not Specified
     */
    VALID_SEGMENT_OR_SYMBOL_NOT_SPECIFIED('a'),

    /**
     * Request Limit Reached
     */
    REQUEST_LIMIT_REACHED('b'),

    /**
     * Concurrent Limit Reached
     */
    CONCURRENT_LIMIT_REACHED('c'),

    /**
     * Unsupported Message Type
     */
    UNSUPPORTED_MESSAGE_TYPE('d'),

    /**
     * Failed Other
     */
    FAILED_OTHER('e');

    private static final SnapshotStatus[] BY_WIRE = new SnapshotStatus[256];

    static {
        for (SnapshotStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SnapshotStatus(char wire) {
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
    public static SnapshotStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
