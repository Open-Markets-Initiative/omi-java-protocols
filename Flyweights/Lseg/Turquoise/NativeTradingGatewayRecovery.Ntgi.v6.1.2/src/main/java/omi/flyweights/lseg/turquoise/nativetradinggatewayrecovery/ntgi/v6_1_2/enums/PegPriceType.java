package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

/**
 * Pegged Price Type of the order or trade.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PegPriceType {

    /**
     * Default Midpoint
     */
    DEFAULT_MIDPOINT((short) 0),

    /**
     * Closing Price Clse Tghl Only
     */
    CLOSING_PRICE_CLSE_TGHL_ONLY((short) 1),

    /**
     * Midpoint
     */
    MIDPOINT((short) 2),

    /**
     * Best Bid
     */
    BEST_BID((short) 10),

    /**
     * Best Offer
     */
    BEST_OFFER((short) 11);

    private static final PegPriceType[] BY_WIRE = new PegPriceType[256];

    static {
        for (PegPriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PegPriceType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PegPriceType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
