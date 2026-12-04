package omi.nasdaq.uqdf.output.utp.v3_0_hft.enums;

import java.util.Optional;

/**
 * MWCB Status Level Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MwcbStatusLevelIndicator {

    /**
     * Market Wide Circuit Breaker Decline Level 1 Breached 7% Decline
     */
    MARKET_WIDE_CIRCUIT_BREAKER_DECLINE_LEVEL_1_BREACHED_7_DECLINE('1', "Market Wide Circuit Breaker Decline Level 1 Breached 7% Decline"),

    /**
     * Market Wide Circuit Breaker Decline Level 2 Breached 13% Decline
     */
    MARKET_WIDE_CIRCUIT_BREAKER_DECLINE_LEVEL_2_BREACHED_13_DECLINE('2', "Market Wide Circuit Breaker Decline Level 2 Breached 13% Decline"),

    /**
     * Market Wide Circuit Breaker Decline Level 3 Breached 20% Decline
     */
    MARKET_WIDE_CIRCUIT_BREAKER_DECLINE_LEVEL_3_BREACHED_20_DECLINE('3', "Market Wide Circuit Breaker Decline Level 3 Breached 20% Decline");

    private final char wire;

    private final String description;

    MwcbStatusLevelIndicator(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<MwcbStatusLevelIndicator> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(MARKET_WIDE_CIRCUIT_BREAKER_DECLINE_LEVEL_1_BREACHED_7_DECLINE);
            case '2' -> Optional.of(MARKET_WIDE_CIRCUIT_BREAKER_DECLINE_LEVEL_2_BREACHED_13_DECLINE);
            case '3' -> Optional.of(MARKET_WIDE_CIRCUIT_BREAKER_DECLINE_LEVEL_3_BREACHED_20_DECLINE);
            default -> Optional.empty();
        };
    }
}
