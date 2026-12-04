package omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.enums;

/**
 * Orderbook Price Reasons
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderbookPriceReason {

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE(' ');

    private static final OrderbookPriceReason[] BY_WIRE = new OrderbookPriceReason[256];

    static {
        for (OrderbookPriceReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderbookPriceReason(char wire) {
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
    public static OrderbookPriceReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
