package omi.cboe.cfefutures.binaryorderentry.boe3.v1_0.enums;

import java.util.Optional;

/**
 * One lockout to reset; codes may be combined, in any order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LockoutReset {

    /**
     * Product-level risk/lockout reset
     */
    PRODUCT_LEVEL('S', "Product-level risk/lockout reset"),

    /**
     * Firm-level lockout reset
     */
    FIRM_LEVEL('F', "Firm-level lockout reset"),

    /**
     * CustomGroupId lockout reset
     */
    CUSTOM_GROUP_ID('C', "CustomGroupId lockout reset");

    private final char wire;

    private final String description;

    LockoutReset(char wire, String description) {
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
    public static Optional<LockoutReset> fromWire(char wire) {
        return switch (wire) {
            case 'S' -> Optional.of(PRODUCT_LEVEL);
            case 'F' -> Optional.of(FIRM_LEVEL);
            case 'C' -> Optional.of(CUSTOM_GROUP_ID);
            default -> Optional.empty();
        };
    }
}
