package omi.flyweights.nyse.nyseequities.integratedfeed.xdp.v2_1_g.enums;

/**
 * The new status that this security is transitioning to.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityStatus {

    /**
     * Opening Delay (NYSE tape A only)
     */
    OPENING_DELAY('3'),

    /**
     * Trading Halt
     */
    TRADING_HALT('4'),

    /**
     * Resume
     */
    RESUME('5'),

    /**
     * No open/no resume (NYSE tape A only)
     */
    NO_OPENNO_RESUME('6'),

    /**
     * Short Sale Restriction Activated (Day 1)
     */
    SHORT_SALE_RESTRICTION_ACTIVATED_DAY_1('A'),

    /**
     * Short Sale Restriction Continued (Day 2)
     */
    SHORT_SALE_RESTRICTION_CONTINUED_DAY_2('C'),

    /**
     * Short Sale Restriction Deactivated
     */
    SHORT_SALE_RESTRICTION_DEACTIVATED('D'),

    /**
     * Pre-opening
     */
    PRE_OPENING('P'),

    /**
     * Early session
     */
    EARLY_SESSION('E'),

    /**
     * Core session
     */
    CORE_SESSION('O'),

    /**
     * Late session (Non-NYSE only)
     */
    LATE_SESSION_NON_NYSE_ONLY('L'),

    /**
     * Closed
     */
    CLOSED('X'),

    /**
     * Time
     */
    TIME('T'),

    /**
     * Price Indication
     */
    PRICE_INDICATION('I'),

    /**
     * Pre-Opening Price Indication
     */
    PRE_OPENING_PRICE_INDICATION('G'),

    /**
     * Rule 15 Indication
     */
    RULE_15_INDICATION('R');

    private static final SecurityStatus[] BY_WIRE = new SecurityStatus[256];

    static {
        for (SecurityStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecurityStatus(char wire) {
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
    public static SecurityStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
