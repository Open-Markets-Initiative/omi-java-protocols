package omi.flyweights.miax.pearloptions.expressorders.meo.v2_1_a.enums;

/**
 * Assignment settings status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AssignmentSettingsStatus {

    /**
     * Settings Applied Successfully
     */
    SETTINGS_APPLIED_SUCCESSFULLY(' '),

    /**
     * Invalid Action
     */
    INVALID_ACTION('A'),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('M'),

    /**
     * Invalid Request For Eem Mpid
     */
    INVALID_REQUEST_FOR_EEM_MPID('E'),

    /**
     * Only allowed during settings window
     */
    SETTINGS_NOT_PERMITTED('T'),

    /**
     * Invalid Product Code
     */
    INVALID_PRODUCT_CODE('I'),

    /**
     * Assign in Call Options assigns for entire series
     */
    ASSIGNMENT_CANNOT_BE_FOR_PUT_OPTIONS('P'),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final AssignmentSettingsStatus[] BY_WIRE = new AssignmentSettingsStatus[256];

    static {
        for (AssignmentSettingsStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AssignmentSettingsStatus(char wire) {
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
    public static AssignmentSettingsStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
