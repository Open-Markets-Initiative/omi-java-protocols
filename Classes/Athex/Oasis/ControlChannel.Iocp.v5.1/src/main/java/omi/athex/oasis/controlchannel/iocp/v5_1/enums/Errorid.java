package omi.athex.oasis.controlchannel.iocp.v5_1.enums;

import java.util.Optional;

/**
 * The error ID
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Errorid {

    /**
     * The data channel is lost
     */
    DATA_CHANNEL_LOST((short) 1, "The data channel is lost"),

    /**
     * Server has closed the data channel
     */
    SERVER_CLOSED_DATA_CHANNEL((short) 2, "Server has closed the data channel"),

    /**
     * Server logged off the client
     */
    SERVER_LOGGED_OFF_CLIENT((short) 3, "Server logged off the client"),

    /**
     * Retransmission contains no data
     */
    RETRANSMISSION_CONTAINS_NO_DATA((short) 4, "Retransmission contains no data"),

    /**
     * The data channel exists
     */
    DATA_CHANNEL_EXISTS((short) 5, "The data channel exists");

    private final short wire;

    private final String description;

    Errorid(short wire, String description) {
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
    public static Optional<Errorid> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(DATA_CHANNEL_LOST);
            case 2 -> Optional.of(SERVER_CLOSED_DATA_CHANNEL);
            case 3 -> Optional.of(SERVER_LOGGED_OFF_CLIENT);
            case 4 -> Optional.of(RETRANSMISSION_CONTAINS_NO_DATA);
            case 5 -> Optional.of(DATA_CHANNEL_EXISTS);
            default -> Optional.empty();
        };
    }
}
