package omi.miax.miaxoptions.expressinterface.mei.v1_3_c.enums;

import java.util.Optional;

/**
 * Cancel Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

    /**
     * Exchange Initiated Cancel
     */
    EXCHANGE_INITIATED_CANCEL('E', "Exchange Initiated Cancel"),

    /**
     * Firm Initiated Cancel
     */
    FIRM_INITIATED_CANCEL('U', "Firm Initiated Cancel"),

    /**
     * Canceled Due To Inactivation Of Option
     */
    CANCELED_DUE_TO_INACTIVATION_OF_OPTION('I', "Canceled Due To Inactivation Of Option"),

    /**
     * Canceled Due To Arm Protection
     */
    CANCELED_DUE_TO_ARM_PROTECTION('R', "Canceled Due To Arm Protection"),

    /**
     * Cancel For Unexecuted Part Of E Quote
     */
    CANCEL_FOR_UNEXECUTED_PART_OF_E_QUOTE('S', "Cancel For Unexecuted Part Of E Quote"),

    /**
     * Cancel For Quote Unused In Opening Reopening Or Closing
     */
    CANCEL_FOR_QUOTE_UNUSED_IN_OPENING_REOPENING_OR_CLOSING('W', "Cancel For Quote Unused In Opening Reopening Or Closing"),

    /**
     * Cancel Of Resting Quote Crossed By Opposite Side Quote Of Same Mpid
     */
    CANCEL_OF_RESTING_QUOTE_CROSSED_BY_OPPOSITE_SIDE_QUOTE_OF_SAME_MPID('C', "Cancel Of Resting Quote Crossed By Opposite Side Quote Of Same Mpid"),

    /**
     * Canceled Due To Deletion Of Mpid
     */
    CANCELED_DUE_TO_DELETION_OF_MPID('M', "Canceled Due To Deletion Of Mpid"),

    /**
     * Canceled Due To Deletion Of Mpid Underlying Permission
     */
    CANCELED_DUE_TO_DELETION_OF_MPID_UNDERLYING_PERMISSION('P', "Canceled Due To Deletion Of Mpid Underlying Permission"),

    /**
     * Canceled Due To Trading Halt
     */
    CANCELED_DUE_TO_TRADING_HALT('T', "Canceled Due To Trading Halt");

    private final char wire;

    private final String description;

    CancelReason(char wire, String description) {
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
    public static Optional<CancelReason> fromWire(char wire) {
        return switch (wire) {
            case 'E' -> Optional.of(EXCHANGE_INITIATED_CANCEL);
            case 'U' -> Optional.of(FIRM_INITIATED_CANCEL);
            case 'I' -> Optional.of(CANCELED_DUE_TO_INACTIVATION_OF_OPTION);
            case 'R' -> Optional.of(CANCELED_DUE_TO_ARM_PROTECTION);
            case 'S' -> Optional.of(CANCEL_FOR_UNEXECUTED_PART_OF_E_QUOTE);
            case 'W' -> Optional.of(CANCEL_FOR_QUOTE_UNUSED_IN_OPENING_REOPENING_OR_CLOSING);
            case 'C' -> Optional.of(CANCEL_OF_RESTING_QUOTE_CROSSED_BY_OPPOSITE_SIDE_QUOTE_OF_SAME_MPID);
            case 'M' -> Optional.of(CANCELED_DUE_TO_DELETION_OF_MPID);
            case 'P' -> Optional.of(CANCELED_DUE_TO_DELETION_OF_MPID_UNDERLYING_PERMISSION);
            case 'T' -> Optional.of(CANCELED_DUE_TO_TRADING_HALT);
            default -> Optional.empty();
        };
    }
}
