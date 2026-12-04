package omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.enums;

import java.util.Optional;

/**
 * Indicates if this symbol is tradable on Sapphire in the current session
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ActiveOnSapphire {

    /**
     * Active (tradable) on Sapphire
     */
    ACTIVE('A', "Active (tradable) on Sapphire"),

    /**
     * Inactive (not tradable) on Sapphire
     */
    INACTIVE('I', "Inactive (not tradable) on Sapphire");

    private final char wire;

    private final String description;

    ActiveOnSapphire(char wire, String description) {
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
    public static Optional<ActiveOnSapphire> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ACTIVE);
            case 'I' -> Optional.of(INACTIVE);
            default -> Optional.empty();
        };
    }
}
