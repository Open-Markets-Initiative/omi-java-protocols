package omi.box.boxoptions.solaorderentry.sail.v2_25.enums;

import java.util.Optional;

/**
 * Type of protection requested by the Market Maker A: Advanced Protection C: Functionally equivalent to N N: Standard Protection Note: If no Market Maker Protection Subscription message is sent, BOX will assume the Participant requested standard protection (N). BOX will reset the selected protection to standard every morning before the pre-opening phase. A new Market Maker Protection Subscription message will be required to activate advanced protection.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ProtectionTypeAdvancedNormal {

    /**
     * Advanced Protection
     */
    ADVANCED_PROTECTION('A', "Advanced Protection"),

    /**
     * Functionally Equivalent To N
     */
    FUNCTIONALLY_EQUIVALENT_TO_N('C', "Functionally Equivalent To N"),

    /**
     * Standard Protection
     */
    STANDARD_PROTECTION('N', "Standard Protection");

    private final char wire;

    private final String description;

    ProtectionTypeAdvancedNormal(char wire, String description) {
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
    public static Optional<ProtectionTypeAdvancedNormal> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ADVANCED_PROTECTION);
            case 'C' -> Optional.of(FUNCTIONALLY_EQUIVALENT_TO_N);
            case 'N' -> Optional.of(STANDARD_PROTECTION);
            default -> Optional.empty();
        };
    }
}
