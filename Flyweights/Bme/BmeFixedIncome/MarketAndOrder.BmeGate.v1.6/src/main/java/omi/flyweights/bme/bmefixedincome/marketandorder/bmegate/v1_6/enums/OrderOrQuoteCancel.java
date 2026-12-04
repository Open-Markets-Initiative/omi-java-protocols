package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Cancellation of orders and/or quotes indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderOrQuoteCancel {

    /**
     * Orders Only
     */
    ORDERS_ONLY('N'),

    /**
     * Quotes Only
     */
    QUOTES_ONLY('Q'),

    /**
     * Total Cancellation Orders And Quotes
     */
    TOTAL_CANCELLATION_ORDERS_AND_QUOTES('T');

    private static final OrderOrQuoteCancel[] BY_WIRE = new OrderOrQuoteCancel[256];

    static {
        for (OrderOrQuoteCancel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderOrQuoteCancel(char wire) {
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
    public static OrderOrQuoteCancel get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
