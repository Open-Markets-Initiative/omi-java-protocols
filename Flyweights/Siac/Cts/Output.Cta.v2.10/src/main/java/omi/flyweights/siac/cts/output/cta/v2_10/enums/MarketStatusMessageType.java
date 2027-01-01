package omi.flyweights.siac.cts.output.cta.v2_10.enums;

/**
 * Market Status message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketStatusMessageType {

    /**
     * Market Wide Circuit Breaker Decline Level Status Message
     */
    MARKET_WIDE_CIRCUIT_BREAKER_DECLINE_LEVEL_STATUS_MESSAGE('K'),

    /**
     * Market Wide Circuit Breaker Status Message
     */
    MARKET_WIDE_CIRCUIT_BREAKER_STATUS_MESSAGE('L'),

    /**
     * Approximate Adjusted Volume Market Center Message
     */
    APPROXIMATE_ADJUSTED_VOLUME_MARKET_CENTER_MESSAGE('N'),

    /**
     * Fractional Approximate Adjusted Volume Market Center Message
     */
    FRACTIONAL_APPROXIMATE_ADJUSTED_VOLUME_MARKET_CENTER_MESSAGE('V'),

    /**
     * Approximate Trades And Total Dollar Value Message
     */
    APPROXIMATE_TRADES_AND_TOTAL_DOLLAR_VALUE_MESSAGE('O'),

    /**
     * Crossing Session Summary Message
     */
    CROSSING_SESSION_SUMMARY_MESSAGE('P');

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
