package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * SecurityStatus
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityStatus {

    /**
     * Active
     */
    ACTIVE('1', "Active"),

    /**
     * Inactive
     */
    INACTIVE('2', "Inactive"),

    /**
     * Halted
     */
    HALTED('8', "Halted"),

    /**
     * Suspended
     */
    SUSPENDED('9', "Suspended"),

    /**
     * SecurityStatus
     */
    NO_VALUE('0', "SecurityStatus");

    private final char wire;

    private final String description;

    SecurityStatus(char wire, String description) {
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
    public static Optional<SecurityStatus> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(ACTIVE);
            case '2' -> Optional.of(INACTIVE);
            case '8' -> Optional.of(HALTED);
            case '9' -> Optional.of(SUSPENDED);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
