package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Connection close reason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ConnectionCloseReason {

    /**
     * Invalid message or frame length
     */
    PROTOCOL_ERROR((short) 1),

    /**
     * Message came with an incorrect sequence number
     */
    INVALID_SEQ_NUM((short) 2),

    /**
     * The session day has come to an end
     */
    END_OF_DAY((short) 3),

    /**
     * The synchronization of messages has failed
     */
    SYNC_FAIL((short) 4),

    /**
     * The second level of the throttling limit has been exceeded
     */
    ANTI_FLOODING_THRESHOLD_EXCEEDED((short) 5),

    /**
     * Connection configuration has changed
     */
    CONNECTION_CONFIG_CHANGED((short) 6),

    /**
     * Service closed the connection because of an exchange operation (e.g. supervision operation)
     */
    CLOSE_OPS((short) 7),

    /**
     * Service closed the connection because of an internal operation (e.g. grace period end)
     */
    DISCONNECT((short) 8);

    private static final ConnectionCloseReason[] BY_WIRE = new ConnectionCloseReason[256];

    static {
        for (ConnectionCloseReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ConnectionCloseReason(short wire) {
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
    public static ConnectionCloseReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
