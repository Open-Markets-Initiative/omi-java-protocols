package omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.enums;

/**
 * Indicates whether this is a Customer/Firm
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CustomerFirmIndicator {

    /**
     * Customer Order
     */
    CUSTOMER_ORDER('C'),

    /**
     * Firm Order
     */
    FIRM_ORDER('F'),

    /**
     * On-floor Market Maker
     */
    ON_FLOOR_MARKET_MAKER('M'),

    /**
     * Broker Dealer Order
     */
    BROKER_DEALER_ORDER('B'),

    /**
     * Professional Order
     */
    PROFESSIONAL_ORDER('P'),

    /**
     * N/A (For Implied Order)
     */
    NA_FOR_IMPLIED_ORDER(' ');

    private static final CustomerFirmIndicator[] BY_WIRE = new CustomerFirmIndicator[256];

    static {
        for (CustomerFirmIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CustomerFirmIndicator(char wire) {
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
    public static CustomerFirmIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
