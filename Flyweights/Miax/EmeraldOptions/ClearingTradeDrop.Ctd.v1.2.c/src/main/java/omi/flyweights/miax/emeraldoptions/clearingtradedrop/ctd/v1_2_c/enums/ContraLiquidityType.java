package omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums;

/**
 * Contra Liquidity Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraLiquidityType {

    /**
     * Order
     */
    ORDER('O'),

    /**
     * Quote
     */
    QUOTE('Q'),

    /**
     * E Quote
     */
    E_QUOTE('E'),

    /**
     * Complex Order
     */
    COMPLEX_ORDER('C'),

    /**
     * Complex E Quote
     */
    COMPLEX_E_QUOTE('D'),

    /**
     * ‘ ‘ (space) = N/A (Not Applicable, eg: Manual Trade)
     */
    NOT_APPLICABLE(' '),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*');

    private static final ContraLiquidityType[] BY_WIRE = new ContraLiquidityType[256];

    static {
        for (ContraLiquidityType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ContraLiquidityType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ContraLiquidityType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
