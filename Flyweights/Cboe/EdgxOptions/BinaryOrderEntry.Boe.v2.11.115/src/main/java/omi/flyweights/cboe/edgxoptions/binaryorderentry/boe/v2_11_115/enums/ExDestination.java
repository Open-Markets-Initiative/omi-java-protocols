package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Defines the ExDestination values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExDestination {

    /**
     * NYSE ARCA
     */
    NYSE_ARCA('A'),

    /**
     * Nasdaq ISE
     */
    NASDAQ_ISE('E'),

    /**
     * MIAX
     */
    MIAX('F'),

    /**
     * MIAX PEARL
     */
    MIAX_PEARL('P'),

    /**
     * MIAX Emerald
     */
    MIAX_EMERALD('D'),

    /**
     * EDGX Options
     */
    EDGX_OPTIONS('G'),

    /**
     * C2
     */
    C2('H'),

    /**
     * IEX Options
     */
    IEX_OPTIONS('I'),

    /**
     * MX2 Options
     */
    MX_2_OPTIONS('J'),

    /**
     * BOX
     */
    BOX('K'),

    /**
     * MEMX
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
     * NYSE AMERICAN
     */
    NYSE_AMERICAN('U'),

    /**
     * Cboe Options (C1)
     */
    CBOE_OPTIONS('W'),

    /**
     * Nasdaq PHLX
     */
    NASDAQ_PHLX('X'),

    /**
     * BZX Options
     */
    BZX_OPTIONS('Z'),

    /**
     * Nasdaq GEMX
     */
    NASDAQ_GEMX('g'),

    /**
     * Nasdaq MRX
     */
    NASDAQ_MRX('m'),

    /**
     * MIAX Sapphire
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
