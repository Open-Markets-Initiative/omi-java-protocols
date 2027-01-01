package omi.koscom.mdcsrealtime.securitiesb.exture.v2_021.enums;

import java.util.Optional;

/**
 * A code to distinguish static VI or dynamic VI 1: Static VI 2: Dynamic VI 3: Static/Dynamic VI.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ViTypeCode {

    /**
     * Static Vi
     */
    STATIC_VI('1', "Static Vi"),

    /**
     * Dynamic Vi
     */
    DYNAMIC_VI('2', "Dynamic Vi"),

    /**
     * Static/Dynamic VI
     */
    STATIC_AND_DYNAMIC_VI('3', "Static/Dynamic VI");

    private final char wire;

    private final String description;

    ViTypeCode(char wire, String description) {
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
    public static Optional<ViTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(STATIC_VI);
            case '2' -> Optional.of(DYNAMIC_VI);
            case '3' -> Optional.of(STATIC_AND_DYNAMIC_VI);
            default -> Optional.empty();
        };
    }
}
