package omi.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums;

import java.util.Optional;

/**
 * Type of derivative instrument
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentType {

    /**
     * Swap
     */
    SWAP('S', "Swap"),

    /**
     * Forward
     */
    FORWARD('F', "Forward"),

    /**
     * Option
     */
    OPTION('O', "Option");

    private final char wire;

    private final String description;

    InstrumentType(char wire, String description) {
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
    public static Optional<InstrumentType> fromWire(char wire) {
        return switch (wire) {
            case 'S' -> Optional.of(SWAP);
            case 'F' -> Optional.of(FORWARD);
            case 'O' -> Optional.of(OPTION);
            default -> Optional.empty();
        };
    }
}
