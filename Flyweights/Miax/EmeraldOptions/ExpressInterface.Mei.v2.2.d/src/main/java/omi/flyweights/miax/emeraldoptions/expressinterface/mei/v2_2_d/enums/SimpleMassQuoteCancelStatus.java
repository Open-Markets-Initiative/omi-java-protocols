package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.enums;

/**
 * Simple Mass Quote Cancel Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SimpleMassQuoteCancelStatus {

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
     * Emerald Closed Request Cannot Be Completed
     */
    EMERALD_CLOSED_REQUEST_CANNOT_BE_COMPLETED('C'),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z');

    private static final SimpleMassQuoteCancelStatus[] BY_WIRE = new SimpleMassQuoteCancelStatus[256];

    static {
        for (SimpleMassQuoteCancelStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SimpleMassQuoteCancelStatus(char wire) {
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
    public static SimpleMassQuoteCancelStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
