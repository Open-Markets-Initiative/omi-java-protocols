package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.enums;

/**
 * Primary listing exchange code for the security.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PrimaryMarketCode {

    /**
     * Nyse American
     */
    NYSE_AMERICAN('A'),

    /**
     * Nasdaq Texas
     */
    NASDAQ_TEXAS('B'),

    /**
     * Nyse National
     */
    NYSE_NATIONAL('C'),

    /**
     * Texas Stock Exchange
     */
    TEXAS_STOCK_EXCHANGE('F'),

    /**
     * 24 X Exchange
     */
    N2_4X_EXCHANGE('G'),

    /**
     * Miax Pearl Equities
     */
    MIAX_PEARL_EQUITIES('H'),

    /**
     * Nasdaq Ise
     */
    NASDAQ_ISE('I'),

    /**
     * Cboe Edga Exchange
     */
    CBOE_EDGA_EXCHANGE('J'),

    /**
     * Cboe Edgx Exchange
     */
    CBOE_EDGX_EXCHANGE('K'),

    /**
     * Long Term Stock Exchange
     */
    LONG_TERM_STOCK_EXCHANGE('L'),

    /**
     * Nyse Texas
     */
    NYSE_TEXAS('M'),

    /**
     * New York Stock Exchange
     */
    NEW_YORK_STOCK_EXCHANGE('N'),

    /**
     * Nyse Arca
     */
    NYSE_ARCA('P'),

    /**
     * Nasdaq
     */
    NASDAQ('Q'),

    /**
     * Members Exchange
     */
    MEMBERS_EXCHANGE('U'),

    /**
     * Investors Exchange
     */
    INVESTORS_EXCHANGE('V'),

    /**
     * Cboe Stock Exchange
     */
    CBOE_STOCK_EXCHANGE('W'),

    /**
     * Nasdaq Phlx
     */
    NASDAQ_PHLX('X'),

    /**
     * Cboe Byx Exchange
     */
    CBOE_BYX_EXCHANGE('Y'),

    /**
     * Cboe Bzx Exchange
     */
    CBOE_BZX_EXCHANGE('Z');

    private static final PrimaryMarketCode[] BY_WIRE = new PrimaryMarketCode[256];

    static {
        for (PrimaryMarketCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PrimaryMarketCode(char wire) {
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
    public static PrimaryMarketCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
