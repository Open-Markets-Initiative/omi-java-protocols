package omi.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

import java.util.Optional;

/**
 * Whether Control initiated the approval
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InitiatedByControl {

    /**
     * Initiated By Control
     */
    INITIATED_BY_CONTROL('Y', "Initiated By Control"),

    /**
     * Not Initiated By Control
     */
    NOT_INITIATED_BY_CONTROL('N', "Not Initiated By Control");

    private final char wire;

    private final String description;

    InitiatedByControl(char wire, String description) {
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
    public static Optional<InitiatedByControl> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(INITIATED_BY_CONTROL);
            case 'N' -> Optional.of(NOT_INITIATED_BY_CONTROL);
            default -> Optional.empty();
        };
    }
}
