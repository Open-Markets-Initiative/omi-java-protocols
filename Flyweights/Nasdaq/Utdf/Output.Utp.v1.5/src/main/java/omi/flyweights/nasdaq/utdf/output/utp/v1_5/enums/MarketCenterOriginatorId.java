package omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums;

/**
 * Market Center Originator ID
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCenterOriginatorId {

    /**
     * Cboe BYX
     */
    BYX('Y'),

    /**
     * Cboe BZX
     */
    BZX('Z'),

    /**
     * Cboe EDGA
     */
    EDGA('J'),

    /**
     * Cboe EDGX
     */
    EDGX('K'),

    /**
     * Cboe
     */
    CBOE('W'),

    /**
     * Nasdaq Bx
     */
    BX('B'),

    /**
     * Nasdaq Phlx
     */
    PHLX('X'),

    /**
     * Nasdaq
     */
    NASDAQ('Q'),

    /**
     * Nasdaq ISE
     */
    ISE('I'),

    /**
     * New York Stock Exchange
     */
    NYSE('N'),

    /**
     * NYSE Arca
     */
    ARCA('P'),

    /**
     * NYSE American
     */
    AMERICAN('A'),

    /**
     * NYSE National
     */
    NATIONAL('C'),

    /**
     * NYSE Chicago
     */
    CHICAGO('M'),

    /**
     * Financial Industry Regulatory Authority
     */
    FINRA('D'),

    /**
     * Investors Exchange
     */
    IEX('V'),

    /**
     * Long Term Stock Exchange
     */
    LTSE('L'),

    /**
     * MIAX Pearl
     */
    PEARL('H'),

    /**
     * MEMX
     */
    MEMX('U'),

    /**
     * Market Independent
     */
    MARKET_INDEPENDENT('E');

    private static final MarketCenterOriginatorId[] BY_WIRE = new MarketCenterOriginatorId[256];

    static {
        for (MarketCenterOriginatorId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketCenterOriginatorId(char wire) {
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
    public static MarketCenterOriginatorId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
