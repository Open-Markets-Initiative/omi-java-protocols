package omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_h.enums;

/**
 * The new status that this security is transitioning to.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityStatus {

    /**
     * Trading Halt
     */
    TRADING_HALT('4'),

    /**
     * Resume
     */
    RESUME('5'),

    /**
     * Suspend Operational Halt
     */
    SUSPEND_OPERATIONAL_HALT('6'),

    /**
     * Short Sale Restriction Activated Day 1
     */
    SHORT_SALE_RESTRICTION_ACTIVATED_DAY_1('A'),

    /**
     * Short Sale Restriction Continued Day 2
     */
    SHORT_SALE_RESTRICTION_CONTINUED_DAY_2('C'),

    /**
     * Short Sale Restriction Deactivated
     */
    SHORT_SALE_RESTRICTION_DEACTIVATED('D'),

    /**
     * Pre Opening
     */
    PRE_OPENING('P'),

    /**
     * Begin Accepting Orders
     */
    BEGIN_ACCEPTING_ORDERS('B'),

    /**
     * Overnight Session
     */
    OVERNIGHT_SESSION('N'),

    /**
     * Early Session
     */
    EARLY_SESSION('E'),

    /**
     * Core Session
     */
    CORE_SESSION('O'),

    /**
     * Late Session Non Nyse Only
     */
    LATE_SESSION_NON_NYSE_ONLY('L'),

    /**
     * Closed
     */
    CLOSED('X'),

    /**
     * Halt Resume Price Indication
     */
    HALT_RESUME_PRICE_INDICATION('I'),

    /**
     * Pre Opening Price Indication
     */
    PRE_OPENING_PRICE_INDICATION('G');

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
