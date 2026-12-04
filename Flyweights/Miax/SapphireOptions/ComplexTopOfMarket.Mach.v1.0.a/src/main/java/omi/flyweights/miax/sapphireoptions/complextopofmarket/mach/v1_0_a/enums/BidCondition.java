package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.enums;

/**
 * Top of Strategy Market Quote Conditions
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BidCondition {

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

    private static final BidCondition[] BY_WIRE = new BidCondition[256];

    static {
        for (BidCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BidCondition(char wire) {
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
    public static BidCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
