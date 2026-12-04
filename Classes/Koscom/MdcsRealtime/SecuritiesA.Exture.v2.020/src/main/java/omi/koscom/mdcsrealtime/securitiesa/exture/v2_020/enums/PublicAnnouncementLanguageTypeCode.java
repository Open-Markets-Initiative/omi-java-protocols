package omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.enums;

import java.util.Optional;

/**
 * 1: Korean 2: English.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PublicAnnouncementLanguageTypeCode {

    /**
     * Korean
     */
    KOREAN('1', "Korean"),

    /**
     * English
     */
    ENGLISH('2', "English");

    private final char wire;

    private final String description;

    PublicAnnouncementLanguageTypeCode(char wire, String description) {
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
    public static Optional<PublicAnnouncementLanguageTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(KOREAN);
            case '2' -> Optional.of(ENGLISH);
            default -> Optional.empty();
        };
    }
}
