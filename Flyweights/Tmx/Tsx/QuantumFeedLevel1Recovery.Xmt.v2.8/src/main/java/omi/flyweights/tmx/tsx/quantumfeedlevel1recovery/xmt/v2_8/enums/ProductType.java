package omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.enums;

/**
 * The Product Type For A Symbol
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ProductType {

    /**
     * Debenture
     */
    DEBENTURE('B'),

    /**
     * Equity
     */
    EQUITY('E'),

    /**
     * Mutual Fund
     */
    MUTUAL_FUND('M'),

    /**
     * Etf
     */
    ETF('F'),

    /**
     * Us Equity
     */
    US_EQUITY('U'),

    /**
     * Bond
     */
    BOND('O');

    private static final ProductType[] BY_WIRE = new ProductType[256];

    static {
        for (ProductType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ProductType(char wire) {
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
    public static ProductType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
