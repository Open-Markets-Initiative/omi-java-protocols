package omi.nyse.arcaoptions.binarygateway.pillarstream.v3_28.enums;

import java.util.Optional;

/**
 * Indicates whether the market maker is appointed for the underlying symbol
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AppointmentStatus {

    /**
     * Not appointed for the underlying symbol
     */
    NOT_APPOINTED((short) 0, "Not appointed for the underlying symbol"),

    /**
     * Appointed for the underlying symbol
     */
    APPOINTED((short) 1, "Appointed for the underlying symbol");

    private final short wire;

    private final String description;

    AppointmentStatus(short wire, String description) {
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
    public static Optional<AppointmentStatus> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_APPOINTED);
            case 1 -> Optional.of(APPOINTED);
            default -> Optional.empty();
        };
    }
}
