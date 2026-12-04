package omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.enums;

import java.util.Optional;

/**
 * Top of Strategy Market Quote Conditions
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OfferCondition {

    /**
     * Regular (Eligible for Automatic Execution)
     */
    REGULAR('A', "Regular (Eligible for Automatic Execution)"),

    /**
     * Trading Halt
     */
    TRADING_HALT('T', "Trading Halt"),

    /**
     * Wide Market Protection
     */
    WIDE('W', "Wide Market Protection"),

    /**
     * Timer in Progress
     */
    TIMER_IN_PROGRESS('C', "Timer in Progress"),

    /**
     * Simple Market Protections, Strategy Match Blocked
     */
    SIMPLE_MARKET_PROTECTION('M', "Simple Market Protections, Strategy Match Blocked"),

    /**
     * Simple Market Protections, Strategy Match Prevented
     */
    SIMPLE_MARKET_PROTECTION_PREVENTED('L', "Simple Market Protections, Strategy Match Prevented");

    private final char wire;

    private final String description;

    OfferCondition(char wire, String description) {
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
    public static Optional<OfferCondition> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(REGULAR);
            case 'T' -> Optional.of(TRADING_HALT);
            case 'W' -> Optional.of(WIDE);
            case 'C' -> Optional.of(TIMER_IN_PROGRESS);
            case 'M' -> Optional.of(SIMPLE_MARKET_PROTECTION);
            case 'L' -> Optional.of(SIMPLE_MARKET_PROTECTION_PREVENTED);
            default -> Optional.empty();
        };
    }
}
