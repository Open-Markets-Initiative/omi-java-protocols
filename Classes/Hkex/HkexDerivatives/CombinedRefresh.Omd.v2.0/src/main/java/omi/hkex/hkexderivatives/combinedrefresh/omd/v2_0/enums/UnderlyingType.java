package omi.hkex.hkexderivatives.combinedrefresh.omd.v2_0.enums;

import java.util.Optional;

/**
 * Type of the underlying
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnderlyingType {

    /**
     * Stock
     */
    STOCK('S', "Stock"),

    /**
     * Currency
     */
    CURRENCY('C', "Currency"),

    /**
     * Fixed Income
     */
    FIXED_INCOME('I', "Fixed Income"),

    /**
     * Energy Power
     */
    ENERGY_POWER('E', "Energy Power"),

    /**
     * Commodity
     */
    COMMODITY('A', "Commodity"),

    /**
     * Metal
     */
    METAL('M', "Metal");

    private final char wire;

    private final String description;

    UnderlyingType(char wire, String description) {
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
    public static Optional<UnderlyingType> fromWire(char wire) {
        return switch (wire) {
            case 'S' -> Optional.of(STOCK);
            case 'C' -> Optional.of(CURRENCY);
            case 'I' -> Optional.of(FIXED_INCOME);
            case 'E' -> Optional.of(ENERGY_POWER);
            case 'A' -> Optional.of(COMMODITY);
            case 'M' -> Optional.of(METAL);
            default -> Optional.empty();
        };
    }
}
