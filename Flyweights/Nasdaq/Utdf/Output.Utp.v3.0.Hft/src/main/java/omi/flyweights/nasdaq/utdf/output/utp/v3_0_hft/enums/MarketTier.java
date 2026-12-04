package omi.flyweights.nasdaq.utdf.output.utp.v3_0_hft.enums;

/**
 * Market Tier
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketTier {

    /**
     * Nasdaq Global Select Market
     */
    NASDAQ_GLOBAL_SELECT_MARKET('Q'),

    /**
     * Nasdaq Global Market
     */
    NASDAQ_GLOBAL_MARKET('G'),

    /**
     * Nasdaq Capital Market
     */
    NASDAQ_CAPITAL_MARKET('S');

    private static final MarketTier[] BY_WIRE = new MarketTier[256];

    static {
        for (MarketTier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketTier(char wire) {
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
    public static MarketTier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
