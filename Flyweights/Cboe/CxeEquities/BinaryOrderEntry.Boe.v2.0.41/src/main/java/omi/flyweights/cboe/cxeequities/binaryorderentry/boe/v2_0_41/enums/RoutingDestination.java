package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_41.enums;

/**
 * 1st character: the target destination
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RoutingDestination {

    /**
     * Cboe Only (default)
     */
    CBOE_ONLY('B'),

    /**
     * Cboe Only - Post Only (will reject rather than remove visible liquidity)
     */
    CBOE_ONLY_POST_ONLY('P'),

    /**
     * Dark Sweep (interbook)
     */
    DARK_SWEEP('U'),

    /**
     * Dark Lit (best price)
     */
    DARK_LIT('u'),

    /**
     * Lit Sweep (interbook, best price)
     */
    LIT_SWEEP_BEST_PRICE('W'),

    /**
     * Lit Sweep (interbook, sequential)
     */
    LIT_SWEEP_SEQUENTIAL('X'),

    /**
     * Smart Route to visible markets
     */
    SMART_ROUTE_TO_VISIBLE_MARKETS('R'),

    /**
     * Cboe+ DRTOnly
     */
    CBOE_PLUS_DRT_ONLY('L'),

    /**
     * Cboe+ Primary Listing Exchange
     */
    CBOE_PLUS_PRIMARY_LISTING_EXCHANGE('Y');

    private static final RoutingDestination[] BY_WIRE = new RoutingDestination[256];

    static {
        for (RoutingDestination value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RoutingDestination(char wire) {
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
    public static RoutingDestination get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
