package omi.nasdaq.nasdaqcanada.basic.itch.v1_6.enums;

import java.util.Optional;

/**
 * Used for Trade Attribute Information
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SaleConditionModifierLevel {

    /**
     * Regular Trade
     */
    REGULAR_TRADE(' ', "Regular Trade"),

    /**
     * Bypass (Crosses Only)
     */
    BYPASS('B', "Bypass (Crosses Only)"),

    /**
     * M-ELO
     */
    M_ELO('L', "M-ELO"),

    /**
     * CXD Pure Stream
     */
    CXD_PURE_STREAM('P', "CXD Pure Stream");

    private final char wire;

    private final String description;

    SaleConditionModifierLevel(char wire, String description) {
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
    public static Optional<SaleConditionModifierLevel> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(REGULAR_TRADE);
            case 'B' -> Optional.of(BYPASS);
            case 'L' -> Optional.of(M_ELO);
            case 'P' -> Optional.of(CXD_PURE_STREAM);
            default -> Optional.empty();
        };
    }
}
