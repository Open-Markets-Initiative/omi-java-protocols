package omi.flyweights.asx.asxderivatives.t24.itch.v1_14.enums;

/**
 * Indicates the how to valuate a contract.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinancialType {

    /**
     * Commodity product
     */
    COMMODITY('C'),

    /**
     * CFD product
     */
    CFD('D'),

    /**
     * Equity product
     */
    EQUITY('E'),

    /**
     * Government Bond product
     */
    GOVERNMENT_BOND('X'),

    /**
     * Bank Bill product
     */
    BANK_BILL('B');

    private static final FinancialType[] BY_WIRE = new FinancialType[256];

    static {
        for (FinancialType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FinancialType(char wire) {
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
    public static FinancialType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
