package omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_h.enums;

/**
 * Type of Security used by Pillar-powered markets.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityType {

    /**
     * American Depositary Receipts
     */
    AMERICAN_DEPOSITARY_RECEIPTS('A'),

    /**
     * Common Stock
     */
    COMMON_STOCK('C'),

    /**
     * Debentures
     */
    DEBENTURES('D'),

    /**
     * Exchange Traded Funds
     */
    EXCHANGE_TRADED_FUNDS('E'),

    /**
     * Foreign
     */
    FOREIGN('F'),

    /**
     * American Depositary Shares
     */
    AMERICAN_DEPOSITARY_SHARES('H'),

    /**
     * Units
     */
    UNITS('I'),

    /**
     * Index Linked Notes
     */
    INDEX_LINKED_NOTES('L'),

    /**
     * Other Blank
     */
    OTHER_BLANK('M'),

    /**
     * Ordinary Shares
     */
    ORDINARY_SHARES('O'),

    /**
     * Preferred Stock
     */
    PREFERRED_STOCK('P'),

    /**
     * Rights
     */
    RIGHTS('R'),

    /**
     * Shares Of Beneficial Interest
     */
    SHARES_OF_BENEFICIAL_INTEREST('S'),

    /**
     * Test
     */
    TEST('T'),

    /**
     * Closed End Fund
     */
    CLOSED_END_FUND('U'),

    /**
     * Warrants
     */
    WARRANTS('W');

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
