package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * Tax deduction code to which the security belongs
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TaxCode {

    /**
     * Not Eligible To Pea
     */
    NOT_ELIGIBLE_TO_PEA((short) 0, "Not Eligible To Pea"),

    /**
     * Eligible To Pea
     */
    ELIGIBLE_TO_PEA((short) 3, "Eligible To Pea"),

    /**
     * Not Provided
     */
    NOT_PROVIDED((short) 9, "Not Provided");

    private final short wire;

    private final String description;

    TaxCode(short wire, String description) {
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
    public static Optional<TaxCode> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_ELIGIBLE_TO_PEA);
            case 3 -> Optional.of(ELIGIBLE_TO_PEA);
            case 9 -> Optional.of(NOT_PROVIDED);
            default -> Optional.empty();
        };
    }
}
