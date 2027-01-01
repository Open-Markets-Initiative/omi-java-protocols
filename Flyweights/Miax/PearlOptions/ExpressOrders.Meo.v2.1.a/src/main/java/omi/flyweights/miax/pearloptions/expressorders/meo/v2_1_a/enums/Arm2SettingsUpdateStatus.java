package omi.flyweights.miax.pearloptions.expressorders.meo.v2_1_a.enums;

/**
 * ARM2 settings update status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Arm2SettingsUpdateStatus {

    /**
     * Settings Applied Successfully
     */
    SETTINGS_APPLIED_SUCCESSFULLY(' '),

    /**
     * Invalid Action
     */
    INVALID_ACTION('A'),

    /**
     * Invalid Arm Threshold
     */
    INVALID_ARM_THRESHOLD('P'),

    /**
     * Invalid Counting Period
     */
    INVALID_COUNTING_PERIOD('D'),

    /**
     * Invalid For Eem Mpid
     */
    INVALID_FOR_EEM_MPID('I'),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('M'),

    /**
     * Invalid Underlying
     */
    INVALID_UNDERLYING('U'),

    /**
     * No Such Arm 2 Setting
     */
    NO_SUCH_ARM_2_SETTING('N'),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final Arm2SettingsUpdateStatus[] BY_WIRE = new Arm2SettingsUpdateStatus[256];

    static {
        for (Arm2SettingsUpdateStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Arm2SettingsUpdateStatus(char wire) {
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
    public static Arm2SettingsUpdateStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
