package omi.nyse.arcaequities.arcabook.pillar.v2_2.enums;

import java.util.Optional;

/**
 * Execution Reason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExecutionReasonCode {

    /**
     * Execution Reason
     */
    DEFAULT((short) 0, "Execution Reason"),

    /**
     * Execution Reason
     */
    FILLED((short) 3, "Execution Reason"),

    /**
     * Execution Reason
     */
    PARTIAL_FILL_DID_NOT_LOSE_POSITION((short) 7, "Execution Reason");

    private final short wire;

    private final String description;

    ExecutionReasonCode(short wire, String description) {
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
    public static Optional<ExecutionReasonCode> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(DEFAULT);
            case 3 -> Optional.of(FILLED);
            case 7 -> Optional.of(PARTIAL_FILL_DID_NOT_LOSE_POSITION);
            default -> Optional.empty();
        };
    }
}
