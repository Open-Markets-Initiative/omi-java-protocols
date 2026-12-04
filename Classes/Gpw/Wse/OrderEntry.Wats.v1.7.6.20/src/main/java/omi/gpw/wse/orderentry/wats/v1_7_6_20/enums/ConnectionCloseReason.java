package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Connection close reason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ConnectionCloseReason {

    /**
     * Invalid message or frame length
     */
    PROTOCOL_ERROR((short) 1, "Invalid message or frame length"),

    /**
     * Message came with an incorrect sequence number
     */
    INVALID_SEQ_NUM((short) 2, "Message came with an incorrect sequence number"),

    /**
     * The session day has come to an end
     */
    END_OF_DAY((short) 3, "The session day has come to an end"),

    /**
     * The synchronization of messages has failed
     */
    SYNC_FAIL((short) 4, "The synchronization of messages has failed"),

    /**
     * The second level of the throttling limit has been exceeded
     */
    ANTI_FLOODING_THRESHOLD_EXCEEDED((short) 5, "The second level of the throttling limit has been exceeded"),

    /**
     * Connection configuration has changed
     */
    CONNECTION_CONFIG_CHANGED((short) 6, "Connection configuration has changed"),

    /**
     * Service closed the connection because of an exchange operation (e.g. supervision operation)
     */
    CLOSE_OPS((short) 7, "Service closed the connection because of an exchange operation (e.g. supervision operation)"),

    /**
     * Service closed the connection because of an internal operation (e.g. grace period end)
     */
    DISCONNECT((short) 8, "Service closed the connection because of an internal operation (e.g. grace period end)");

    private final short wire;

    private final String description;

    ConnectionCloseReason(short wire, String description) {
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
    public static Optional<ConnectionCloseReason> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(PROTOCOL_ERROR);
            case 2 -> Optional.of(INVALID_SEQ_NUM);
            case 3 -> Optional.of(END_OF_DAY);
            case 4 -> Optional.of(SYNC_FAIL);
            case 5 -> Optional.of(ANTI_FLOODING_THRESHOLD_EXCEEDED);
            case 6 -> Optional.of(CONNECTION_CONFIG_CHANGED);
            case 7 -> Optional.of(CLOSE_OPS);
            case 8 -> Optional.of(DISCONNECT);
            default -> Optional.empty();
        };
    }
}
