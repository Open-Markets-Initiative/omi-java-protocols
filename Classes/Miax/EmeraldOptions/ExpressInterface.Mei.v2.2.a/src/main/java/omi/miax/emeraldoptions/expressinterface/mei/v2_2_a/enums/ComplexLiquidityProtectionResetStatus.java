package omi.miax.emeraldoptions.expressinterface.mei.v2_2_a.enums;

import java.util.Optional;

/**
 * Complex Liquidity Protection Reset Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ComplexLiquidityProtectionResetStatus {

    /**
     * Complex Liquidity Protection Reset Successful
     */
    COMPLEX_LIQUIDITY_PROTECTION_RESET_SUCCESSFUL(' ', "Complex Liquidity Protection Reset Successful"),

    /**
     * Invalid Underlying
     */
    INVALID_UNDERLYING('U', "Invalid Underlying"),

    /**
     * Complex Mass Liquidity Cancel Still In Progress
     */
    COMPLEX_MASS_LIQUIDITY_CANCEL_STILL_IN_PROGRESS('I', "Complex Mass Liquidity Cancel Still In Progress"),

    /**
     * Halt Triggered Cleanup Of Liquidities Still In Progress
     */
    HALT_TRIGGERED_CLEANUP_OF_LIQUIDITIES_STILL_IN_PROGRESS('H', "Halt Triggered Cleanup Of Liquidities Still In Progress"),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('M', "Unknown Mpid"),

    /**
     * Not Permitted
     */
    NOT_PERMITTED('X', "Not Permitted"),

    /**
     * Emerald Closed Request Cannot Be Completed
     */
    EMERALD_CLOSED_REQUEST_CANNOT_BE_COMPLETED('C', "Emerald Closed Request Cannot Be Completed"),

    /**
     * Arm 2 Underlying Level Protection Is In Effect
     */
    ARM_2_UNDERLYING_LEVEL_PROTECTION_IS_IN_EFFECT('A', "Arm 2 Underlying Level Protection Is In Effect"),

    /**
     * Arm 2 Firm Level Protection Is In Effect
     */
    ARM_2_FIRM_LEVEL_PROTECTION_IS_IN_EFFECT('F', "Arm 2 Firm Level Protection Is In Effect"),

    /**
     * Kill Switch Protection Is In Effect
     */
    KILL_SWITCH_PROTECTION_IS_IN_EFFECT('K', "Kill Switch Protection Is In Effect"),

    /**
     * Feature Not Supported
     */
    FEATURE_NOT_SUPPORTED('E', "Feature Not Supported"),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z', "Undefined Error"),

    /**
     * Invalid Request
     */
    INVALID_REQUEST('J', "Invalid Request"),

    /**
     * Not Requested
     */
    NOT_REQUESTED('Q', "Not Requested"),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*', "Downgraded From Older Version");

    private final char wire;

    private final String description;

    ComplexLiquidityProtectionResetStatus(char wire, String description) {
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
    public static Optional<ComplexLiquidityProtectionResetStatus> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(COMPLEX_LIQUIDITY_PROTECTION_RESET_SUCCESSFUL);
            case 'U' -> Optional.of(INVALID_UNDERLYING);
            case 'I' -> Optional.of(COMPLEX_MASS_LIQUIDITY_CANCEL_STILL_IN_PROGRESS);
            case 'H' -> Optional.of(HALT_TRIGGERED_CLEANUP_OF_LIQUIDITIES_STILL_IN_PROGRESS);
            case 'M' -> Optional.of(UNKNOWN_MPID);
            case 'X' -> Optional.of(NOT_PERMITTED);
            case 'C' -> Optional.of(EMERALD_CLOSED_REQUEST_CANNOT_BE_COMPLETED);
            case 'A' -> Optional.of(ARM_2_UNDERLYING_LEVEL_PROTECTION_IS_IN_EFFECT);
            case 'F' -> Optional.of(ARM_2_FIRM_LEVEL_PROTECTION_IS_IN_EFFECT);
            case 'K' -> Optional.of(KILL_SWITCH_PROTECTION_IS_IN_EFFECT);
            case 'E' -> Optional.of(FEATURE_NOT_SUPPORTED);
            case 'Z' -> Optional.of(UNDEFINED_ERROR);
            case 'J' -> Optional.of(INVALID_REQUEST);
            case 'Q' -> Optional.of(NOT_REQUESTED);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
