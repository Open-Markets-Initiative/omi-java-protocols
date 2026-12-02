package omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_14.enums;

/**
 * Used to specify the designated away venue for RoutStrategy = DIRC and for RoutingInst = A (Post to Away)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExDestination {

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
     * 24 X
     */
    N2_4X('G'),

    /**
     * Miax Pearl
     */
    MIAX_PEARL('H'),

    /**
     * Investors Exchange
     */
    INVESTORS_EXCHANGE('I'),

    /**
     * Edga
     */
    EDGA('J'),

    /**
     * Edgx
     */
    EDGX('K'),

    /**
     * Long Term Stock Exchange
     */
    LONG_TERM_STOCK_EXCHANGE('L'),

    /**
     * Nyse Texas
     */
    NYSE_TEXAS('M'),

    /**
     * Nyse
     */
    NYSE('N'),

    /**
     * Nyse Arca
     */
    NYSE_ARCA('P'),

    /**
     * Nasdaq
     */
    NASDAQ('Q'),

    /**
     * Intelligent Cross Pending Approval
     */
    INTELLIGENT_CROSS_PENDING_APPROVAL('T'),

    /**
     * Memx
     */
    MEMX('U'),

    /**
     * Nasdaq Psx
     */
    NASDAQ_PSX('X'),

    /**
     * Byx
     */
    BYX('Y'),

    /**
     * Bzx
     */
    BZX('Z');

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
