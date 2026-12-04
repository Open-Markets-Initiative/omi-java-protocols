package omi.flyweights.miax.miaxoptions.expressinterface.mei.v1_3_c.enums;

/**
 * ARM Settings Update Status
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
     * Not Permitted
     */
    NOT_PERMITTED('X'),

    /**
     * No Such Arm Settings
     */
    NO_SUCH_ARM_SETTINGS('N'),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z');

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
