package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums;

/**
 * Snapshot status (Document label: Status)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SnapshotResponseStatus {

    /**
     * Accepted Request
     */
    ACCEPTED_REQUEST('A'),

    /**
     * Invalid Market Data Group
     */
    INVALID_MARKET_DATA_GROUP('B'),

    /**
     * Unavailable Service
     */
    UNAVAILABLE_SERVICE('D'),

    /**
     * Not Logged In
     */
    NOT_LOGGED_IN('E'),

    /**
     * Surpass Requests Limit
     */
    SURPASS_REQUESTS_LIMIT('F'),

    /**
     * Invalid Snapshot Type
     */
    INVALID_SNAPSHOT_TYPE('H'),

    /**
     * Invalid Identifier Instrument
     */
    INVALID_IDENTIFIER_INSTRUMENT('I'),

    /**
     * Market Data Combination Unavailable Snapshot Type
     */
    MARKET_DATA_COMBINATION_UNAVAILABLE_SNAPSHOT_TYPE('L'),

    /**
     * Empty Information From Requested Instrument
     */
    EMPTY_INFORMATION_FROM_REQUESTED_INSTRUMENT('M'),

    /**
     * Invalid Sample
     */
    INVALID_SAMPLE('S');

    private static final SnapshotResponseStatus[] BY_WIRE = new SnapshotResponseStatus[256];

    static {
        for (SnapshotResponseStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SnapshotResponseStatus(char wire) {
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
    public static SnapshotResponseStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
