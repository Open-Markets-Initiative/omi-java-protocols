package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_3_a.enums;

/**
 * ARM settings update status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ArmSettingsUpdateStatus {

    /**
     * Settings Applied Successfully
     */
    SETTINGS_APPLIED_SUCCESSFULLY(' '),

    /**
     * Invalid Action
     */
    INVALID_ACTION('A'),

    /**
     * Invalid Origin Multiplier Value
     */
    INVALID_ORIGIN_MULTIPLIER_VALUE('B'),

    /**
     * Enhanced Arm Feature Is Disabled
     */
    ENHANCED_ARM_FEATURE_IS_DISABLED('C'),

    /**
     * Invalid Allowable Engagement Percentage
     */
    INVALID_ALLOWABLE_ENGAGEMENT_PERCENTAGE('P'),

    /**
     * Invalid Counting Period
     */
    INVALID_COUNTING_PERIOD('D'),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('M'),

    /**
     * Invalid Underlying
     */
    INVALID_UNDERLYING('U'),

    /**
     * No Such Arm Settings
     */
    NO_SUCH_ARM_SETTINGS('N'),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final ArmSettingsUpdateStatus[] BY_WIRE = new ArmSettingsUpdateStatus[256];

    static {
        for (ArmSettingsUpdateStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ArmSettingsUpdateStatus(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ArmSettingsUpdateStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
