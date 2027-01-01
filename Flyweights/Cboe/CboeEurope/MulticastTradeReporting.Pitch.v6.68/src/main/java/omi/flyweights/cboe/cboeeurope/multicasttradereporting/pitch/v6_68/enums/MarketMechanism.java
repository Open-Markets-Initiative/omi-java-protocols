package omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.enums;

/**
 * MMT Level level 1
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketMechanism {

    /**
     * Central Limit Order Book
     */
    CENTRAL_LIMIT_ORDER_BOOK('1'),

    /**
     * Quote Driven Market
     */
    QUOTE_DRIVEN_MARKET('2'),

    /**
     * Dark Order Book
     */
    DARK_ORDER_BOOK('3'),

    /**
     * Off Book
     */
    OFF_BOOK('4'),

    /**
     * Periodic Auction
     */
    PERIODIC_AUCTION('5'),

    /**
     * Request For Quotes
     */
    REQUEST_FOR_QUOTES('6'),

    /**
     * Any Other Including Hybrid Original Esma Definition
     */
    ANY_OTHER_INCLUDING_HYBRID_ORIGINAL_ESMA_DEFINITION('7'),

    /**
     * Hybrid System Revised Esma Definition
     */
    HYBRID_SYSTEM_REVISED_ESMA_DEFINITION('8'),

    /**
     * Any Other Excluding Hybrid Revised Esma Definition
     */
    ANY_OTHER_EXCLUDING_HYBRID_REVISED_ESMA_DEFINITION('9');

    private static final MarketMechanism[] BY_WIRE = new MarketMechanism[256];

    static {
        for (MarketMechanism value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketMechanism(char wire) {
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
    public static MarketMechanism get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
