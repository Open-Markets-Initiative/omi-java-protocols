package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums;

/**
 * Used to specify the designated away venue
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExDestination {

    /**
     * Nyse Arca
     */
    NYSE_ARCA('A'),

    /**
     * Nasdaq Ise
     */
    NASDAQ_ISE('E'),

    /**
     * Miax
     */
    MIAX('F'),

    /**
     * Miax Pearl
     */
    MIAX_PEARL('P'),

    /**
     * Miax Emerald
     */
    MIAX_EMERALD('D'),

    /**
     * Edgx Options
     */
    EDGX_OPTIONS('G'),

    /**
     * C 2
     */
    C2('H'),

    /**
     * Iex Options
     */
    IEX_OPTIONS('I'),

    /**
     * Mx 2 Options
     */
    MX_2_OPTIONS('J'),

    /**
     * Box
     */
    BOX('K'),

    /**
     * Memx
     */
    MEMX('M'),

    /**
     * Nasdaq
     */
    NASDAQ('N'),

    /**
     * Nasdaq Texas
     */
    NASDAQ_TEXAS('S'),

    /**
     * Nyse American
     */
    NYSE_AMERICAN('U'),

    /**
     * Cboe Options C 1
     */
    CBOE_OPTIONS_C1('W'),

    /**
     * Nasdaq Phlx
     */
    NASDAQ_PHLX('X'),

    /**
     * Bzx Options
     */
    BZX_OPTIONS('Z'),

    /**
     * Nasdaq Gemx
     */
    NASDAQ_GEMX('g'),

    /**
     * Nasdaq Mrx
     */
    NASDAQ_MRX('m'),

    /**
     * Miax Sapphire
     */
    MIAX_SAPPHIRE('w');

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
