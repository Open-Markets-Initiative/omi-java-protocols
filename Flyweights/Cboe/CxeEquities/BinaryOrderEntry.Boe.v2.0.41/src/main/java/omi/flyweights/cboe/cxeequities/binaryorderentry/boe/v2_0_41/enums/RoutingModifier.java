package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_41.enums;

/**
 * 2nd character: the book, or whether to re-route on lock/cross
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RoutingModifier {

    /**
     * BD = Cboe Dark Book Only (hidden midpoint peg orders only)
     */
    CBOE_DARK_BOOK_ONLY('D'),

    /**
     * BA = Cboe Automatic Dark Routed (routes to Cboe Integrated Book if order is Large In Scale (LIS) or is not a midpoint order, otherwise routes midpoint non-LIS orders to Cboe Dark Book)
     */
    CBOE_AUTOMATIC_DARK_ROUTED('A'),

    /**
     * BP = Cboe Periodic Auction book; the deprecated PP is Y, Primary Listing Exchange
     */
    CBOE_PERIODIC_AUCTION_BOOK('P'),

    /**
     * Do not Re-Route (default)
     */
    DO_NOT_RE_ROUTE('N'),

    /**
     * Re-Route only if another market crosses the limit
     */
    RE_ROUTE_ONLY_IF_ANOTHER_MARKET_CROSSES_THE_LIMIT('C'),

    /**
     * Re-Route only if another market locks or crosses the limit; the deprecated PL is L, DRTOnly
     */
    RE_ROUTE_ONLY_IF_ANOTHER_MARKET_LOCKS_OR_CROSSES_THE_LIMIT('L');

    private static final RoutingModifier[] BY_WIRE = new RoutingModifier[256];

    static {
        for (RoutingModifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RoutingModifier(char wire) {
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
    public static RoutingModifier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
