package omi.miax.miaxoptions.complextopofmarket.mach.v1_3_b.enums;

import java.util.Optional;

/**
 * Indicates if this symbol is tradable on MIAX in the current session
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ActiveOnMiax {

    /**
     * Active (tradable) on MIAX
     */
    ACTIVE('A', "Active (tradable) on MIAX"),

    /**
     * Inactive (not tradable) on MIAX
     */
    INACTIVE('I', "Inactive (not tradable) on MIAX");

    private final char wire;

    private final String description;

    ActiveOnMiax(char wire, String description) {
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
    public static Optional<ActiveOnMiax> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ACTIVE);
            case 'I' -> Optional.of(INACTIVE);
            default -> Optional.empty();
        };
    }
}
