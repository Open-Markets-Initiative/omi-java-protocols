package omi.miax.pearloptions.expressorders.meo.v2_2_a.enums;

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
     * Liquidity Mass Cancel Response; the Liquidity Protection Reset Response prints A = ARM2 Underlying level protection is in effect
     */
    ALL_SPECIFIED_SLAP_CODES_ARE_ALREADY_PURGED('A', "Liquidity Mass Cancel Response; the Liquidity Protection Reset Response prints A = ARM2 Underlying level protection is in effect"),

    /**
     * Slap Codes Are Not Provided In The Request
     */
    SLAP_CODES_ARE_NOT_PROVIDED_IN_THE_REQUEST('B', "Slap Codes Are Not Provided In The Request"),

    /**
     * Liquidity Mass Cancel Response; Cannot reset while not in LOW in the Liquidity Protection Reset Response; Invalid Product ID in the Single Side Liquidity Protection Reset Response
     */
    CANNOT_CANCEL_WHILE_NOT_IN_LOW('C', "Liquidity Mass Cancel Response; Cannot reset while not in LOW in the Liquidity Protection Reset Response; Invalid Product ID in the Single Side Liquidity Protection Reset Response"),

    /**
     * SLAP reset while Standard/Hybrid mass-cancel is in effect in the Liquidity Protection Reset Response
     */
    SLAP_PURGE_WHILE_STANDARD_HYBRID_MASS_CANCEL_IS_ACTIVE('D', "SLAP reset while Standard/Hybrid mass-cancel is in effect in the Liquidity Protection Reset Response"),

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
     * Liquidity Protection Reset Response; Invalid Side in the Single Side Liquidity Protection Reset Response
     */
    INVALID_SCOPE('S', "Liquidity Protection Reset Response; Invalid Side in the Single Side Liquidity Protection Reset Response"),

    /**
     * Invalid Underlying
     */
    INVALID_UNDERLYING('U', "Invalid Underlying"),

    /**
     * Slap Feature Disabled
     */
    SLAP_FEATURE_DISABLED('X', "Slap Feature Disabled"),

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
            case 'A' -> Optional.of(ALL_SPECIFIED_SLAP_CODES_ARE_ALREADY_PURGED);
            case 'B' -> Optional.of(SLAP_CODES_ARE_NOT_PROVIDED_IN_THE_REQUEST);
            case 'C' -> Optional.of(CANNOT_CANCEL_WHILE_NOT_IN_LOW);
            case 'D' -> Optional.of(SLAP_PURGE_WHILE_STANDARD_HYBRID_MASS_CANCEL_IS_ACTIVE);
            case 'E' -> Optional.of(FEATURE_NOT_ENABLED);
            case 'F' -> Optional.of(ARM_2_FIRM_LEVEL_PROTECTION_IS_IN_EFFECT);
            case 'J' -> Optional.of(MASS_CANCEL_SCOPE_CONTAINS_INVALID_VALUE);
            case 'M' -> Optional.of(UNKNOWN_MPID);
            case 'N' -> Optional.of(ALL_ORDERS_HAVE_ALREADY_BEEN_CANCELED);
            case 'S' -> Optional.of(INVALID_SCOPE);
            case 'U' -> Optional.of(INVALID_UNDERLYING);
            case 'X' -> Optional.of(SLAP_FEATURE_DISABLED);
            case 'Z' -> Optional.of(UNDEFINED_ERROR);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
