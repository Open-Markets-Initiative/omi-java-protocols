package omi.miax.miaxoptions.expressinterface.mei.v2_10_a.enums;

import java.util.Optional;

/**
 * Indicates if this symbol is tradable on MIAX in the current session
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ActiveOnMiax {

    /**
     * Active Tradable On Miax
     */
    ACTIVE_TRADABLE_ON_MIAX('A', "Active Tradable On Miax"),

    /**
     * Inactive Not Tradable On Miax
     */
    INACTIVE_NOT_TRADABLE_ON_MIAX('I', "Inactive Not Tradable On Miax");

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
            case 'A' -> Optional.of(ACTIVE_TRADABLE_ON_MIAX);
            case 'I' -> Optional.of(INACTIVE_NOT_TRADABLE_ON_MIAX);
            default -> Optional.empty();
        };
    }
}
