package omi.flyweights.bmv.bmvmarketdata.product13.intra.v1_1.enums;

/**
 * See the table of Markets Catalog (only used when there is an official recess) on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Market {

    /**
     * Local
     */
    LOCAL('L'),

    /**
     * Global (Foreign Instruments)
     */
    GLOBAL('G'),

    /**
     * Local Debt
     */
    LOCAL_DEBT('D'),

    /**
     * Global Debt
     */
    GLOBAL_DEBT('F'),

    /**
     * Money
     */
    MONEY('E'),

    /**
     * Dollar option market (MA)
     */
    DOLLAR_OPTION_MARKET('M'),

    /**
     * Stock Market (MX)
     */
    STOCK_MARKET('X'),

    /**
     * FOREX and rates Market (DV)
     */
    FOREX_AND_RATES_MARKET('V'),

    /**
     * Fixed Income
     */
    FIXED_INCOME('J'),

    /**
     * Variable Income
     */
    VARIABLE_INCOME('B'),

    /**
     * Metals
     */
    METALS('T'),

    /**
     * Mutual Funds
     */
    MUTUAL_FUNDS('I'),

    /**
     * Warrants
     */
    WARRANTS('W'),

    /**
     * Empty/Blank
     */
    ALL_MARKETS(' ');

    private static final Market[] BY_WIRE = new Market[256];

    static {
        for (Market value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Market(char wire) {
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
    public static Market get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
