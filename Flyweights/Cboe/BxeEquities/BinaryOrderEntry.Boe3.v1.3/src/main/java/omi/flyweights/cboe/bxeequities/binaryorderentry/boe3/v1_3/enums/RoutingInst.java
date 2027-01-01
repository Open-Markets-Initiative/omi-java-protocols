package omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_3.enums;

/**
 * Sweep chain specifying the routing strategy; each nibble is a venue in sweep priority order, the lowest being the final resting book
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RoutingInst {

    /**
     * A port-configured default is used (defaulting to Lit only)
     */
    PORT_DEFAULT(0),

    /**
     * Lit only (default)
     */
    LIT_ONLY(1),

    /**
     * Dark only
     */
    DARK_ONLY(2),

    /**
     * Periodic Auction Book only
     */
    PERIODIC_AUCTION_BOOK_ONLY(3),

    /**
     * Closing Cross only
     */
    CLOSING_CROSS_ONLY(4),

    /**
     * Dark then Lit
     */
    DARK_THEN_LIT(33),

    /**
     * Dark then PAB
     */
    DARK_THEN_PAB(35),

    /**
     * PAB or Lit
     */
    PAB_OR_LIT(49),

    /**
     * Dark then PAB or Lit
     */
    DARK_THEN_PAB_OR_LIT(561),

    /**
     * Dark Sweep (sequential interbook)
     */
    DARK_SWEEP(82),

    /**
     * Lit Sweep (sequential interbook)
     */
    LIT_SWEEP(81);

    private static final RoutingInst[] VALUES = values();

    private final int wire;

    RoutingInst(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RoutingInst get(int wire) {
        for (RoutingInst value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
