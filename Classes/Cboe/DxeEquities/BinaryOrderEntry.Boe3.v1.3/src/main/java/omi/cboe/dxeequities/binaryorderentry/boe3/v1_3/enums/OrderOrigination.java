package omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.enums;

import java.util.Optional;

/**
 * Whether DEA activity, as deemed by MiFID II, is involved in this order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderOrigination {

    /**
     * Non-DEA (default)
     */
    NON_DEA('0', "Non-DEA (default)"),

    /**
     * Indicates DEA activity (as deemed by MiFID II) is involved in this order
     */
    DEA('5', "Indicates DEA activity (as deemed by MiFID II) is involved in this order");

    private final char wire;

    private final String description;

    OrderOrigination(char wire, String description) {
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
    public static Optional<OrderOrigination> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NON_DEA);
            case '5' -> Optional.of(DEA);
            default -> Optional.empty();
        };
    }
}
