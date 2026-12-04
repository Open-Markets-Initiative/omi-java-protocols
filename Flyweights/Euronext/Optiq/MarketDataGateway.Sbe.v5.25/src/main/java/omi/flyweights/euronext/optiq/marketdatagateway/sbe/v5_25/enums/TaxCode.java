package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.enums;

/**
 * taxCode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TaxCode {

    /**
     * Not_eligible_to_PEA___The_stock_has_never_been_a_Monory_stock
     */
    NOTELIGIBLETO_PEA_THESTOCKHASNEVERBEENA_MONORYSTOCK((short) 0),

    /**
     * Eligible_to_PEA
     */
    ELIGIBLETO_PEA((short) 3),

    /**
     * Not_provided
     */
    NOTPROVIDED((short) 9),

    /**
     * taxCode
     */
    NO_VALUE((short) 255);

    private static final TaxCode[] BY_WIRE = new TaxCode[256];

    static {
        for (TaxCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TaxCode(short wire) {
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
    public static TaxCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
