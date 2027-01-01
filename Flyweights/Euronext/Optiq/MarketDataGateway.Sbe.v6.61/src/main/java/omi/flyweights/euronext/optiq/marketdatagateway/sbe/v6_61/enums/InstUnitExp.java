package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_61.enums;

/**
 * instUnitExp
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstUnitExp {

    /**
     * Units
     */
    UNITS((short) 1),

    /**
     * Percentage_of_Nominal_Excluding_Accrued_Interest_Clean
     */
    PERCENTAGE_OF_NOMINAL_EXCLUDING_ACCRUED_INTEREST_CLEAN((short) 2),

    /**
     * Basis_Points
     */
    BASIS_POINTS((short) 3),

    /**
     * Percentage_Mixed
     */
    PERCENTAGE_MIXED((short) 4),

    /**
     * Percentage_of_Nominal_Including_Accrued_Interest_Dirty
     */
    PERCENTAGE_OF_NOMINAL_INCLUDING_ACCRUED_INTEREST_DIRTY((short) 5),

    /**
     * Percentage_of_Par_Value
     */
    PERCENTAGE_OF_PAR_VALUE((short) 6),

    /**
     * Yield
     */
    YIELD((short) 7),

    /**
     * Kilograms
     */
    KILOGRAMS((short) 8),

    /**
     * Ounces
     */
    OUNCES((short) 9),

    /**
     * instUnitExp
     */
    NO_VALUE((short) 255);

    private static final InstUnitExp[] BY_WIRE = new InstUnitExp[256];

    static {
        for (InstUnitExp value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    InstUnitExp(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static InstUnitExp get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
