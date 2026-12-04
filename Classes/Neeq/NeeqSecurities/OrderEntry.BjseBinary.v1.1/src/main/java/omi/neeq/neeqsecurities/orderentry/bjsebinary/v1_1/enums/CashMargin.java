package omi.neeq.neeqsecurities.orderentry.bjsebinary.v1_1.enums;

import java.util.Optional;

/**
 * Credit flag
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CashMargin {

    /**
     * Cash
     */
    CASH('1', "Cash"),

    /**
     * Open
     */
    OPEN('2', "Open"),

    /**
     * Close
     */
    CLOSE('3', "Close");

    private final char wire;

    private final String description;

    CashMargin(char wire, String description) {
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
    public static Optional<CashMargin> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(CASH);
            case '2' -> Optional.of(OPEN);
            case '3' -> Optional.of(CLOSE);
            default -> Optional.empty();
        };
    }
}
