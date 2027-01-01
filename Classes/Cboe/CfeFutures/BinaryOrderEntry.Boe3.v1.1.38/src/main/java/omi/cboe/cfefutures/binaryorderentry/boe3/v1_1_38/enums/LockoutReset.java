package omi.cboe.cfefutures.binaryorderentry.boe3.v1_1_38.enums;

import java.util.Optional;

/**
 * One lockout to reset; codes may be combined, in any order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LockoutReset {

    /**
     * Product-level risk/lockout reset (Futures only)
     */
    PRODUCT_LEVEL('S', "Product-level risk/lockout reset (Futures only)"),

    /**
     * Firm-level risk/lockout reset (Futures only)
     */
    FIRM_LEVEL('F', "Firm-level risk/lockout reset (Futures only)"),

    /**
     * CustomGroupId lockout reset (Futures only)
     */
    CUSTOM_GROUP_ID('C', "CustomGroupId lockout reset (Futures only)"),

    /**
     * Product-level risk/lockout reset (Options only)
     */
    PRODUCT_LEVEL_OPTIONS('R', "Product-level risk/lockout reset (Options only)"),

    /**
     * Firm-level risk/lockout reset (Options only)
     */
    FIRM_LEVEL_OPTIONS('I', "Firm-level risk/lockout reset (Options only)"),

    /**
     * CustomGroupId lockout reset (Options only)
     */
    CUSTOM_GROUP_ID_OPTIONS('D', "CustomGroupId lockout reset (Options only)");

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
            case 'R' -> Optional.of(PRODUCT_LEVEL_OPTIONS);
            case 'I' -> Optional.of(FIRM_LEVEL_OPTIONS);
            case 'D' -> Optional.of(CUSTOM_GROUP_ID_OPTIONS);
            default -> Optional.empty();
        };
    }
}
