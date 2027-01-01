package omi.miax.pearloptions.expressorders.meo.v2_0_b.enums;

import java.util.Optional;

/**
 * Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Status {

    /**
     * Cancel successful; Order Protection reset successful; Single Side Protection Reset Request successful
     */
    SUCCESSFUL(' ', "Cancel successful; Order Protection reset successful; Single Side Protection Reset Request successful"),

    /**
     * Liquidity Protection Reset Response
     */
    ARM_2_UNDERLYING_LEVEL_PROTECTION_IS_IN_EFFECT('A', "Liquidity Protection Reset Response"),

    /**
     * Liquidity Mass Cancel Response; Cannot reset while not in LOW in the Liquidity Protection Reset Response; Invalid Product ID in the Single Side Liquidity Protection Reset Response
     */
    CANNOT_CANCEL_WHILE_NOT_IN_LOW('C', "Liquidity Mass Cancel Response; Cannot reset while not in LOW in the Liquidity Protection Reset Response; Invalid Product ID in the Single Side Liquidity Protection Reset Response"),

    /**
     * Single Side Liquidity Protection Reset Response
     */
    FEATURE_NOT_ENABLED('E', "Single Side Liquidity Protection Reset Response"),

    /**
     * Liquidity Protection Reset Response
     */
    ARM_2_FIRM_LEVEL_PROTECTION_IS_IN_EFFECT('F', "Liquidity Protection Reset Response"),

    /**
     * Liquidity Mass Cancel Response
     */
    MASS_CANCEL_SCOPE_CONTAINS_INVALID_VALUE('J', "Liquidity Mass Cancel Response"),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('M', "Unknown Mpid"),

    /**
     * Liquidity Mass Cancel Response
     */
    ALL_ORDERS_HAVE_ALREADY_BEEN_CANCELED('N', "Liquidity Mass Cancel Response"),

    /**
     * Single Side Liquidity Protection Reset Response
     */
    INVALID_SIDE('S', "Single Side Liquidity Protection Reset Response"),

    /**
     * Invalid Underlying
     */
    INVALID_UNDERLYING('U', "Invalid Underlying"),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z', "Undefined Error"),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*', "Downgraded From Older Version");

    private final char wire;

    private final String description;

    Status(char wire, String description) {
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
    public static Optional<Status> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(SUCCESSFUL);
            case 'A' -> Optional.of(ARM_2_UNDERLYING_LEVEL_PROTECTION_IS_IN_EFFECT);
            case 'C' -> Optional.of(CANNOT_CANCEL_WHILE_NOT_IN_LOW);
            case 'E' -> Optional.of(FEATURE_NOT_ENABLED);
            case 'F' -> Optional.of(ARM_2_FIRM_LEVEL_PROTECTION_IS_IN_EFFECT);
            case 'J' -> Optional.of(MASS_CANCEL_SCOPE_CONTAINS_INVALID_VALUE);
            case 'M' -> Optional.of(UNKNOWN_MPID);
            case 'N' -> Optional.of(ALL_ORDERS_HAVE_ALREADY_BEEN_CANCELED);
            case 'S' -> Optional.of(INVALID_SIDE);
            case 'U' -> Optional.of(INVALID_UNDERLYING);
            case 'Z' -> Optional.of(UNDEFINED_ERROR);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
