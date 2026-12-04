package omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_2_b.enums;

/**
 * Top of Strategy Market Quote Conditions
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TopOfMarketQuoteCondition {

    /**
     * Regular Eligible For Automatic Execution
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
     * Simple Market Auction Or Timer In Progress
     */
    SIMPLE_AUCTION('S'),

    /**
     * Complex Auction or cPRIME auction in Progress
     */
    COMPLEX_AUCTION('C'),

    /**
     * Simple Market Protections Strategy Match Blocked
     */
    SIMPLE_MARKET_PROTECTION('M'),

    /**
     * Leg Market Protection Book Match Prevented
     */
    LEG_MARKET_PROTECTION('L');

    private static final TopOfMarketQuoteCondition[] BY_WIRE = new TopOfMarketQuoteCondition[256];

    static {
        for (TopOfMarketQuoteCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TopOfMarketQuoteCondition(char wire) {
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
    public static TopOfMarketQuoteCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
