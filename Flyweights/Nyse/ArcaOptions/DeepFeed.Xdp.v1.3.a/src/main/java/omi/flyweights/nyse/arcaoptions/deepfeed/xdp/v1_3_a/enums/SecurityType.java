package omi.flyweights.nyse.arcaoptions.deepfeed.xdp.v1_3_a.enums;

/**
 * Type of Security
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityType {

    /**
     * ADR
     */
    ADR('A'),

    /**
     * COMMON STOCK
     */
    COMMON_STOCK('C'),

    /**
     * DEBENTURES
     */
    DEBENTURES('D'),

    /**
     * ETF
     */
    ETF('E'),

    /**
     * FOREIGN
     */
    FOREIGN('F'),

    /**
     * AMERICAN DEPOSITORY SHARES
     */
    AMERICAN_DEPOSITORY_SHARES('H'),

    /**
     * UNITS
     */
    UNITS('I'),

    /**
     * MISC/LIQUID TRUST
     */
    MISCLIQUID_TRUST('M'),

    /**
     * ORDINARY SHARES
     */
    ORDINARY_SHARES('O'),

    /**
     * PREFERRED STOCK
     */
    PREFERRED_STOCK('P'),

    /**
     * RIGHTS
     */
    RIGHTS('R'),

    /**
     * SHARES OF BENEFICIARY INTEREST
     */
    SHARES_OF_BENEFICIARY_INTEREST('S'),

    /**
     * TEST
     */
    TEST('T'),

    /**
     * UNITS
     */
    CLOSED_END_FUND('U'),

    /**
     * WARRANT
     */
    WARRANT('W'),

    /**
     * INDEX
     */
    INDEX('X');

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
