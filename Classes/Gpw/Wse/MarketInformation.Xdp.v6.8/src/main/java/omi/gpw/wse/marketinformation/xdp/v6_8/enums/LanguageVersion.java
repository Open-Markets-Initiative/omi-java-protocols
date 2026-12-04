package omi.gpw.wse.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Field defines the language of the contents of the message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LanguageVersion {

    /**
     * Polish Version Of The Message
     */
    POLISH_VERSION_OF_THE_MESSAGE('P', "Polish Version Of The Message"),

    /**
     * English Version Of The Message
     */
    ENGLISH_VERSION_OF_THE_MESSAGE('E', "English Version Of The Message"),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' ', "Not Applicable");

    private final char wire;

    private final String description;

    LanguageVersion(char wire, String description) {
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
    public static Optional<LanguageVersion> fromWire(char wire) {
        return switch (wire) {
            case 'P' -> Optional.of(POLISH_VERSION_OF_THE_MESSAGE);
            case 'E' -> Optional.of(ENGLISH_VERSION_OF_THE_MESSAGE);
            case ' ' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
