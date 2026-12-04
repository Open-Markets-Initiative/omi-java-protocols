package omi.currenex.currenexforex.orderservice.cbp.v26.enums;

import java.util.Optional;

/**
 * P=Replaced,C=Cancelled,R=Rejected
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Status {

    /**
     * Rejected
     */
    REJECTED('R', "Rejected"),

    /**
     * Replaced
     */
    REPLACED('P', "Replaced"),

    /**
     * Cancelled
     */
    CANCELLED('C', "Cancelled"),

    /**
     * Expired
     */
    EXPIRED('E', "Expired");

    private final char wire;

    private final String description;

    Status(char wire, String description) {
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
    public static Optional<Status> fromWire(char wire) {
        return switch (wire) {
            case 'R' -> Optional.of(REJECTED);
            case 'P' -> Optional.of(REPLACED);
            case 'C' -> Optional.of(CANCELLED);
            case 'E' -> Optional.of(EXPIRED);
            default -> Optional.empty();
        };
    }
}
