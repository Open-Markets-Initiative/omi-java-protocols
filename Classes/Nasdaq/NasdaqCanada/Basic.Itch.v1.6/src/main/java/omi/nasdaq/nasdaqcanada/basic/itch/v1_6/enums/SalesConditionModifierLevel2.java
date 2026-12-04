package omi.nasdaq.nasdaqcanada.basic.itch.v1_6.enums;

import java.util.Optional;

/**
 * Used for Cross Type Information
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SalesConditionModifierLevel2 {

    /**
     * Regular (Last Sale Condition Matrix)
     */
    REGULAR(' ', "Regular (Last Sale Condition Matrix)"),

    /**
     * Internal
     */
    INTERNAL('I', "Internal"),

    /**
     * Basis
     */
    BASIS('B', "Basis"),

    /**
     * Contingent
     */
    CONTINGENT('C', "Contingent"),

    /**
     * VWAP
     */
    VWAP('V', "VWAP"),

    /**
     * Intentional
     */
    INTENTIONAL('X', "Intentional"),

    /**
     * Derivative Related
     */
    DERIVATIVE_RELATED('D', "Derivative Related");

    private final char wire;

    private final String description;

    SalesConditionModifierLevel2(char wire, String description) {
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
    public static Optional<SalesConditionModifierLevel2> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(REGULAR);
            case 'I' -> Optional.of(INTERNAL);
            case 'B' -> Optional.of(BASIS);
            case 'C' -> Optional.of(CONTINGENT);
            case 'V' -> Optional.of(VWAP);
            case 'X' -> Optional.of(INTENTIONAL);
            case 'D' -> Optional.of(DERIVATIVE_RELATED);
            default -> Optional.empty();
        };
    }
}
