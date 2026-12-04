package omi.bmv.bmvmarketdata.product21.intra.v1_1.enums;

import java.util.Optional;

/**
 * "E"=Multiple of market by transmitter, "S"=Multiple of market by sector
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MultipleType {

    /**
     * Multiple Of Market By Transmitter
     */
    MULTIPLE_OF_MARKET_BY_TRANSMITTER('E', "Multiple Of Market By Transmitter"),

    /**
     * Multiple Of Market By Sector
     */
    MULTIPLE_OF_MARKET_BY_SECTOR('S', "Multiple Of Market By Sector");

    private final char wire;

    private final String description;

    MultipleType(char wire, String description) {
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
    public static Optional<MultipleType> fromWire(char wire) {
        return switch (wire) {
            case 'E' -> Optional.of(MULTIPLE_OF_MARKET_BY_TRANSMITTER);
            case 'S' -> Optional.of(MULTIPLE_OF_MARKET_BY_SECTOR);
            default -> Optional.empty();
        };
    }
}
