package omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums;

/**
 * The financial product code associated with the instrument ID. Refer to Appendix A for allowable values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinancialProductType {

    /**
     * Not Specified
     */
    NOT_SPECIFIED(' '),

    /**
     * Index
     */
    INDEX('I'),

    /**
     * Exchange Traded Fund (ETF)
     */
    EXCHANGE_TRADED_FUND('E'),

    /**
     * Exchange Traded Note (ETN)
     */
    EXCHANGE_TRADED_NOTE('N'),

    /**
     * Exchange Traded Managed Fund (ETMF)
     */
    EXCHANGE_TRADED_MANAGED_FUND('F'),

    /**
     * Settlement
     */
    SETTLEMENT('S'),

    /**
     * Spot
     */
    SPOT('P'),

    /**
     * Subordinated product
     */
    SUBORDINATED_PRODUCT('L'),

    /**
     * World Currency
     */
    WORLD_CURRENCY('W'),

    /**
     * Alpha Index
     */
    ALPHA_INDEX('A');

    private static final FinancialProductType[] BY_WIRE = new FinancialProductType[256];

    static {
        for (FinancialProductType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FinancialProductType(char wire) {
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
    public static FinancialProductType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
