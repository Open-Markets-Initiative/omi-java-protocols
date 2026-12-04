package omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.enums;

import java.util.Optional;

/**
 * Values: Y = Yes, exceptional market is active. N = No, exceptional market is not active
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExceptionalMarket {

    /**
     * Yes, exceptional market is active
     */
    YES('Y', "Yes, exceptional market is active"),

    /**
     * No, exceptional market is not active
     */
    NO('N', "No, exceptional market is not active");

    private final char wire;

    private final String description;

    ExceptionalMarket(char wire, String description) {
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
    public static Optional<ExceptionalMarket> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(YES);
            case 'N' -> Optional.of(NO);
            default -> Optional.empty();
        };
    }
}
