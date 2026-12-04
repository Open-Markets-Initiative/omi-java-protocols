package omi.omi.sbe.example.sbe.v1.enums;

import java.util.Optional;

/**
 * boosterEnabled
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BoosterEnabled {

    /**
     * False value representation.
     */
    F((short) 0, "False value representation."),

    /**
     * True value representation.
     */
    T((short) 1, "True value representation."),

    /**
     * Unset value representation.
     */
    U((short) 2, "Unset value representation.");

    private final short wire;

    private final String description;

    BoosterEnabled(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<BoosterEnabled> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(F);
            case 1 -> Optional.of(T);
            case 2 -> Optional.of(U);
            default -> Optional.empty();
        };
    }
}
