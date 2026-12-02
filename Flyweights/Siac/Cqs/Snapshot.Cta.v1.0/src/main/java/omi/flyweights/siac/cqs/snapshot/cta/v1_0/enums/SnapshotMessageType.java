package omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums;

/**
 * Snapshot message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SnapshotMessageType {

    /**
     * Line Integrity Message
     */
    LINE_INTEGRITY_MESSAGE('T'),

    /**
     * Market Wide Circuit Breaker Decline Level Status Snapshot Message
     */
    MARKET_WIDE_CIRCUIT_BREAKER_DECLINE_LEVEL_STATUS_SNAPSHOT_MESSAGE('K'),

    /**
     * Consolidated Snapshot Message
     */
    CONSOLIDATED_SNAPSHOT_MESSAGE('C'),

    /**
     * Participant Snapshot Message
     */
    PARTICIPANT_SNAPSHOT_MESSAGE('P'),

    /**
     * Finra Snapshot Message
     */
    FINRA_SNAPSHOT_MESSAGE('F');

    private static final SnapshotMessageType[] BY_WIRE = new SnapshotMessageType[256];

    static {
        for (SnapshotMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SnapshotMessageType(char wire) {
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
    public static SnapshotMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
