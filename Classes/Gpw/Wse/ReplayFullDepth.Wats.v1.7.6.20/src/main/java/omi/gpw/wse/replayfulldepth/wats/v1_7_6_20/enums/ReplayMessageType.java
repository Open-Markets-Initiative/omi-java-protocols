package omi.gpw.wse.replayfulldepth.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Type of the replay request message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum ReplayMessageType {

    /**
     * Message replay request
     */
    REPLAY_REQUEST(1, "Message replay request");

    private final int wire;

    private final String description;

    ReplayMessageType(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<ReplayMessageType> fromWire(int wire) {
        return wire == 1 ? Optional.of(REPLAY_REQUEST) : Optional.empty();
    }
}
