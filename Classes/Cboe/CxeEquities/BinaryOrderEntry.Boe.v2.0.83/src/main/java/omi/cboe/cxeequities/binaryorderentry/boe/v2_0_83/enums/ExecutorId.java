package omi.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums;

import java.util.Optional;

/**
 * Defines the ExecutorId values.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum ExecutorId {

    /**
     * NORE (Timing and location of the execution determined by the client of the Participant)
     */
    NORE(0x3L, "NORE (Timing and location of the execution determined by the client of the Participant)");

    private final long wire;

    private final String description;

    ExecutorId(long wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public long wire() {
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
    public static Optional<ExecutorId> fromWire(long wire) {
        if (wire == 3L) {
            return Optional.of(NORE);
        }
        return Optional.empty();
    }
}
