package omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums;

/**
 * Indicates the prohibited ordering for the order price of a new order.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketLimitOrders {

    /**
     * Only Market Order Is Prohibited
     */
    ONLY_MARKET_ORDER_IS_PROHIBITED('1'),

    /**
     * Both Market And Limit Orders Are Prohibited
     */
    BOTH_MARKET_AND_LIMIT_ORDERS_ARE_PROHIBITED('2'),

    /**
     * Nothing is prohibited for this type of order.
     */
    OTHER_THAN_THE_ABOVE(' ');

    private static final MarketLimitOrders[] BY_WIRE = new MarketLimitOrders[256];

    static {
        for (MarketLimitOrders value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketLimitOrders(char wire) {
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
    public static MarketLimitOrders get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
