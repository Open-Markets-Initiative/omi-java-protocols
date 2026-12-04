package omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.enums;

import java.util.Optional;

/**
 * A indicator of the type of the Class
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum KeyType {

    /**
     * Instrument Class
     */
    INSTRUMENT_CLASS('0', "Instrument Class"),

    /**
     * Combo Class
     */
    COMBO_CLASS('1', "Combo Class");

    private final char wire;

    private final String description;

    KeyType(char wire, String description) {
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
    public static Optional<KeyType> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(INSTRUMENT_CLASS);
            case '1' -> Optional.of(COMBO_CLASS);
            default -> Optional.empty();
        };
    }
}
