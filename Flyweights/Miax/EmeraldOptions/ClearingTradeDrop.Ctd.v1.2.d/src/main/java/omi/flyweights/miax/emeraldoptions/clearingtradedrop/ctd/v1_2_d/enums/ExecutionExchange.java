package omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_d.enums;

/**
 * Option leg: Market where a customer option order was traded after routing from Emerald
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecutionExchange {

    /**
     * Nyse Amex
     */
    NYSE_AMEX('A'),

    /**
     * Nyse Arca
     */
    NYSE_ARCA('N'),

    /**
     * Box
     */
    BOX('B'),

    /**
     * Cboe
     */
    CBOE('C'),

    /**
     * C2 (from CBOE)
     */
    C2('W'),

    /**
     * Ise
     */
    ISE('I'),

    /**
     * Ise Gemini
     */
    ISE_GEMINI('H'),

    /**
     * Ise Mercury
     */
    ISE_MERCURY('J'),

    /**
     * Nasdaq Omx Options Market
     */
    NASDAQ_OMX_OPTIONS_MARKET('Q'),

    /**
     * Nasdaq Omx Phlx Options Market
     */
    NASDAQ_OMX_PHLX_OPTIONS_MARKET('X'),

    /**
     * Nasdaq Bx
     */
    NASDAQ_BX('T'),

    /**
     * Bats
     */
    BATS('Z'),

    /**
     * Edgx Options Market
     */
    EDGX_OPTIONS_MARKET('E'),

    /**
     * Miax Pearl
     */
    MIAX_PEARL('P'),

    /**
     * Miax Options
     */
    MIAX_OPTIONS('M'),

    /**
     * Memx Options
     */
    MEMX_OPTIONS('U'),

    /**
     * Miax Sapphire Options
     */
    MIAX_SAPPHIRE_OPTIONS('S'),

    /**
     * Iex Options
     */
    IEX_OPTIONS('V'),

    /**
     * Mx 2 Options
     */
    MX_2_OPTIONS('G'),

    /**
     * ‘ ‘ (space) = Traded at Emerald
     */
    TRADED_AT_EMERALD(' '),

    /**
     * Stock leg: ‘-’ = N/A (Not Applicable)
     */
    NOT_APPLICABLE('-');

    private static final ExecutionExchange[] BY_WIRE = new ExecutionExchange[256];

    static {
        for (ExecutionExchange value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExecutionExchange(char wire) {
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
    public static ExecutionExchange get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
