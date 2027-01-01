package omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.enums;

import java.util.Optional;

/**
 * See Disconnect Reason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DisconnectReason {

    /**
     * Sequence ID fault
     */
    SEQUENCE_ID_FAULT((short) 1, "Sequence ID fault"),

    /**
     * Heartbeat fault
     */
    HEARTBEAT_FAULT((short) 2, "Heartbeat fault"),

    /**
     * Unused (reserved)
     */
    UNUSED_RESERVED((short) 3, "Unused (reserved)"),

    /**
     * Messaging rate exceeded (reserved)
     */
    MESSAGING_RATE_EXCEEDED_RESERVED((short) 4, "Messaging rate exceeded (reserved)"),

    /**
     * Failed to parse message
     */
    FAILED_TO_PARSE_MESSAGE((short) 5, "Failed to parse message");

    private final short wire;

    private final String description;

    DisconnectReason(short wire, String description) {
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
    public static Optional<DisconnectReason> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(SEQUENCE_ID_FAULT);
            case 2 -> Optional.of(HEARTBEAT_FAULT);
            case 3 -> Optional.of(UNUSED_RESERVED);
            case 4 -> Optional.of(MESSAGING_RATE_EXCEEDED_RESERVED);
            case 5 -> Optional.of(FAILED_TO_PARSE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
