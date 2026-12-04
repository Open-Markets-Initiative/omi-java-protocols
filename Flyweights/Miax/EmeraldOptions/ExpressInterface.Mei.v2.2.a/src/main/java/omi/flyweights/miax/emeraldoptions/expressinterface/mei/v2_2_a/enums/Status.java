package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_a.enums;

/**
 * Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Status {

    /**
     * Single Side Protection Reset Request Successful
     */
    SINGLE_SIDE_PROTECTION_RESET_REQUEST_SUCCESSFUL(' '),

    /**
     * Invalid Mpid
     */
    INVALID_MPID('M'),

    /**
     * Invalid Security Id Scope
     */
    INVALID_SECURITY_ID_SCOPE('C'),

    /**
     * Invalid Security Id
     */
    INVALID_SECURITY_ID('I'),

    /**
     * Invalid Side
     */
    INVALID_SIDE('S'),

    /**
     * Feature Not Enabled
     */
    FEATURE_NOT_ENABLED('E'),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final Status[] BY_WIRE = new Status[256];

    static {
        for (Status value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Status(char wire) {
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
    public static Status get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
