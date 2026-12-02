package omi.flyweights.cboe.bzxoptions.binaryorderentry.boe.v2_10.enums;

/**
 * The reason for this Order Restated message.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RestatementReason {

    /**
     * Reload
     */
    RELOAD('L'),

    /**
     * Price Sliding Reprice
     */
    PRICE_SLIDING_REPRICE('P'),

    /**
     * Liquidity Updated
     */
    LIQUIDITY_UPDATED('Q'),

    /**
     * Reroute
     */
    REROUTE('R'),

    /**
     * Ship And Post
     */
    SHIP_AND_POST('S'),

    /**
     * Wash
     */
    WASH('W'),

    /**
     * Unsolicited Floor Action
     */
    UNSOLICITED_FLOOR_ACTION('f'),

    /**
     * Price Sliding Reprice
     */
    QUOTE_PRICE_SLIDING_REPRICE('K');

    private static final RestatementReason[] BY_WIRE = new RestatementReason[256];

    static {
        for (RestatementReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RestatementReason(char wire) {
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
    public static RestatementReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
