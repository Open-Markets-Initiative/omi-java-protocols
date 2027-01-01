package omi.flyweights.siac.cts.output.cta.v2_11_b.enums;

/**
 * Identifies the type of Market Status message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketStatusMessageType {

    /**
     * Market Wide Circuit Breaker Decline Level Status
     */
    MARKET_WIDE_CIRCUIT_BREAKER_DECLINE_LEVEL_STATUS('K'),

    /**
     * Market Wide Circuit Breaker Status
     */
    MARKET_WIDE_CIRCUIT_BREAKER_STATUS('L'),

    /**
     * Approximate Adjusted Volume Market Center
     */
    APPROXIMATE_ADJUSTED_VOLUME_MARKET_CENTER('N'),

    /**
     * Fractional Approximate Adjusted Volume Market Center
     */
    FRACTIONAL_APPROXIMATE_ADJUSTED_VOLUME_MARKET_CENTER('V'),

    /**
     * Approximate Trades And Total Dollar Value
     */
    APPROXIMATE_TRADES_AND_TOTAL_DOLLAR_VALUE('O'),

    /**
     * Crossing Session Summary
     */
    CROSSING_SESSION_SUMMARY('P');

    private static final MarketStatusMessageType[] BY_WIRE = new MarketStatusMessageType[256];

    static {
        for (MarketStatusMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketStatusMessageType(char wire) {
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
    public static MarketStatusMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
