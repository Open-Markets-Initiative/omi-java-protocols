package omi.jse.itac.marketdata.mitch.v4_07.enums;

import java.util.Optional;

/**
 * Status of the instrument. Contains a space when the instrument is active.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SymbolStatus {

    /**
     * Active
     */
    ACTIVE(' ', "Active"),

    /**
     * Halted
     */
    HALTED('H', "Halted"),

    /**
     * Suspended
     */
    SUSPENDED('S', "Suspended"),

    /**
     * Inactive
     */
    INACTIVE('a', "Inactive");

    private final char wire;

    private final String description;

    SymbolStatus(char wire, String description) {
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
    public static Optional<SymbolStatus> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(ACTIVE);
            case 'H' -> Optional.of(HALTED);
            case 'S' -> Optional.of(SUSPENDED);
            case 'a' -> Optional.of(INACTIVE);
            default -> Optional.empty();
        };
    }
}
