package omi.nasdaq.uqdf.output.utp.v4_1_a.enums;

import java.util.Optional;

/**
 * New Issue Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NewIssueIndicator {

    /**
     * Not An Ipo
     */
    NOT_AN_IPO('0', "Not An Ipo"),

    /**
     * Initial Public Offering Ipo
     */
    INITIAL_PUBLIC_OFFERING_IPO('1', "Initial Public Offering Ipo"),

    /**
     * Reserved
     */
    RESERVED('2', "Reserved");

    private final char wire;

    private final String description;

    NewIssueIndicator(char wire, String description) {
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
    public static Optional<NewIssueIndicator> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NOT_AN_IPO);
            case '1' -> Optional.of(INITIAL_PUBLIC_OFFERING_IPO);
            case '2' -> Optional.of(RESERVED);
            default -> Optional.empty();
        };
    }
}
