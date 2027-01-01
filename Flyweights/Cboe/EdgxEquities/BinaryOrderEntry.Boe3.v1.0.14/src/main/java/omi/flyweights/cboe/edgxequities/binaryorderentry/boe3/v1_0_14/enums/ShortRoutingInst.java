package omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_14.enums;

/**
 * See RoutingInst, first character only
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShortRoutingInst {

    /**
     * Book Only (not routable, will remove from local book)
     */
    BOOK_ONLY('B'),

    /**
     * Post Only (not routable)
     */
    POST_ONLY('P'),

    /**
     * Routable
     */
    ROUTABLE('R'),

    /**
     * Super Aggressive - Cross or Lock (order will be removed from the book and routed to any away quote that is locking or crossing the order). May remove liquidity after posting.
     */
    SUPER_AGGRESSIVE('S'),

    /**
     * Aggressive - Cross or Lock (order will be removed from the book and routed to any away quote that is locking or crossing the order)
     */
    AGGRESSIVE('X'),

    /**
     * Super Aggressive When Odd Lot (routable order will be automatically assigned Super Aggressive status when it becomes an odd lot)
     */
    SUPER_AGGRESSIVE_WHEN_ODD_LOT('K'),

    /**
     * Post to Away (a limit order that will post remainder to an away venue specified in ExDestination for applicable routing strategies)
     */
    POST_TO_AWAY('A'),

    /**
     * Non-Displayed Swap - Book only, Hidden order that may remove liquidity after posting. Requires DisplayIndicator = I.
     */
    NON_DISPLAYED_SWAP('N');

    private static final ShortRoutingInst[] BY_WIRE = new ShortRoutingInst[256];

    static {
        for (ShortRoutingInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ShortRoutingInst(char wire) {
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
    public static ShortRoutingInst get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
