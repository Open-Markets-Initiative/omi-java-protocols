package omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_h.enums;

/**
 * For listed equity markets, the market where this symbol is listed.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExchangeCode {

    /**
     * Nyse American
     */
    NYSE_AMERICAN('A'),

    /**
     * Txse
     */
    TXSE('F'),

    /**
     * Ltse
     */
    LTSE('L'),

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
     * Iex
     */
    IEX('V'),

    /**
     * Cboe
     */
    CBOE('Z'),

    /**
     * (space or 0x20) for OTC or Index based product. (Note: security Type = C to identify OTC or Security Type = M to identify Index)
     */
    OTC_OR_INDEX_BASED_PRODUCT_SPACE_OR_0X20(' ');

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
