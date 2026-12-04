package omi.miax.miaxoptions.mpf.mach.v1_1.enums;

import java.util.Optional;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * This is the message format that will be used to disseminate the “seconds” part of the timestamp that is applicable to all messages that are sent in the current second.
     */
    SYSTEM_TIME_MESSAGE('1', "This is the message format that will be used to disseminate the \u201Cseconds\u201D part of the timestamp that is applicable to all messages that are sent in the current second."),

    /**
     * This is the message format that will be used to disseminate all Synthetic Future symbol definitions for the current session.
     */
    SYMBOL_DEFINITION_MESSAGE('s', "This is the message format that will be used to disseminate all Synthetic Future symbol definitions for the current session."),

    /**
     * This is the message format that will be used to disseminate current index value. The index value may be the index cash value or the index settlement value, as identified by the Index Symbol.
     */
    INDEX_VALUE_MESSAGE('I', "This is the message format that will be used to disseminate current index value. The index value may be the index cash value or the index settlement value, as identified by the Index Symbol."),

    /**
     * This is the message format that will be used to disseminate current Synthetic Future values. The specific Synthetic Future value is identified by the Synthetic Future Symbol.
     */
    SYNTHETIC_FUTURE_VALUE_MESSAGE('Z', "This is the message format that will be used to disseminate current Synthetic Future values. The specific Synthetic Future value is identified by the Synthetic Future Symbol.");

    private final char wire;

    private final String description;

    MessageType(char wire, String description) {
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
    public static Optional<MessageType> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(SYSTEM_TIME_MESSAGE);
            case 's' -> Optional.of(SYMBOL_DEFINITION_MESSAGE);
            case 'I' -> Optional.of(INDEX_VALUE_MESSAGE);
            case 'Z' -> Optional.of(SYNTHETIC_FUTURE_VALUE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
