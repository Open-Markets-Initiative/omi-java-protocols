package omi.miax.miaxoptions.expressinterface.mei.v1_7_c.enums;

import java.util.Optional;

/**
 * Quote Protection Reset Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteProtectionResetStatus {

    /**
     * Quote Protection Reset Successful
     */
    QUOTE_PROTECTION_RESET_SUCCESSFUL(' ', "Quote Protection Reset Successful"),

    /**
     * Invalid Underlying
     */
    INVALID_UNDERLYING('U', "Invalid Underlying"),

    /**
     * Mass Quote Cancel Still In Progress
     */
    MASS_QUOTE_CANCEL_STILL_IN_PROGRESS('I', "Mass Quote Cancel Still In Progress"),

    /**
     * Halt Triggered Cleanup Of Quotes Still In Progress
     */
    HALT_TRIGGERED_CLEANUP_OF_QUOTES_STILL_IN_PROGRESS('H', "Halt Triggered Cleanup Of Quotes Still In Progress"),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('M', "Unknown Mpid"),

    /**
     * Not Permitted
     */
    NOT_PERMITTED('X', "Not Permitted"),

    /**
     * Miax Closed Request Cannot Be Completed
     */
    MIAX_CLOSED_REQUEST_CANNOT_BE_COMPLETED('C', "Miax Closed Request Cannot Be Completed"),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z', "Undefined Error");

    private final char wire;

    private final String description;

    QuoteProtectionResetStatus(char wire, String description) {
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
    public static Optional<QuoteProtectionResetStatus> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(QUOTE_PROTECTION_RESET_SUCCESSFUL);
            case 'U' -> Optional.of(INVALID_UNDERLYING);
            case 'I' -> Optional.of(MASS_QUOTE_CANCEL_STILL_IN_PROGRESS);
            case 'H' -> Optional.of(HALT_TRIGGERED_CLEANUP_OF_QUOTES_STILL_IN_PROGRESS);
            case 'M' -> Optional.of(UNKNOWN_MPID);
            case 'X' -> Optional.of(NOT_PERMITTED);
            case 'C' -> Optional.of(MIAX_CLOSED_REQUEST_CANNOT_BE_COMPLETED);
            case 'Z' -> Optional.of(UNDEFINED_ERROR);
            default -> Optional.empty();
        };
    }
}
