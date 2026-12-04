package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * Urgency of the mail, valid values: ‘O’ - Urgent message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriorityIndicator {

    /**
     * Urgent Message
     */
    URGENT_MESSAGE('O', "Urgent Message"),

    /**
     * Non Urgent Message
     */
    NON_URGENT_MESSAGE('N', "Non Urgent Message");

    private final char wire;

    private final String description;

    PriorityIndicator(char wire, String description) {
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
    public static Optional<PriorityIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(URGENT_MESSAGE);
            case 'N' -> Optional.of(NON_URGENT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
