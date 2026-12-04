package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * Price unit
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceUnit {

    /**
     * Yield
     */
    YIELD((short) 1, "Yield"),

    /**
     * Price
     */
    PRICE((short) 2, "Price"),

    /**
     * Points
     */
    POINTS((short) 3, "Points"),

    /**
     * Yield difference
     */
    YIELD_DIFFERENCE((short) 4, "Yield difference"),

    /**
     * IMM Index
     */
    IMM_INDEX((short) 5, "IMM Index"),

    /**
     * Basis points
     */
    BASIS_POINTS((short) 6, "Basis points"),

    /**
     * Inverted yield
     */
    INVERTED_YIELD((short) 7, "Inverted yield"),

    /**
     * Percentage of Nominal
     */
    PERCENTAGE_OF_NOMINAL((short) 8, "Percentage of Nominal"),

    /**
     * Dirty Price
     */
    DIRTY_PRICE((short) 9, "Dirty Price");

    private final short wire;

    private final String description;

    PriceUnit(short wire, String description) {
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
    public static Optional<PriceUnit> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(YIELD);
            case 2 -> Optional.of(PRICE);
            case 3 -> Optional.of(POINTS);
            case 4 -> Optional.of(YIELD_DIFFERENCE);
            case 5 -> Optional.of(IMM_INDEX);
            case 6 -> Optional.of(BASIS_POINTS);
            case 7 -> Optional.of(INVERTED_YIELD);
            case 8 -> Optional.of(PERCENTAGE_OF_NOMINAL);
            case 9 -> Optional.of(DIRTY_PRICE);
            default -> Optional.empty();
        };
    }
}
