package omi.miax.miaxoptions.expressinterface.mei.v2_12.enums;

import java.util.Optional;

/**
 * ARM Settings Update Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ArmSettingsUpdateStatus {

    /**
     * Settings Applied Successfully
     */
    SETTINGS_APPLIED_SUCCESSFULLY(' ', "Settings Applied Successfully"),

    /**
     * Invalid Action
     */
    INVALID_ACTION('A', "Invalid Action"),

    /**
     * Invalid Origin Multiplier Value
     */
    INVALID_ORIGIN_MULTIPLIER_VALUE('B', "Invalid Origin Multiplier Value"),

    /**
     * Enhanced Arm Feature Is Disabled
     */
    ENHANCED_ARM_FEATURE_IS_DISABLED('C', "Enhanced Arm Feature Is Disabled"),

    /**
     * Invalid Allowable Engagement Percentage / Invalid ARM Threshold
     */
    INVALID_ALLOWABLE_ENGAGEMENT_PERCENTAGE('P', "Invalid Allowable Engagement Percentage / Invalid ARM Threshold"),

    /**
     * Invalid Counting Period
     */
    INVALID_COUNTING_PERIOD('D', "Invalid Counting Period"),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('M', "Unknown Mpid"),

    /**
     * Invalid Underlying
     */
    INVALID_UNDERLYING('U', "Invalid Underlying"),

    /**
     * Not Permitted
     */
    NOT_PERMITTED('X', "Not Permitted"),

    /**
     * No such ARM settings / No such ARM2 setting
     */
    NO_SUCH_ARM_SETTINGS('N', "No such ARM settings / No such ARM2 setting"),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z', "Undefined Error"),

    /**
     * Feature Not Supported
     */
    FEATURE_NOT_SUPPORTED('E', "Feature Not Supported");

    private final char wire;

    private final String description;

    ArmSettingsUpdateStatus(char wire, String description) {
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
    public static Optional<ArmSettingsUpdateStatus> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(SETTINGS_APPLIED_SUCCESSFULLY);
            case 'A' -> Optional.of(INVALID_ACTION);
            case 'B' -> Optional.of(INVALID_ORIGIN_MULTIPLIER_VALUE);
            case 'C' -> Optional.of(ENHANCED_ARM_FEATURE_IS_DISABLED);
            case 'P' -> Optional.of(INVALID_ALLOWABLE_ENGAGEMENT_PERCENTAGE);
            case 'D' -> Optional.of(INVALID_COUNTING_PERIOD);
            case 'M' -> Optional.of(UNKNOWN_MPID);
            case 'U' -> Optional.of(INVALID_UNDERLYING);
            case 'X' -> Optional.of(NOT_PERMITTED);
            case 'N' -> Optional.of(NO_SUCH_ARM_SETTINGS);
            case 'Z' -> Optional.of(UNDEFINED_ERROR);
            case 'E' -> Optional.of(FEATURE_NOT_SUPPORTED);
            default -> Optional.empty();
        };
    }
}
