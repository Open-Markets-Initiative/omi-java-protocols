package omi.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums;

import java.util.Optional;

/**
 * ELW rights type code such as standard and digital. * Digital ELW: An ELW adopting digital option that makes a payment if a price exceeds certain level rather than a profit is being made depends on und.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ElwRightsTypeCode {

    /**
     * Standard
     */
    STANDARD('0', "Standard"),

    /**
     * Digital
     */
    DIGITAL('1', "Digital"),

    /**
     * Knock Out
     */
    KNOCK_OUT('2', "Knock Out");

    private final char wire;

    private final String description;

    ElwRightsTypeCode(char wire, String description) {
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
    public static Optional<ElwRightsTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(STANDARD);
            case '1' -> Optional.of(DIGITAL);
            case '2' -> Optional.of(KNOCK_OUT);
            default -> Optional.empty();
        };
    }
}
