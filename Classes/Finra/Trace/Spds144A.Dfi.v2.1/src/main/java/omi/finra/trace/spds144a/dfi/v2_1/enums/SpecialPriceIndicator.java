package omi.finra.trace.spds144a.dfi.v2_1.enums;

import java.util.Optional;

/**
 * Indicates the existence of a special trade condition that impacted the execution price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpecialPriceIndicator {

    /**
     * Special Price Trade
     */
    SPECIAL_PRICE_TRADE('Y', "Special Price Trade"),

    /**
     * Not A Special Price Trade
     */
    NOT_A_SPECIAL_PRICE_TRADE(' ', "Not A Special Price Trade");

    private final char wire;

    private final String description;

    SpecialPriceIndicator(char wire, String description) {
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
    public static Optional<SpecialPriceIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'Y' -> Optional.of(SPECIAL_PRICE_TRADE);
            case ' ' -> Optional.of(NOT_A_SPECIAL_PRICE_TRADE);
            default -> Optional.empty();
        };
    }
}
