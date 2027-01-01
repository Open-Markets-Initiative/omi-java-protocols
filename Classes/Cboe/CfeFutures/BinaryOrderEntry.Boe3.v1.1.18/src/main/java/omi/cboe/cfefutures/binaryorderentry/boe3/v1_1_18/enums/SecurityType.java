package omi.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.enums;

import java.util.Optional;

/**
 * 6th character: Security Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityType {

    /**
     * Cancel orders (Futures only)
     */
    FUTURES_ONLY('F', "Cancel orders (Futures only)"),

    /**
     * Cancel orders (Options only)
     */
    OPTIONS_ONLY('O', "Cancel orders (Options only)"),

    /**
     * Cancel All Futures and Options orders (default)
     */
    ALL_FUTURES_AND_OPTIONS('A', "Cancel All Futures and Options orders (default)");

    private final char wire;

    private final String description;

    SecurityType(char wire, String description) {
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
    public static Optional<SecurityType> fromWire(char wire) {
        return switch (wire) {
            case 'F' -> Optional.of(FUTURES_ONLY);
            case 'O' -> Optional.of(OPTIONS_ONLY);
            case 'A' -> Optional.of(ALL_FUTURES_AND_OPTIONS);
            default -> Optional.empty();
        };
    }
}
