package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums;

/**
 * Code identifying the message
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ClientMessageType {

    /**
     * Logs the consumer in to the replay or snapshot channel.
     */
    LOGIN_MESSAGE((short) 33),

    /**
     * Requests the replay of messages already published on a multicast group.
     */
    REPLAY_REQUEST_MESSAGE((short) 35),

    /**
     * Requests a snapshot of a multicast group.
     */
    SNAPSHOT_REQUEST_MESSAGE((short) 36),

    /**
     * Requests a snapshot of an index.
     */
    SNAPSHOT_INDICES_REQUEST_MESSAGE((short) 45),

    /**
     * Requests a snapshot of a Consolidated Feed group.
     */
    SNAPSHOT_CONSOLIDATED_FEED_REQUEST_MESSAGE((short) 95);

    private static final ClientMessageType[] BY_WIRE = new ClientMessageType[256];

    static {
        for (ClientMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ClientMessageType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ClientMessageType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
