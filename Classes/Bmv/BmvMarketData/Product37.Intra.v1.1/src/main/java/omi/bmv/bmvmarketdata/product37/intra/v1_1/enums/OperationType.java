package omi.bmv.bmvmarketdata.product37.intra.v1_1.enums;

import java.util.Optional;

/**
 * Operation type, see operation type table in page 2
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OperationType {

    /**
     * At Close
     */
    AT_CLOSE('H', "At Close"),

    /**
     * After Close
     */
    AFTER_CLOSE('D', "After Close"),

    /**
     * Average Price
     */
    AVERAGE_PRICE('P', "Average Price"),

    /**
     * Inav At Close
     */
    INAV_AT_CLOSE('(', "Inav At Close"),

    /**
     * Inav After Close
     */
    INAV_AFTER_CLOSE(')', "Inav After Close");

    private final char wire;

    private final String description;

    OperationType(char wire, String description) {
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
    public static Optional<OperationType> fromWire(char wire) {
        return switch (wire) {
            case 'H' -> Optional.of(AT_CLOSE);
            case 'D' -> Optional.of(AFTER_CLOSE);
            case 'P' -> Optional.of(AVERAGE_PRICE);
            case '(' -> Optional.of(INAV_AT_CLOSE);
            case ')' -> Optional.of(INAV_AFTER_CLOSE);
            default -> Optional.empty();
        };
    }
}
