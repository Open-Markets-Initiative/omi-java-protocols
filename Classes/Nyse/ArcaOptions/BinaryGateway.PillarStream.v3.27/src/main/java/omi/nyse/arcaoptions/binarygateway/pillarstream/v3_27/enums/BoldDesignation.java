package omi.nyse.arcaoptions.binarygateway.pillarstream.v3_27.enums;

import java.util.Optional;

/**
 * Session-level default BOLD designation
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BoldDesignation {

    /**
     * Not applicable or do not change default
     */
    NOT_APPLICABLE((short) 0, "Not applicable or do not change default");

    private final short wire;

    private final String description;

    BoldDesignation(short wire, String description) {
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
    public static Optional<BoldDesignation> fromWire(short wire) {
        return wire == 0 ? Optional.of(NOT_APPLICABLE) : Optional.empty();
    }
}
