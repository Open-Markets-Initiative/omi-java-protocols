package omi.miax.pearloptions.expressorders.meo.v2_1_a.enums;

import java.util.Optional;

/**
 * Assignment settings status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AssignmentSettingsStatus {

    /**
     * Settings Applied Successfully
     */
    SETTINGS_APPLIED_SUCCESSFULLY(' ', "Settings Applied Successfully"),

    /**
     * Invalid Action
     */
    INVALID_ACTION('A', "Invalid Action"),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('M', "Unknown Mpid"),

    /**
     * Invalid Request For Eem Mpid
     */
    INVALID_REQUEST_FOR_EEM_MPID('E', "Invalid Request For Eem Mpid"),

    /**
     * Only allowed during settings window
     */
    SETTINGS_NOT_PERMITTED('T', "Only allowed during settings window"),

    /**
     * Invalid Product Code
     */
    INVALID_PRODUCT_CODE('I', "Invalid Product Code"),

    /**
     * Assign in Call Options assigns for entire series
     */
    ASSIGNMENT_CANNOT_BE_FOR_PUT_OPTIONS('P', "Assign in Call Options assigns for entire series"),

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

    AssignmentSettingsStatus(char wire, String description) {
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
    public static Optional<AssignmentSettingsStatus> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(SETTINGS_APPLIED_SUCCESSFULLY);
            case 'A' -> Optional.of(INVALID_ACTION);
            case 'M' -> Optional.of(UNKNOWN_MPID);
            case 'E' -> Optional.of(INVALID_REQUEST_FOR_EEM_MPID);
            case 'T' -> Optional.of(SETTINGS_NOT_PERMITTED);
            case 'I' -> Optional.of(INVALID_PRODUCT_CODE);
            case 'P' -> Optional.of(ASSIGNMENT_CANNOT_BE_FOR_PUT_OPTIONS);
            case 'Z' -> Optional.of(UNDEFINED_ERROR);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
