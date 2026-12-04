package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * Action related to the corresponding limit: ? = Not Set (message does not modify the Limit) E = Enforce Limit (by rejecting and eliminating orders when Limit is reached) N = None (Limit is disabled) W = Warning (by sending an MN: Risk Limits Usage message when Limit is reached)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DefaultShortExposureAction {

    /**
     * Not Set Message Does Not Modify The Limit
     */
    NOT_SET('?', "Not Set Message Does Not Modify The Limit"),

    /**
     * Enforce Limit By Rejecting And Eliminating Orders When Limit Is Reached
     */
    ENFORCE_LIMIT('E', "Enforce Limit By Rejecting And Eliminating Orders When Limit Is Reached"),

    /**
     * None Limit Is Disabled
     */
    NONE('N', "None Limit Is Disabled"),

    /**
     * Warning By Sending An Mn Risk Limits Usage Message When Limit Is Reached
     */
    WARNING('W', "Warning By Sending An Mn Risk Limits Usage Message When Limit Is Reached");

    private final char wire;

    private final String description;

    DefaultShortExposureAction(char wire, String description) {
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
    public static Optional<DefaultShortExposureAction> fromWire(char wire) {
        return switch (wire) {
            case '?' -> Optional.of(NOT_SET);
            case 'E' -> Optional.of(ENFORCE_LIMIT);
            case 'N' -> Optional.of(NONE);
            case 'W' -> Optional.of(WARNING);
            default -> Optional.empty();
        };
    }
}
