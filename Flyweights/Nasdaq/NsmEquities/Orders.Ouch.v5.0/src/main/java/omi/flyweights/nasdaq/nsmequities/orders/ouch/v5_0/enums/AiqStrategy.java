package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * AIQ strategy used on the cancelled order.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AiqStrategy {

    /**
     * use port default
     */
    USE_PORT_DEFAULT('*'),

    /**
     * Disabled
     */
    DISABLED('N'),

    /**
     * Firm Level Decrement Both No Details
     */
    FIRM_LEVEL_DECREMENT_BOTH_NO_DETAILS('Y'),

    /**
     * Firm Level Decrement Both
     */
    FIRM_LEVEL_DECREMENT_BOTH('D'),

    /**
     * Firm Level Cancel Oldest
     */
    FIRM_LEVEL_CANCEL_OLDEST('O'),

    /**
     * Firm Level Cancel Newest
     */
    FIRM_LEVEL_CANCEL_NEWEST('W'),

    /**
     * Firm Level Use Remover
     */
    FIRM_LEVEL_USE_REMOVER('R'),

    /**
     * Organization Level Decrement Both No Details
     */
    ORGANIZATION_LEVEL_DECREMENT_BOTH_NO_DETAILS('y'),

    /**
     * Organization Level Decrement Both
     */
    ORGANIZATION_LEVEL_DECREMENT_BOTH('d'),

    /**
     * Organization Level Cancel Oldest
     */
    ORGANIZATION_LEVEL_CANCEL_OLDEST('o'),

    /**
     * Organization Level Cancel Newest
     */
    ORGANIZATION_LEVEL_CANCEL_NEWEST('w'),

    /**
     * Organization Level Use Remover
     */
    ORGANIZATION_LEVEL_USE_REMOVER('r'),

    /**
     * Affiliate Level Decrement Both No Details
     */
    AFFILIATE_LEVEL_DECREMENT_BOTH_NO_DETAILS('Z'),

    /**
     * Affiliate Level Decrement Both
     */
    AFFILIATE_LEVEL_DECREMENT_BOTH('E'),

    /**
     * Affiliate Level Cancel Oldest
     */
    AFFILIATE_LEVEL_CANCEL_OLDEST('P'),

    /**
     * Affiliate Level Cancel Newest
     */
    AFFILIATE_LEVEL_CANCEL_NEWEST('X'),

    /**
     * Affiliate Level Use Remover
     */
    AFFILIATE_LEVEL_USE_REMOVER('S'),

    /**
     * Match Any Level Decrement Both No Details
     */
    MATCH_ANY_LEVEL_DECREMENT_BOTH_NO_DETAILS('0'),

    /**
     * Match Any Level Decrement Both
     */
    MATCH_ANY_LEVEL_DECREMENT_BOTH('1'),

    /**
     * Match Any Level Cancel Oldest
     */
    MATCH_ANY_LEVEL_CANCEL_OLDEST('2'),

    /**
     * Match Any Level Cancel Newest
     */
    MATCH_ANY_LEVEL_CANCEL_NEWEST('4'),

    /**
     * Match Any Level Use Remover
     */
    MATCH_ANY_LEVEL_USE_REMOVER('5');

    private static final AiqStrategy[] BY_WIRE = new AiqStrategy[256];

    static {
        for (AiqStrategy value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AiqStrategy(char wire) {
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
    public static AiqStrategy get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
