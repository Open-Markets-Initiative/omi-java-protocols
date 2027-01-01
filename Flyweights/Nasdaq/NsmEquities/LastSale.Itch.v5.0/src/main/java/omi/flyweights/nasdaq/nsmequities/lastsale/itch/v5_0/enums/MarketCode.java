package omi.flyweights.nasdaq.nsmequities.lastsale.itch.v5_0.enums;

/**
 * Market Code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCode {

    /**
     * Nasdaq Core
     */
    NASDAQ_CORE('Q'),

    /**
     * Nasdaq Extended
     */
    NASDAQ_EXTENDED('q'),

    /**
     * Nasdaq Texas
     */
    NASDAQ_TEXAS('B'),

    /**
     * PSX
     */
    PSX('X');

    private static final MarketCode[] BY_WIRE = new MarketCode[256];

    static {
        for (MarketCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketCode(char wire) {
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
    public static MarketCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
