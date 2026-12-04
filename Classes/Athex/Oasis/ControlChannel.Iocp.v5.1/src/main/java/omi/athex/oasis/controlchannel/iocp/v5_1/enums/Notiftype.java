package omi.athex.oasis.controlchannel.iocp.v5_1.enums;

import java.util.Optional;

/**
 * The notification type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Notiftype {

    /**
     * Systemic
     */
    SYSTEMIC('S', "Systemic"),

    /**
     * Transaction
     */
    TRANSACTION('T', "Transaction");

    private final char wire;

    private final String description;

    Notiftype(char wire, String description) {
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
    public static Optional<Notiftype> fromWire(char wire) {
        return switch (wire) {
            case 'S' -> Optional.of(SYSTEMIC);
            case 'T' -> Optional.of(TRANSACTION);
            default -> Optional.empty();
        };
    }
}
