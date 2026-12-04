package omi.miax.miaxoptions.expressinterface.mei.v1_7_c.enums;

import java.util.Optional;

/**
 * Cancel Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelReason {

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
    CANCEL_OF_RESTING_QUOTE_CROSSED_BY_OPPOSITE_SIDE_QUOTE_OF_SAME_MPID('C', "Cancel Of Resting Quote Crossed By Opposite Side Quote Of Same Mpid");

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
            case 'S' -> Optional.of(CANCEL_FOR_UNEXECUTED_PART_OF_E_QUOTE);
            case 'W' -> Optional.of(CANCEL_FOR_QUOTE_UNUSED_IN_OPENING_REOPENING_OR_CLOSING);
            case 'C' -> Optional.of(CANCEL_OF_RESTING_QUOTE_CROSSED_BY_OPPOSITE_SIDE_QUOTE_OF_SAME_MPID);
            default -> Optional.empty();
        };
    }
}
