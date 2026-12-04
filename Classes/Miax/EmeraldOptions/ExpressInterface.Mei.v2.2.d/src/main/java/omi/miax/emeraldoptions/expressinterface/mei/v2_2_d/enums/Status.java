package omi.miax.emeraldoptions.expressinterface.mei.v2_2_d.enums;

import java.util.Optional;

/**
 * Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Status {

    /**
     * Single Side Protection Reset Request Successful
     */
    SINGLE_SIDE_PROTECTION_RESET_REQUEST_SUCCESSFUL(' ', "Single Side Protection Reset Request Successful"),

    /**
     * Invalid Mpid
     */
    INVALID_MPID('M', "Invalid Mpid"),

    /**
     * Invalid Security Id Scope
     */
    INVALID_SECURITY_ID_SCOPE('C', "Invalid Security Id Scope"),

    /**
     * Invalid Security Id
     */
    INVALID_SECURITY_ID('I', "Invalid Security Id"),

    /**
     * Invalid Side
     */
    INVALID_SIDE('S', "Invalid Side"),

    /**
     * Feature Not Enabled
     */
    FEATURE_NOT_ENABLED('E', "Feature Not Enabled"),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z', "Undefined Error"),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*', "Downgraded From Older Version");

    private final char wire;

    private final String description;

    Status(char wire, String description) {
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
    public static Optional<Status> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(SINGLE_SIDE_PROTECTION_RESET_REQUEST_SUCCESSFUL);
            case 'M' -> Optional.of(INVALID_MPID);
            case 'C' -> Optional.of(INVALID_SECURITY_ID_SCOPE);
            case 'I' -> Optional.of(INVALID_SECURITY_ID);
            case 'S' -> Optional.of(INVALID_SIDE);
            case 'E' -> Optional.of(FEATURE_NOT_ENABLED);
            case 'Z' -> Optional.of(UNDEFINED_ERROR);
            case '*' -> Optional.of(DOWNGRADED_FROM_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
