package omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_28.enums;

/**
 * Type of the underlying security
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnderlyingType {

    /**
     * American Depositary Receipt
     */
    ADR('A'),

    /**
     * Common stock
     */
    COMMON_STOCK('C'),

    /**
     * Debentures
     */
    DEBENTURES('D'),

    /**
     * Exchange traded fund
     */
    ETF('E'),

    /**
     * Foreign security
     */
    FOREIGN('F'),

    /**
     * American Depositary Shares
     */
    ADS('H'),

    /**
     * Units
     */
    UNITS('I'),

    /**
     * Miscellaneous others
     */
    MISCELLANEOUS('M'),

    /**
     * Index linked notes
     */
    INDEX_LINKED_NOTES('L'),

    /**
     * Bonds
     */
    BONDS('N'),

    /**
     * Ordinary shares
     */
    ORDINARY_SHARES('O'),

    /**
     * Preferred stock
     */
    PREFERRED_STOCK('P'),

    /**
     * Rights
     */
    RIGHTS('R'),

    /**
     * Beneficiary interest
     */
    BENEFICIARY_INTEREST('S'),

    /**
     * Structured notes
     */
    STRUCTURED_NOTES('T'),

    /**
     * Closed end fund
     */
    CLOSED_END_FUND('U'),

    /**
     * Warrant
     */
    WARRANT('W'),

    /**
     * Index
     */
    INDEX('X'),

    /**
     * Options
     */
    OPTIONS('Z');

    private static final UnderlyingType[] BY_WIRE = new UnderlyingType[256];

    static {
        for (UnderlyingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnderlyingType(char wire) {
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
    public static UnderlyingType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
