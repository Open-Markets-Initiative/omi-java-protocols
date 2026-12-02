package omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_57.enums;

/**
 * Defines the ExDestination values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExDestination {

    /**
     * NYSE American
     */
    NYSE_AMERICAN('A'),

    /**
     * Nasdaq Texas
     */
    NASDAQ_TEXAS('B'),

    /**
     * NYSE National
     */
    NYSE_NATIONAL('C'),

    /**
     * Texas Stock Exchange
     */
    TEXAS_STOCK_EXCHANGE('F'),

    /**
     * 24X National Exchange
     */
    N2_4X_NATIONAL_EXCHANGE('G'),

    /**
     * MIAX Pearl
     */
    MIAX_PEARL('H'),

    /**
     * Investors Exchange
     */
    INVESTORS_EXCHANGE('I'),

    /**
     * EDGA
     */
    EDGA('J'),

    /**
     * EDGX
     */
    EDGX('K'),

    /**
     * Long Term Stock Exchange
     */
    LONG_TERM_STOCK_EXCHANGE('L'),

    /**
     * NYSE Texas
     */
    NYSE_TEXAS('M'),

    /**
     * NYSE
     */
    NYSE('N'),

    /**
     * NYSE Arca
     */
    NYSE_ARCA('P'),

    /**
     * Nasdaq
     */
    NASDAQ('Q'),

    /**
     * Intelligent Cross (pending approval)
     */
    INTELLIGENT_CROSS('T'),

    /**
     * MEMX
     */
    MEMX('U'),

    /**
     * Nasdaq PSX
     */
    NASDAQ_PSX('X'),

    /**
     * BYX1
     */
    BYX_1('Y'),

    /**
     * BZX1 1Post to Away option available for ROUT and ROUX only. 2Post to EDGX (for ROUT, ROUX, ROUZ, RDOT).
     */
    BZX_1('Z');

    private static final ExDestination[] BY_WIRE = new ExDestination[256];

    static {
        for (ExDestination value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExDestination(char wire) {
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
    public static ExDestination get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
