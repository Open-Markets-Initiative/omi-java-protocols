package omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.enums;

import java.util.Optional;

/**
 * Indicates whether the series is standard or another type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SeriesType {

    /**
     * Standard option series
     */
    STANDARD((short) 0, "Standard option series");

    private final short wire;

    private final String description;

    SeriesType(short wire, String description) {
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
    public static Optional<SeriesType> fromWire(short wire) {
        return wire == 0 ? Optional.of(STANDARD) : Optional.empty();
    }
}
