package omi.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums;

import java.util.Optional;

/**
 * Application type, naming who applies for the product definition.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ApplicationType {

    /**
     * Traders Delegated Application
     */
    TRADERS_DELEGATED_APPLICATION('1', "Traders Delegated Application"),

    /**
     * Proprietary Traders Self Application
     */
    PROPRIETARY_TRADERS_SELF_APPLICATION('2', "Proprietary Traders Self Application"),

    /**
     * Fcms Self Application
     */
    FCMS_SELF_APPLICATION('3', "Fcms Self Application");

    private final char wire;

    private final String description;

    ApplicationType(char wire, String description) {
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
    public static Optional<ApplicationType> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(TRADERS_DELEGATED_APPLICATION);
            case '2' -> Optional.of(PROPRIETARY_TRADERS_SELF_APPLICATION);
            case '3' -> Optional.of(FCMS_SELF_APPLICATION);
            default -> Optional.empty();
        };
    }
}
