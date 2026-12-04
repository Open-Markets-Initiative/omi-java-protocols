package omi.gpw.bondspot.indices.xdp.v6_8.enums;

import java.util.Optional;

/**
 * TOI dissemination marker during TO index status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ToiDissemination {

    /**
     * Message 546 With Level 8 Is Sent
     */
    MESSAGE_546_WITH_LEVEL_8_IS_SENT('Y', "Message 546 With Level 8 Is Sent"),

    /**
     * Message 546 With Level 8 Is Not Sent
     */
    MESSAGE_546_WITH_LEVEL_8_IS_NOT_SENT('N', "Message 546 With Level 8 Is Not Sent");

    private final char wire;

    private final String description;

    ToiDissemination(char wire, String description) {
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
    public static Optional<ToiDissemination> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(MESSAGE_546_WITH_LEVEL_8_IS_SENT);
            case 'N' -> Optional.of(MESSAGE_546_WITH_LEVEL_8_IS_NOT_SENT);
            default -> Optional.empty();
        };
    }
}
