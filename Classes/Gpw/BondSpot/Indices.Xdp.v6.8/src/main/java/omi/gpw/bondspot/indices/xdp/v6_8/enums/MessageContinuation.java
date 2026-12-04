package omi.gpw.bondspot.indices.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Message Continuation Marker
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageContinuation {

    /**
     * The Message Is Not The Last Message Information Of The Composition Of The Index Portfolio
     */
    THE_MESSAGE_IS_NOT_THE_LAST_MESSAGE_INFORMATION_OF_THE_COMPOSITION_OF_THE_INDEX_PORTFOLIO('0', "The Message Is Not The Last Message Information Of The Composition Of The Index Portfolio"),

    /**
     * The Message Is The Last Message Information Of The Composition Of The Index Portfolio
     */
    THE_MESSAGE_IS_THE_LAST_MESSAGE_INFORMATION_OF_THE_COMPOSITION_OF_THE_INDEX_PORTFOLIO('1', "The Message Is The Last Message Information Of The Composition Of The Index Portfolio");

    private final char wire;

    private final String description;

    MessageContinuation(char wire, String description) {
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
    public static Optional<MessageContinuation> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(THE_MESSAGE_IS_NOT_THE_LAST_MESSAGE_INFORMATION_OF_THE_COMPOSITION_OF_THE_INDEX_PORTFOLIO);
            case '1' -> Optional.of(THE_MESSAGE_IS_THE_LAST_MESSAGE_INFORMATION_OF_THE_COMPOSITION_OF_THE_INDEX_PORTFOLIO);
            default -> Optional.empty();
        };
    }
}
