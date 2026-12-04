package omi.finra.finraotc.bbds.dfi.v2018_1a.enums;

import java.util.Optional;

/**
 * This Function field denotes if the original trade report is being cancelled or was reported in error
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InsideQuoteCondition {

    /**
     * Open
     */
    OPEN('O', "Open"),

    /**
     * Closed
     */
    CLOSED('C', "Closed");

    private final char wire;

    private final String description;

    InsideQuoteCondition(char wire, String description) {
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
    public static Optional<InsideQuoteCondition> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(OPEN);
            case 'C' -> Optional.of(CLOSED);
            default -> Optional.empty();
        };
    }
}
