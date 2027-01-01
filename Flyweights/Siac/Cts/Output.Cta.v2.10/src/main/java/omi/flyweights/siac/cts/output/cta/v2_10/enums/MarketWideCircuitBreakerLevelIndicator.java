package omi.flyweights.siac.cts.output.cta.v2_10.enums;

/**
 * Identifies the daily established drop level value associated with decline Level 1: 7% of Previous Close SP 500 Value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketWideCircuitBreakerLevelIndicator {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * Level 1 Breached
     */
    LEVEL_1_BREACHED('1'),

    /**
     * Level 2 Breached
     */
    LEVEL_2_BREACHED('2'),

    /**
     * Level 3 Breached
     */
    LEVEL_3_BREACHED('3');

    private static final MarketWideCircuitBreakerLevelIndicator[] BY_WIRE = new MarketWideCircuitBreakerLevelIndicator[256];

    static {
        for (MarketWideCircuitBreakerLevelIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketWideCircuitBreakerLevelIndicator(char wire) {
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
    public static MarketWideCircuitBreakerLevelIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
