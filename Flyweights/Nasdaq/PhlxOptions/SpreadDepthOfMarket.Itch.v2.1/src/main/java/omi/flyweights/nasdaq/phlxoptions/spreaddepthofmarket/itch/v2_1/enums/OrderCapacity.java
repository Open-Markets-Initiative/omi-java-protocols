package omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.enums;

/**
 * Indicates the order capacity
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
     * Nasdaq registered Market Maker
     */
    NASDAQ_REGISTERED_MARKET_MAKER('M'),

    /**
     * Broker Dealer Oder
     */
    BROKER_DEALER_ODER('B'),

    /**
     * Professional Order
     */
    PROFESSIONAL_ORDER('P'),

    /**
     * Other exchange registered market maker
     */
    OTHER_EXCHANGE_REGISTERED_MARKET_MAKER('O'),

    /**
     * JBO (Joint Back Office, Only PHLX)
     */
    JBO_JOINT_BACK_OFFICE_ONLY_PHLX('J');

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
