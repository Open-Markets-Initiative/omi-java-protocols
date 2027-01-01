package omi.cboe.bxeequities.binaryorderentry.boe.v2_0_57.enums;

import java.util.Optional;

/**
 * 4th character: dark-on-expiry for Periodic Auction Book and Dark Periodic Sweep orders
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DarkOnExpiry {

    /**
     * None (implied if 4th char is not specified)
     */
    NONE('N', "None (implied if 4th char is not specified)"),

    /**
     * Dark-on-Expiry
     */
    DARK_ON_EXPIRY('D', "Dark-on-Expiry");

    private final char wire;

    private final String description;

    DarkOnExpiry(char wire, String description) {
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
    public static Optional<DarkOnExpiry> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(NONE);
            case 'D' -> Optional.of(DARK_ON_EXPIRY);
            default -> Optional.empty();
        };
    }
}
