package omi.currenex.currenexforex.orderservice.cbp.v26.enums;

import java.util.Optional;

/**
 * Reason Code
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReasonCode {

    /**
     * Not Resendable
     */
    NOT_RESENDABLE('1', "Not Resendable"),

    /**
     * Not Available
     */
    NOT_AVAILABLE('2', "Not Available");

    private final char wire;

    private final String description;

    ReasonCode(char wire, String description) {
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
    public static Optional<ReasonCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(NOT_RESENDABLE);
            case '2' -> Optional.of(NOT_AVAILABLE);
            default -> Optional.empty();
        };
    }
}
