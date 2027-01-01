package omi.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums;

import java.util.Optional;

/**
 * Fixed or floating legs of the underlying asset
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnderlyingAssetType {

    /**
     * Fixed Float
     */
    FIXED_FLOAT('F', "Fixed Float"),

    /**
     * Fixed Fixed
     */
    FIXED_FIXED('X', "Fixed Fixed"),

    /**
     * Float Float
     */
    FLOAT_FLOAT('B', "Float Float");

    private final char wire;

    private final String description;

    UnderlyingAssetType(char wire, String description) {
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
    public static Optional<UnderlyingAssetType> fromWire(char wire) {
        return switch (wire) {
            case 'F' -> Optional.of(FIXED_FLOAT);
            case 'X' -> Optional.of(FIXED_FIXED);
            case 'B' -> Optional.of(FLOAT_FLOAT);
            default -> Optional.empty();
        };
    }
}
