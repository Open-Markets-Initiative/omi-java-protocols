package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums;

/**
 * 1st character
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RoutingType {

    /**
     * Book Only (will remove from local book)
     */
    BOOK_ONLY('B'),

    /**
     * Post Only
     */
    POST_ONLY('P'),

    /**
     * Routable
     */
    ROUTABLE('R'),

    /**
     * Super Aggressive - Cross or Lock (order will be removed from the book and routed to any quote that is locking or crossing the order)
     */
    SUPER_AGGRESSIVE('S'),

    /**
     * Aggressive - Cross Only (order will be removed from the book and routed to any quote that is crossing the order)
     */
    AGGRESSIVE('X'),

    /**
     * Complex Book Only, allowed to interact with other complex orders only
     */
    COMPLEX_BOOK_ONLY('D');

    private static final RoutingType[] BY_WIRE = new RoutingType[256];

    static {
        for (RoutingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RoutingType(char wire) {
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
    public static RoutingType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
