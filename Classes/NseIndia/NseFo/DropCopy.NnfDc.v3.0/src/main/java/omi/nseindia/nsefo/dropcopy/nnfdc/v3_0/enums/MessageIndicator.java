package omi.nseindia.nsefo.dropcopy.nnfdc.v3_0.enums;

import java.util.Optional;

/**
 * Whether a further response follows: zero for an interim message, one for the last
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageIndicator {

    /**
     * Interim Message
     */
    INTERIM_MESSAGE((short) 0, "Interim Message"),

    /**
     * Last Message
     */
    LAST_MESSAGE((short) 1, "Last Message");

    private final short wire;

    private final String description;

    MessageIndicator(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<MessageIndicator> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(INTERIM_MESSAGE);
            case 1 -> Optional.of(LAST_MESSAGE);
            default -> Optional.empty();
        };
    }
}
