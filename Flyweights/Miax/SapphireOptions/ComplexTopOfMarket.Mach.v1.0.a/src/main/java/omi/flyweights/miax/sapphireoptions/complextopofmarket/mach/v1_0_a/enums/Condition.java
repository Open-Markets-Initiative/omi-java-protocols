package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.enums;

/**
 * Top of Strategy Market Quote Conditions
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Condition {

    /**
     * Regular (Eligible for Automatic Execution)
     */
    REGULAR('A'),

    /**
     * Trading Halt
     */
    TRADING_HALT('T'),

    /**
     * Wide Market Protection
     */
    WIDE('W'),

    /**
     * Timer in Progress
     */
    TIMER_IN_PROGRESS('C'),

    /**
     * Simple Market Protections, Strategy Match Blocked
     */
    SIMPLE_MARKET_PROTECTION('M'),

    /**
     * Simple Market Protections, Strategy Match Prevented
     */
    SIMPLE_MARKET_PROTECTION_PREVENTED('L');

    private static final Condition[] BY_WIRE = new Condition[256];

    static {
        for (Condition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Condition(char wire) {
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
    public static Condition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
