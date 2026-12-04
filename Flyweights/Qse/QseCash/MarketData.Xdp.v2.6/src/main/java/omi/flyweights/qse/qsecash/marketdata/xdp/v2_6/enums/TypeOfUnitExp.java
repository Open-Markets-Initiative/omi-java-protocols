package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * Unit in which the security is quoted
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TypeOfUnitExp {

    /**
     * In Units
     */
    IN_UNITS((short) 1),

    /**
     * As A Of Nominal
     */
    AS_A_OF_NOMINAL((short) 2),

    /**
     * As A Of Nominal Including Accrued Interest
     */
    AS_A_OF_NOMINAL_INCLUDING_ACCRUED_INTEREST((short) 3),

    /**
     * In Kilograms
     */
    IN_KILOGRAMS((short) 8),

    /**
     * In Ounces
     */
    IN_OUNCES((short) 9);

    private static final TypeOfUnitExp[] BY_WIRE = new TypeOfUnitExp[256];

    static {
        for (TypeOfUnitExp value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TypeOfUnitExp(short wire) {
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
    public static TypeOfUnitExp get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
