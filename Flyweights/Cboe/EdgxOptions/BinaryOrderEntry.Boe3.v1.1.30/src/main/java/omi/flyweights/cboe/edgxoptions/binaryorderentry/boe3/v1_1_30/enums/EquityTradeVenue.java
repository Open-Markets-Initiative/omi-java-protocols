package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums;

/**
 * Exchange venue where equity associated with a QCC traded
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EquityTradeVenue {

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
     * Investors Exchange
     */
    INVESTORS_EXCHANGE('I'),

    /**
     * Cboe Edga Exchange
     */
    CBOE_EDGA_EXCHANGE('J'),

    /**
     * Cboe Edgx Exchange
     */
    CBOE_EDGX_EXCHANGE('K'),

    /**
     * Chx
     */
    CHX('M'),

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
     * Nasdaq Psx
     */
    NASDAQ_PSX('X'),

    /**
     * Cboe Byx Exchange
     */
    CBOE_BYX_EXCHANGE('Y'),

    /**
     * Cboe Bzx Exchange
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
