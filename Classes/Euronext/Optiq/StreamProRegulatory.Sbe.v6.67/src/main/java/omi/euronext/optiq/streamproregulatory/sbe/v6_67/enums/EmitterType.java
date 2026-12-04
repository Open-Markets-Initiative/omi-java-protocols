package omi.euronext.optiq.streamproregulatory.sbe.v6_67.enums;

import java.util.Optional;

/**
 * emitterType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EmitterType {

    /**
     * Real_Time
     */
    REAL_TIME((short) 1, "Real_Time"),

    /**
     * Snapshot
     */
    SNAPSHOT((short) 2, "Snapshot"),

    /**
     * emitterType
     */
    NO_VALUE((short) 255, "emitterType");

    private final short wire;

    private final String description;

    EmitterType(short wire, String description) {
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
    public static Optional<EmitterType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(REAL_TIME);
            case 2 -> Optional.of(SNAPSHOT);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
