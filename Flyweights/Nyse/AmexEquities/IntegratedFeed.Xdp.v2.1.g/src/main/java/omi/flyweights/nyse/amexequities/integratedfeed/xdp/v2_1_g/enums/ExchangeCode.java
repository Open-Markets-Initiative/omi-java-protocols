package omi.flyweights.nyse.amexequities.integratedfeed.xdp.v2_1_g.enums;

/**
 * For listed equity markets, the market where this symbol is listed
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExchangeCode {

    /**
     * NYSE American
     */
    NYSE_AMERICAN('A'),

    /**
     * NYSE National
     */
    NYSE_NATIONAL('C'),

    /**
     * NYSE
     */
    NYSE('N'),

    /**
     * NYSE Arca
     */
    NYSE_ARCA('P'),

    /**
     * NASDAQ
     */
    NASDAQ('Q'),

    /**
     * IEX
     */
    IEX('V'),

    /**
     * BATS
     */
    BATS('Z'),

    /**
     * Global OTC primary symbols
     */
    GLOBAL_OTC('B'),

    /**
     * OTCBB symbols
     */
    OTCBB('U');

    private static final ExchangeCode[] BY_WIRE = new ExchangeCode[256];

    static {
        for (ExchangeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExchangeCode(char wire) {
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
    public static ExchangeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
