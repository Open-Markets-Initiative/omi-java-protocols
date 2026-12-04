package omi.miax.miaxoptions.expressinterface.mei.v2_11.enums;

import java.util.Optional;

/**
 * Complex Mass Liquidity Cancel Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ComplexMassLiquidityCancelStatus {

    /**
     * Complex Mass Liquidity Cancel Successful
     */
    COMPLEX_MASS_LIQUIDITY_CANCEL_SUCCESSFUL(' ', "Complex Mass Liquidity Cancel Successful"),

    /**
     * Invalid Underlying
     */
    INVALID_UNDERLYING('U', "Invalid Underlying"),

    /**
     * Complex Mass Liquidity Cancel Still In Progress
     */
    COMPLEX_MASS_LIQUIDITY_CANCEL_STILL_IN_PROGRESS('I', "Complex Mass Liquidity Cancel Still In Progress"),

    /**
     * Halt Triggered Cleanup Of Liquidities Still In Progress
     */
    HALT_TRIGGERED_CLEANUP_OF_LIQUIDITIES_STILL_IN_PROGRESS('H', "Halt Triggered Cleanup Of Liquidities Still In Progress"),

    /**
     * All Liquidities Have Already Been Canceled
     */
    ALL_LIQUIDITIES_HAVE_ALREADY_BEEN_CANCELED('N', "All Liquidities Have Already Been Canceled"),

    /**
     * Not Permitted
     */
    NOT_PERMITTED('X', "Not Permitted"),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('M', "Unknown Mpid"),

    /**
     * Miax Closed Request Cannot Be Completed
     */
    MIAX_CLOSED_REQUEST_CANNOT_BE_COMPLETED('C', "Miax Closed Request Cannot Be Completed"),

    /**
     * Invalid Request
     */
    INVALID_REQUEST('J', "Invalid Request"),

    /**
     * Feature Not Supported
     */
    FEATURE_NOT_SUPPORTED('E', "Feature Not Supported"),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z', "Undefined Error"),

    /**
     * Not Requested
     */
    NOT_REQUESTED('Q', "Not Requested"),

    /**
     * Attempt To Use Slap For Simple Mass Cancel When Complex Mass Cancel Not N
     */
    ATTEMPT_TO_USE_SLAP_FOR_SIMPLE_MASS_CANCEL_WHEN_COMPLEX_MASS_CANCEL_NOT_N('S', "Attempt To Use Slap For Simple Mass Cancel When Complex Mass Cancel Not N"),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*', "Downgraded From Older Version");

    private final char wire;

    private final String description;

    ComplexMassLiquidityCancelStatus(char wire, String description) {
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
    public static Optional<ComplexMassLiquidityCancelStatus> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(COMPLEX_MASS_LIQUIDITY_CANCEL_SUCCESSFUL);
            case 'U' -> Optional.of(INVALID_UNDERLYING);
            case 'I' -> Optional.of(COMPLEX_MASS_LIQUIDITY_CANCEL_STILL_IN_PROGRESS);
            case 'H' -> Optional.of(HALT_TRIGGERED_CLEANUP_OF_LIQUIDITIES_STILL_IN_PROGRESS);
            case 'N' -> Optional.of(ALL_LIQUIDITIES_HAVE_ALREADY_BEEN_CANCELED);
            case 'X' -> Optional.of(NOT_PERMITTED);
            case 'M' -> Optional.of(UNKNOWN_MPID);
            case 'C' -> Optional.of(MIAX_CLOSED_REQUEST_CANNOT_BE_COMPLETED);
            case 'J' -> Optional.of(INVALID_REQUEST);
            case 'E' -> Optional.of(FEATURE_NOT_SUPPORTED);
            case 'Z' -> Optional.of(UNDEFINED_ERROR);
            case 'Q' -> Optional.of(NOT_REQUESTED);
            case 'S' -> Optional.of(ATTEMPT_TO_USE_SLAP_FOR_SIMPLE_MASS_CANCEL_WHEN_COMPLEX_MASS_CANCEL_NOT_N);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
