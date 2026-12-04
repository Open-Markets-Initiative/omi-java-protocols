package omi.flyweights.nasdaq.nomoptions.depthofmarket.glimpse.v2_1.enums;

/**
 * Order Capacity
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderCapacity {

    /**
     * Customer Order
     */
    CUSTOMER_ORDER('C'),

    /**
     * Firm Order
     */
    FIRM_ORDER('F'),

    /**
     * Market Maker Order
     */
    MARKET_MAKER_ORDER('M'),

    /**
     * Broker Dealer Order
     */
    BROKER_DEALER_ORDER('B'),

    /**
     * Professional Order
     */
    PROFESSIONAL_ORDER('P'),

    /**
     * Other Exchange Market Maker Order
     */
    OTHER_EXCHANGE_MARKET_MAKER_ORDER('O'),

    /**
     * N/A
     */
    NA(' '),

    /**
     * NOM and NTX Options are anonymous venues and field is set to "0"
     */
    ANONYMOUS_VENUE('0');

    private static final OrderCapacity[] BY_WIRE = new OrderCapacity[256];

    static {
        for (OrderCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderCapacity(char wire) {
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
    public static OrderCapacity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
