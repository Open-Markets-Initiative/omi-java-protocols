package omi.bmv.bmvmarketdata.snapshot.intra.v1_1.enums;

import java.util.Optional;

/**
 * Code identifying the message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ClientMessageType {

    /**
     * Logs the consumer in to the replay or snapshot channel.
     */
    LOGIN_MESSAGE((short) 33, "Logs the consumer in to the replay or snapshot channel."),

    /**
     * Requests the replay of messages already published on a multicast group.
     */
    REPLAY_REQUEST_MESSAGE((short) 35, "Requests the replay of messages already published on a multicast group."),

    /**
     * Requests a snapshot of a multicast group.
     */
    SNAPSHOT_REQUEST_MESSAGE((short) 36, "Requests a snapshot of a multicast group."),

    /**
     * Requests a snapshot of an index.
     */
    SNAPSHOT_INDICES_REQUEST_MESSAGE((short) 45, "Requests a snapshot of an index."),

    /**
     * Requests a snapshot of a Consolidated Feed group.
     */
    SNAPSHOT_CONSOLIDATED_FEED_REQUEST_MESSAGE((short) 95, "Requests a snapshot of a Consolidated Feed group.");

    private final short wire;

    private final String description;

    ClientMessageType(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<ClientMessageType> fromWire(short wire) {
        return switch (wire) {
            case 33 -> Optional.of(LOGIN_MESSAGE);
            case 35 -> Optional.of(REPLAY_REQUEST_MESSAGE);
            case 36 -> Optional.of(SNAPSHOT_REQUEST_MESSAGE);
            case 45 -> Optional.of(SNAPSHOT_INDICES_REQUEST_MESSAGE);
            case 95 -> Optional.of(SNAPSHOT_CONSOLIDATED_FEED_REQUEST_MESSAGE);
            default -> Optional.empty();
        };
    }
}
