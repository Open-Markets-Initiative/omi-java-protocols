package omi.flyweights.miax.miaxoptions.expressinterface.mei.v1_8.enums;

/**
 * Mass Quote Cancel Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MassQuoteCancelStatus {

    /**
     * Cancel Successful
     */
    CANCEL_SUCCESSFUL(' '),

    /**
     * Invalid Underlying
     */
    INVALID_UNDERLYING('U'),

    /**
     * Mass Quote Cancel Still In Progress
     */
    MASS_QUOTE_CANCEL_STILL_IN_PROGRESS('I'),

    /**
     * Halt Triggered Cleanup Of Quotes Still In Progress
     */
    HALT_TRIGGERED_CLEANUP_OF_QUOTES_STILL_IN_PROGRESS('H'),

    /**
     * All Quote Have Already Been Canceled
     */
    ALL_QUOTE_HAVE_ALREADY_BEEN_CANCELED('N'),

    /**
     * Not Permitted
     */
    NOT_PERMITTED('X'),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('M'),

    /**
     * Miax Closed Request Cannot Be Completed
     */
    MIAX_CLOSED_REQUEST_CANNOT_BE_COMPLETED('C'),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final MassQuoteCancelStatus[] BY_WIRE = new MassQuoteCancelStatus[256];

    static {
        for (MassQuoteCancelStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MassQuoteCancelStatus(char wire) {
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
    public static MassQuoteCancelStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
