package omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_40.enums;

/**
 * Defines the VenueType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum VenueType {

    /**
     * Off Book
     */
    OFF_BOOK('O'),

    /**
     * Central Limit Order Book
     */
    CENTRAL_LIMIT_ORDER_BOOK('B'),

    /**
     * Quote Driven Market
     */
    QUOTE_DRIVEN_MARKET('Q'),

    /**
     * Dark Order Book
     */
    DARK_ORDER_BOOK('D'),

    /**
     * Periodic Auction
     */
    PERIODIC_AUCTION('A'),

    /**
     * Request For Quotes
     */
    REQUEST_FOR_QUOTES('N'),

    /**
     * Hybrid Market
     */
    HYBRID_MARKET('H'),

    /**
     * Other (Excluding Hybrid)
     */
    OTHER('z');

    private static final VenueType[] BY_WIRE = new VenueType[256];

    static {
        for (VenueType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    VenueType(char wire) {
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
    public static VenueType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
