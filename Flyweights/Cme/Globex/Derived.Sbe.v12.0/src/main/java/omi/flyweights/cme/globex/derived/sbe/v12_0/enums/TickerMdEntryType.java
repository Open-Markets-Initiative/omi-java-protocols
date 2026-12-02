package omi.flyweights.cme.globex.derived.sbe.v12_0.enums;

/**
 * Market Data entry type, identifies the element
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TickerMdEntryType {

    /**
     * Touch High
     */
    TOUCH_HIGH('k'),

    /**
     * Touch Low
     */
    TOUCH_LOW('l'),

    /**
     * Open Best Bid
     */
    OPEN_BEST_BID('m'),

    /**
     * Open Best Offer
     */
    OPEN_BEST_OFFER('n'),

    /**
     * Close Best Bid
     */
    CLOSE_BEST_BID('o'),

    /**
     * Close Best Offer
     */
    CLOSE_BEST_OFFER('p'),

    /**
     * Market High
     */
    MARKET_HIGH('q'),

    /**
     * Market Low
     */
    MARKET_LOW('r'),

    /**
     * Market Best Offer
     */
    MARKET_BEST_OFFER('w'),

    /**
     * Market Best Bid
     */
    MARKET_BEST_BID('x'),

    /**
     * Paid
     */
    PAID('y'),

    /**
     * Given
     */
    GIVEN('z');

    private static final TickerMdEntryType[] BY_WIRE = new TickerMdEntryType[256];

    static {
        for (TickerMdEntryType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TickerMdEntryType(char wire) {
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
    public static TickerMdEntryType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
