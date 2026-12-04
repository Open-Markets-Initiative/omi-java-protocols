package omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.enums;

import java.util.Optional;

/**
 * Values: Y = Yes, stressed market is active. N = No, stressed market is not active
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StressedMarket {

    /**
     * Yes, stressed market is active
     */
    YES('Y', "Yes, stressed market is active"),

    /**
     * No, stressed market is not active
     */
    NO('N', "No, stressed market is not active");

    private final char wire;

    private final String description;

    StressedMarket(char wire, String description) {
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
    public static Optional<StressedMarket> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(YES);
            case 'N' -> Optional.of(NO);
            default -> Optional.empty();
        };
    }
}
