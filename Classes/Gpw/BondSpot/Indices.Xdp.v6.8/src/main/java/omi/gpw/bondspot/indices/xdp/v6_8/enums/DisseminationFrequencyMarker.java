package omi.gpw.bondspot.indices.xdp.v6_8.enums;

import java.util.Optional;

/**
 * One letter marker determining, whether the information on index value will be published in the next message at a particular level
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DisseminationFrequencyMarker {

    /**
     * When The Message At A Particular Level Is Published Regularly At The Session
     */
    WHEN_THE_MESSAGE_AT_A_PARTICULAR_LEVEL_IS_PUBLISHED_REGULARLY_AT_THE_SESSION('0', "When The Message At A Particular Level Is Published Regularly At The Session"),

    /**
     * When The Message At A Particular Level Is Published At The Session On A One Time Basis
     */
    WHEN_THE_MESSAGE_AT_A_PARTICULAR_LEVEL_IS_PUBLISHED_AT_THE_SESSION_ON_A_ONE_TIME_BASIS('1', "When The Message At A Particular Level Is Published At The Session On A One Time Basis");

    private final char wire;

    private final String description;

    DisseminationFrequencyMarker(char wire, String description) {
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
    public static Optional<DisseminationFrequencyMarker> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(WHEN_THE_MESSAGE_AT_A_PARTICULAR_LEVEL_IS_PUBLISHED_REGULARLY_AT_THE_SESSION);
            case '1' -> Optional.of(WHEN_THE_MESSAGE_AT_A_PARTICULAR_LEVEL_IS_PUBLISHED_AT_THE_SESSION_ON_A_ONE_TIME_BASIS);
            default -> Optional.empty();
        };
    }
}
