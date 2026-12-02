package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Defines the EquityTradeVenue values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EquityTradeVenue {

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
     * Investors Exchange
     */
    INVESTORS_EXCHANGE('I'),

    /**
     * Cboe EDGA Exchange
     */
    CBOE_EDGA_EXCHANGE('J'),

    /**
     * Cboe EDGX Exchange
     */
    CBOE_EDGX_EXCHANGE('K'),

    /**
     * CHX
     */
    CHX('M'),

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
     * Nasdaq PSX
     */
    NASDAQ_PSX('X'),

    /**
     * Cboe BYX Exchange
     */
    CBOE_BYX_EXCHANGE('Y'),

    /**
     * Cboe BZX Exchange
     */
    CBOE_BZX_EXCHANGE('Z');

    private static final EquityTradeVenue[] BY_WIRE = new EquityTradeVenue[256];

    static {
        for (EquityTradeVenue value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EquityTradeVenue(char wire) {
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
    public static EquityTradeVenue get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
