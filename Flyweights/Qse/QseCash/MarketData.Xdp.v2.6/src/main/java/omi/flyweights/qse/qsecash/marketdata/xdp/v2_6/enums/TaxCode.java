package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * Tax deduction code to which the security belongs
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TaxCode {

    /**
     * Not Eligible To Pea
     */
    NOT_ELIGIBLE_TO_PEA((short) 0),

    /**
     * Eligible To Pea
     */
    ELIGIBLE_TO_PEA((short) 3),

    /**
     * Not Provided
     */
    NOT_PROVIDED((short) 9);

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
