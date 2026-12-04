package omi.miax.miaxoptions.mpf.mach.v1_1.enums;

import java.util.Optional;

/**
 * Indicates if this Synthetic Future symbol is going to get price updates on MIAX in the current session
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SymbolStatus {

    /**
     * Active Future
     */
    ACTIVE_FUTURE('A', "Active Future"),

    /**
     * Inactive Future
     */
    INACTIVE_FUTURE('I', "Inactive Future");

    private final char wire;

    private final String description;

    SymbolStatus(char wire, String description) {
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
    public static Optional<SymbolStatus> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ACTIVE_FUTURE);
            case 'I' -> Optional.of(INACTIVE_FUTURE);
            default -> Optional.empty();
        };
    }
}
