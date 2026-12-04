package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * SecurityResponseType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityResponseType {

    /**
     * Snapshot
     */
    SNAPSHOT('1', "Snapshot"),

    /**
     * Update
     */
    UPDATE('2', "Update"),

    /**
     * BufferedUpdate
     */
    BUFFERED_UPDATE('3', "BufferedUpdate"),

    /**
     * Rejection
     */
    REJECTION('5', "Rejection"),

    /**
     * SecurityResponseType
     */
    NO_VALUE('0', "SecurityResponseType");

    private final char wire;

    private final String description;

    SecurityResponseType(char wire, String description) {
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
    public static Optional<SecurityResponseType> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(SNAPSHOT);
            case '2' -> Optional.of(UPDATE);
            case '3' -> Optional.of(BUFFERED_UPDATE);
            case '5' -> Optional.of(REJECTION);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
