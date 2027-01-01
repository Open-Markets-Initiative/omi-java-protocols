package omi.miax.pearloptions.expressorders.meo.v2_0_b.enums;

import java.util.Optional;

/**
 * ARM2 settings update status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Arm2SettingsUpdateStatus {

    /**
     * Settings Applied Successfully
     */
    SETTINGS_APPLIED_SUCCESSFULLY(' ', "Settings Applied Successfully"),

    /**
     * Invalid Action
     */
    INVALID_ACTION('A', "Invalid Action"),

    /**
     * Invalid Arm Threshold
     */
    INVALID_ARM_THRESHOLD('P', "Invalid Arm Threshold"),

    /**
     * Invalid Counting Period
     */
    INVALID_COUNTING_PERIOD('D', "Invalid Counting Period"),

    /**
     * Invalid For Eem Mpid
     */
    INVALID_FOR_EEM_MPID('I', "Invalid For Eem Mpid"),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('M', "Unknown Mpid"),

    /**
     * Invalid Underlying
     */
    INVALID_UNDERLYING('U', "Invalid Underlying"),

    /**
     * No Such Arm 2 Setting
     */
    NO_SUCH_ARM_2_SETTING('N', "No Such Arm 2 Setting"),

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

    Arm2SettingsUpdateStatus(char wire, String description) {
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
    public static Optional<Arm2SettingsUpdateStatus> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(SETTINGS_APPLIED_SUCCESSFULLY);
            case 'A' -> Optional.of(INVALID_ACTION);
            case 'P' -> Optional.of(INVALID_ARM_THRESHOLD);
            case 'D' -> Optional.of(INVALID_COUNTING_PERIOD);
            case 'I' -> Optional.of(INVALID_FOR_EEM_MPID);
            case 'M' -> Optional.of(UNKNOWN_MPID);
            case 'U' -> Optional.of(INVALID_UNDERLYING);
            case 'N' -> Optional.of(NO_SUCH_ARM_2_SETTING);
            case 'Z' -> Optional.of(UNDEFINED_ERROR);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
