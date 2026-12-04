package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * Unit in which the security is quoted
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TypeOfUnitExp {

    /**
     * In Units
     */
    IN_UNITS((short) 1, "In Units"),

    /**
     * As A Of Nominal
     */
    AS_A_OF_NOMINAL((short) 2, "As A Of Nominal"),

    /**
     * As A Of Nominal Including Accrued Interest
     */
    AS_A_OF_NOMINAL_INCLUDING_ACCRUED_INTEREST((short) 3, "As A Of Nominal Including Accrued Interest"),

    /**
     * In Kilograms
     */
    IN_KILOGRAMS((short) 8, "In Kilograms"),

    /**
     * In Ounces
     */
    IN_OUNCES((short) 9, "In Ounces");

    private final short wire;

    private final String description;

    TypeOfUnitExp(short wire, String description) {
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
    public static Optional<TypeOfUnitExp> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(IN_UNITS);
            case 2 -> Optional.of(AS_A_OF_NOMINAL);
            case 3 -> Optional.of(AS_A_OF_NOMINAL_INCLUDING_ACCRUED_INTEREST);
            case 8 -> Optional.of(IN_KILOGRAMS);
            case 9 -> Optional.of(IN_OUNCES);
            default -> Optional.empty();
        };
    }
}
