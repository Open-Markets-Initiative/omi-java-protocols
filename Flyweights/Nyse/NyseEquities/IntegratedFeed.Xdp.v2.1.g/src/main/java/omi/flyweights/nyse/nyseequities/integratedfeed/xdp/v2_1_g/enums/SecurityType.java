package omi.flyweights.nyse.nyseequities.integratedfeed.xdp.v2_1_g.enums;

/**
 * Type of Security used by Arca, National and American
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityType {

    /**
     * COMMON STOCK
     */
    COMMON_STOCK('A'),

    /**
     * PREFERRED STOCK
     */
    PREFERRED_STOCK('B'),

    /**
     * WARRANT
     */
    WARRANT('C'),

    /**
     * RIGHT
     */
    RIGHT('D'),

    /**
     * CORPORATE BOND
     */
    CORPORATE_BOND('E'),

    /**
     * TREASURY BOND
     */
    TREASURY_BOND('F'),

    /**
     * STRUCTURED PRODUCT
     */
    STRUCTURED_PRODUCT('G'),

    /**
     * ADR COMMON
     */
    ADR_COMMON('H'),

    /**
     * ADR PREFERRED
     */
    ADR_PREFERRED('I'),

    /**
     * ADR WARRANTS
     */
    ADR_WARRANTS('J'),

    /**
     * ADR RIGHTS
     */
    ADR_RIGHTS('K'),

    /**
     * ADR CORPORATE BOND
     */
    ADR_CORPORATE_BOND('L'),

    /**
     * NY REGISTERED SHARE
     */
    NY_REGISTERED_SHARE('M'),

    /**
     * GLOBAL REGISTERED SHARE
     */
    GLOBAL_REGISTERED_SHARE('N'),

    /**
     * INDEX
     */
    INDEX('O'),

    /**
     * FUND
     */
    FUND('P'),

    /**
     * BASKET
     */
    BASKET('Q'),

    /**
     * UNIT
     */
    UNIT('R'),

    /**
     * LIQUIDATING TRUST
     */
    LIQUIDATING_TRUST('S'),

    /**
     * UNKNOWN
     */
    UNKNOWN('U');

    private static final SecurityType[] BY_WIRE = new SecurityType[256];

    static {
        for (SecurityType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecurityType(char wire) {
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
    public static SecurityType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
