package omi.euronext.optiq.marketdatagateway.sbe.v6_65.enums;

import java.util.Optional;

/**
 * instUnitExp
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstUnitExp {

    /**
     * Units
     */
    UNITS((short) 1, "Units"),

    /**
     * Percentage_of_Nominal_Excluding_Accrued_Interest_Clean
     */
    PERCENTAGE_OF_NOMINAL_EXCLUDING_ACCRUED_INTEREST_CLEAN((short) 2, "Percentage_of_Nominal_Excluding_Accrued_Interest_Clean"),

    /**
     * Basis_Points
     */
    BASIS_POINTS((short) 3, "Basis_Points"),

    /**
     * Percentage_Mixed
     */
    PERCENTAGE_MIXED((short) 4, "Percentage_Mixed"),

    /**
     * Percentage_of_Nominal_Including_Accrued_Interest_Dirty
     */
    PERCENTAGE_OF_NOMINAL_INCLUDING_ACCRUED_INTEREST_DIRTY((short) 5, "Percentage_of_Nominal_Including_Accrued_Interest_Dirty"),

    /**
     * Percentage_of_Par_Value
     */
    PERCENTAGE_OF_PAR_VALUE((short) 6, "Percentage_of_Par_Value"),

    /**
     * Yield
     */
    YIELD((short) 7, "Yield"),

    /**
     * Kilograms
     */
    KILOGRAMS((short) 8, "Kilograms"),

    /**
     * Ounces
     */
    OUNCES((short) 9, "Ounces"),

    /**
     * instUnitExp
     */
    NO_VALUE((short) 255, "instUnitExp");

    private final short wire;

    private final String description;

    InstUnitExp(short wire, String description) {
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
    public static Optional<InstUnitExp> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(UNITS);
            case 2 -> Optional.of(PERCENTAGE_OF_NOMINAL_EXCLUDING_ACCRUED_INTEREST_CLEAN);
            case 3 -> Optional.of(BASIS_POINTS);
            case 4 -> Optional.of(PERCENTAGE_MIXED);
            case 5 -> Optional.of(PERCENTAGE_OF_NOMINAL_INCLUDING_ACCRUED_INTEREST_DIRTY);
            case 6 -> Optional.of(PERCENTAGE_OF_PAR_VALUE);
            case 7 -> Optional.of(YIELD);
            case 8 -> Optional.of(KILOGRAMS);
            case 9 -> Optional.of(OUNCES);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
