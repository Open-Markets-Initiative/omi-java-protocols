package omi.hkex.hkexderivatives.fulltickretrans.omd.v1_49.enums;

import java.util.Optional;

/**
 * Type of the underlying
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UnderlyingType {

    /**
     * Stock
     */
    STOCK((short) 1, "Stock"),

    /**
     * Currency
     */
    CURRENCY((short) 2, "Currency"),

    /**
     * Interest Rate
     */
    INTEREST_RATE((short) 3, "Interest Rate"),

    /**
     * Energy
     */
    ENERGY((short) 4, "Energy"),

    /**
     * Soft And Agrics
     */
    SOFT_AND_AGRICS((short) 5, "Soft And Agrics"),

    /**
     * Metal
     */
    METAL((short) 6, "Metal"),

    /**
     * Stock Index
     */
    STOCK_INDEX((short) 7, "Stock Index"),

    /**
     * Currency Index
     */
    CURRENCY_INDEX((short) 8, "Currency Index"),

    /**
     * Interest Rate Index
     */
    INTEREST_RATE_INDEX((short) 9, "Interest Rate Index"),

    /**
     * Energy Index
     */
    ENERGY_INDEX((short) 10, "Energy Index"),

    /**
     * Softs And Agrics Index
     */
    SOFTS_AND_AGRICS_INDEX((short) 11, "Softs And Agrics Index"),

    /**
     * Metal Index
     */
    METAL_INDEX((short) 12, "Metal Index");

    private final short wire;

    private final String description;

    UnderlyingType(short wire, String description) {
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
    public static Optional<UnderlyingType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(STOCK);
            case 2 -> Optional.of(CURRENCY);
            case 3 -> Optional.of(INTEREST_RATE);
            case 4 -> Optional.of(ENERGY);
            case 5 -> Optional.of(SOFT_AND_AGRICS);
            case 6 -> Optional.of(METAL);
            case 7 -> Optional.of(STOCK_INDEX);
            case 8 -> Optional.of(CURRENCY_INDEX);
            case 9 -> Optional.of(INTEREST_RATE_INDEX);
            case 10 -> Optional.of(ENERGY_INDEX);
            case 11 -> Optional.of(SOFTS_AND_AGRICS_INDEX);
            case 12 -> Optional.of(METAL_INDEX);
            default -> Optional.empty();
        };
    }
}
