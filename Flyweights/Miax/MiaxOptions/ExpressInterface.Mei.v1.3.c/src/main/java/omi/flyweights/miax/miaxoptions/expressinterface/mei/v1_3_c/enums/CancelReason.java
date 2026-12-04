package omi.flyweights.miax.miaxoptions.expressinterface.mei.v1_3_c.enums;

/**
 * Cancel Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * Exchange Initiated Cancel
     */
    EXCHANGE_INITIATED_CANCEL('E'),

    /**
     * Firm Initiated Cancel
     */
    FIRM_INITIATED_CANCEL('U'),

    /**
     * Canceled Due To Inactivation Of Option
     */
    CANCELED_DUE_TO_INACTIVATION_OF_OPTION('I'),

    /**
     * Canceled Due To Arm Protection
     */
    CANCELED_DUE_TO_ARM_PROTECTION('R'),

    /**
     * Cancel For Unexecuted Part Of E Quote
     */
    CANCEL_FOR_UNEXECUTED_PART_OF_E_QUOTE('S'),

    /**
     * Cancel For Quote Unused In Opening Reopening Or Closing
     */
    CANCEL_FOR_QUOTE_UNUSED_IN_OPENING_REOPENING_OR_CLOSING('W'),

    /**
     * Cancel Of Resting Quote Crossed By Opposite Side Quote Of Same Mpid
     */
    CANCEL_OF_RESTING_QUOTE_CROSSED_BY_OPPOSITE_SIDE_QUOTE_OF_SAME_MPID('C'),

    /**
     * Canceled Due To Deletion Of Mpid
     */
    CANCELED_DUE_TO_DELETION_OF_MPID('M'),

    /**
     * Canceled Due To Deletion Of Mpid Underlying Permission
     */
    CANCELED_DUE_TO_DELETION_OF_MPID_UNDERLYING_PERMISSION('P'),

    /**
     * Canceled Due To Trading Halt
     */
    CANCELED_DUE_TO_TRADING_HALT('T');

    private static final CancelReason[] BY_WIRE = new CancelReason[256];

    static {
        for (CancelReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelReason(char wire) {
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
    public static CancelReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
