package omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.enums;

import java.util.Optional;

/**
 * Restricted Option value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RestrictedOption {

    /**
     * Sapphire will accept position closing orders only
     */
    ACCEPT_POSITION_CLOSING('Y', "Sapphire will accept position closing orders only"),

    /**
     * Sapphire will accept open and close positions
     */
    ACCEPT_OPEN_AND_CLOSE('N', "Sapphire will accept open and close positions");

    private final char wire;

    private final String description;

    RestrictedOption(char wire, String description) {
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
    public static Optional<RestrictedOption> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(ACCEPT_POSITION_CLOSING);
            case 'N' -> Optional.of(ACCEPT_OPEN_AND_CLOSE);
            default -> Optional.empty();
        };
    }
}
