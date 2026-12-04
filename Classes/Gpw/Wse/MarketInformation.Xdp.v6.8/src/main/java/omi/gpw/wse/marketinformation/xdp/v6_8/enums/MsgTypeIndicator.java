package omi.gpw.wse.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Field defines the character or nature of the message being sent
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MsgTypeIndicator {

    /**
     * Functional
     */
    FUNCTIONAL('F', "Functional"),

    /**
     * Technical
     */
    TECHNICAL('T', "Technical"),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' ', "Not Applicable");

    private final char wire;

    private final String description;

    MsgTypeIndicator(char wire, String description) {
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
    public static Optional<MsgTypeIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'F' -> Optional.of(FUNCTIONAL);
            case 'T' -> Optional.of(TECHNICAL);
            case ' ' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
