package omi.omi.sbe.example.sbe.v2.enums;

import java.util.Optional;

/**
 * operationalHaltStatus
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OperationalHaltStatus {

    /**
     * OperationalHalt
     */
    OPERATIONAL_HALT('O', "OperationalHalt"),

    /**
     * NotHalted
     */
    NOT_HALTED('N', "NotHalted"),

    /**
     * Not set: no source has given a value.
     */
    UNSET('U', "Not set: no source has given a value.");

    private final char wire;

    private final String description;

    OperationalHaltStatus(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<OperationalHaltStatus> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(OPERATIONAL_HALT);
            case 'N' -> Optional.of(NOT_HALTED);
            case 'U' -> Optional.of(UNSET);
            default -> Optional.empty();
        };
    }
}
