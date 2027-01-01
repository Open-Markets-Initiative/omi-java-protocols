package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums;

/**
 * 2nd character: the book or sweep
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
     * BP = Cboe Periodic Auction book
     */
    CBOE_PERIODIC_AUCTION_BOOK('P'),

    /**
     * BH = Dark Periodic Sweep (midpoint peg orders)
     */
    DARK_PERIODIC_SWEEP('H'),

    /**
     * BU = Cboe Closing Cross
     */
    CBOE_CLOSING_CROSS('U'),

    /**
     * BL = Periodic Lit Sweep
     */
    PERIODIC_LIT_SWEEP('L'),

    /**
     * BM = Dark Periodic Lit Sweep
     */
    DARK_PERIODIC_LIT_SWEEP('M');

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
