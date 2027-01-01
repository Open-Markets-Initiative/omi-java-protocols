package omi.cboe.edgxoptions.binaryorderentry.boe3.v1_1_32.enums;

import java.util.Optional;

/**
 * 2nd character (C1, C2, and EDGX only for simple instruments)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RoutingModifier {

    /**
     * Do Not Expose order via Step-Up Mechanism (SUM), or via Complex Options Auction (COA) for complex instruments
     */
    DO_NOT_EXPOSE_ORDER('L', "Do Not Expose order via Step-Up Mechanism (SUM), or via Complex Options Auction (COA) for complex instruments"),

    /**
     * Expose order via Step Up Mechanism (SUM), or via Complex Options Auction (COA) for complex instruments
     */
    EXPOSE_ORDER('S', "Expose order via Step Up Mechanism (SUM), or via Complex Options Auction (COA) for complex instruments");

    private final char wire;

    private final String description;

    RoutingModifier(char wire, String description) {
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
    public static Optional<RoutingModifier> fromWire(char wire) {
        return switch (wire) {
            case 'L' -> Optional.of(DO_NOT_EXPOSE_ORDER);
            case 'S' -> Optional.of(EXPOSE_ORDER);
            default -> Optional.empty();
        };
    }
}
