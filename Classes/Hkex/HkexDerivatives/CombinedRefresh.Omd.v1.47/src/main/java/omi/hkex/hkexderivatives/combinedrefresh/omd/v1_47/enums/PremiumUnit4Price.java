package omi.hkex.hkexderivatives.combinedrefresh.omd.v1_47.enums;

import java.util.Optional;

/**
 * The premium unit that describes the price unit in the order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PremiumUnit4Price {

    /**
     * Price
     */
    PRICE((short) 1, "Price"),

    /**
     * Yield
     */
    YIELD((short) 2, "Yield"),

    /**
     * Points
     */
    POINTS((short) 3, "Points"),

    /**
     * Yield Diff
     */
    YIELD_DIFF((short) 4, "Yield Diff"),

    /**
     * Imm Index
     */
    IMM_INDEX((short) 5, "Imm Index"),

    /**
     * Basis Points
     */
    BASIS_POINTS((short) 6, "Basis Points"),

    /**
     * Inverted Yield
     */
    INVERTED_YIELD((short) 7, "Inverted Yield"),

    /**
     * Percentage Of Nominal
     */
    PERCENTAGE_OF_NOMINAL((short) 8, "Percentage Of Nominal"),

    /**
     * Dirty Price
     */
    DIRTY_PRICE((short) 9, "Dirty Price");

    private final short wire;

    private final String description;

    PremiumUnit4Price(short wire, String description) {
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
    public static Optional<PremiumUnit4Price> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(PRICE);
            case 2 -> Optional.of(YIELD);
            case 3 -> Optional.of(POINTS);
            case 4 -> Optional.of(YIELD_DIFF);
            case 5 -> Optional.of(IMM_INDEX);
            case 6 -> Optional.of(BASIS_POINTS);
            case 7 -> Optional.of(INVERTED_YIELD);
            case 8 -> Optional.of(PERCENTAGE_OF_NOMINAL);
            case 9 -> Optional.of(DIRTY_PRICE);
            default -> Optional.empty();
        };
    }
}
