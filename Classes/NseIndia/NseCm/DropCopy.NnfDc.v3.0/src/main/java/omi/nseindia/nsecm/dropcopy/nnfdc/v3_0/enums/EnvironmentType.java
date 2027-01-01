package omi.nseindia.nsecm.dropcopy.nnfdc.v3_0.enums;

import java.util.Optional;

/**
 * Which environment the host is, as a digit
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EnvironmentType {

    /**
     * Production Environment
     */
    PRODUCTION_ENVIRONMENT('1', "Production Environment"),

    /**
     * Prod Parallel (Mock) Environment
     */
    PROD_PARALLEL_MOCK_ENVIRONMENT('2', "Prod Parallel (Mock) Environment"),

    /**
     * Testing Environment
     */
    TESTING_ENVIRONMENT('3', "Testing Environment");

    private final char wire;

    private final String description;

    EnvironmentType(char wire, String description) {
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
    public static Optional<EnvironmentType> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(PRODUCTION_ENVIRONMENT);
            case '2' -> Optional.of(PROD_PARALLEL_MOCK_ENVIRONMENT);
            case '3' -> Optional.of(TESTING_ENVIRONMENT);
            default -> Optional.empty();
        };
    }
}
