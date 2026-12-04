package omi.euronext.optiq.marketdatagateway.sbe.v5_29.enums;

import java.util.Optional;

/**
 * taxCode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TaxCode {

    /**
     * Not_eligible_to_PEA___The_stock_has_never_been_a_Monory_stock
     */
    NOTELIGIBLETO_PEA_THESTOCKHASNEVERBEENA_MONORYSTOCK((short) 0, "Not_eligible_to_PEA___The_stock_has_never_been_a_Monory_stock"),

    /**
     * Eligible_to_PEA
     */
    ELIGIBLETO_PEA((short) 3, "Eligible_to_PEA"),

    /**
     * Not_provided
     */
    NOTPROVIDED((short) 9, "Not_provided"),

    /**
     * taxCode
     */
    NO_VALUE((short) 255, "taxCode");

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
            case 0 -> Optional.of(NOTELIGIBLETO_PEA_THESTOCKHASNEVERBEENA_MONORYSTOCK);
            case 3 -> Optional.of(ELIGIBLETO_PEA);
            case 9 -> Optional.of(NOTPROVIDED);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
