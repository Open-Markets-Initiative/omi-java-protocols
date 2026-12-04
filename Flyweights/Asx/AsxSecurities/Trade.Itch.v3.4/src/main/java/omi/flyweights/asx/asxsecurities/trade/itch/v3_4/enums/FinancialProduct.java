package omi.flyweights.asx.asxsecurities.trade.itch.v3_4.enums;

/**
 * Financial Product value
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum FinancialProduct {

    /**
     * Option
     */
    OPTION((short) 1),

    /**
     * Future
     */
    FUTURE((short) 3),

    /**
     * Cash
     */
    CASH((short) 5),

    /**
     * Standard combination
     */
    STANDARD_COMBINATION((short) 11);

    private static final FinancialProduct[] BY_WIRE = new FinancialProduct[256];

    static {
        for (FinancialProduct value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    FinancialProduct(short wire) {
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
    public static FinancialProduct get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
