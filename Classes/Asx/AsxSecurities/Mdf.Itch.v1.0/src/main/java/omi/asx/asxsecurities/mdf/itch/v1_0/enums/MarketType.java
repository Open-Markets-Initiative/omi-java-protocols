package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * Market type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketType {

    /**
     * Stock
     */
    STOCK((short) 1, "Stock"),

    /**
     * Fixed Income
     */
    FIXED_INCOME((short) 2, "Fixed Income"),

    /**
     * Currency
     */
    CURRENCY((short) 3, "Currency"),

    /**
     * Power/Energy
     */
    POWER_ENERGY((short) 4, "Power/Energy"),

    /**
     * Commodity
     */
    COMMODITY((short) 5, "Commodity"),

    /**
     * Payment
     */
    PAYMENT((short) 6, "Payment"),

    /**
     * Index
     */
    INDEX((short) 7, "Index"),

    /**
     * General
     */
    GENERAL((short) 8, "General");

    private final short wire;

    private final String description;

    MarketType(short wire, String description) {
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
    public static Optional<MarketType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(STOCK);
            case 2 -> Optional.of(FIXED_INCOME);
            case 3 -> Optional.of(CURRENCY);
            case 4 -> Optional.of(POWER_ENERGY);
            case 5 -> Optional.of(COMMODITY);
            case 6 -> Optional.of(PAYMENT);
            case 7 -> Optional.of(INDEX);
            case 8 -> Optional.of(GENERAL);
            default -> Optional.empty();
        };
    }
}
