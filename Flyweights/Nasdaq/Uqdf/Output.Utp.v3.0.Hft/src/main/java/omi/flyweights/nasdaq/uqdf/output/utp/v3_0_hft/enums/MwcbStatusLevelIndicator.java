package omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.enums;

/**
 * MWCB Status Level Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MwcbStatusLevelIndicator {

    /**
     * Market Wide Circuit Breaker Decline Level 1 Breached 7% Decline
     */
    MARKET_WIDE_CIRCUIT_BREAKER_DECLINE_LEVEL_1_BREACHED_7_DECLINE('1'),

    /**
     * Market Wide Circuit Breaker Decline Level 2 Breached 13% Decline
     */
    MARKET_WIDE_CIRCUIT_BREAKER_DECLINE_LEVEL_2_BREACHED_13_DECLINE('2'),

    /**
     * Market Wide Circuit Breaker Decline Level 3 Breached 20% Decline
     */
    MARKET_WIDE_CIRCUIT_BREAKER_DECLINE_LEVEL_3_BREACHED_20_DECLINE('3');

    private static final MwcbStatusLevelIndicator[] BY_WIRE = new MwcbStatusLevelIndicator[256];

    static {
        for (MwcbStatusLevelIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MwcbStatusLevelIndicator(char wire) {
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
    public static MwcbStatusLevelIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
