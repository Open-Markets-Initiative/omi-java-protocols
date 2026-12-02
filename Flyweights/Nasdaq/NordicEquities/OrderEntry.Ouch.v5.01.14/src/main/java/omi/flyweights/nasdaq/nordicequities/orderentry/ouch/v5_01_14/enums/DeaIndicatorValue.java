package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_01_14.enums;

/**
 * Origin of the order for direct electronic access reporting
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DeaIndicatorValue {

    /**
     * Order Received From A Customer
     */
    ORDER_RECEIVED_FROM_A_CUSTOMER('1'),

    /**
     * Order Received From Within The Firm
     */
    ORDER_RECEIVED_FROM_WITHIN_THE_FIRM('2'),

    /**
     * Order Received From Another Broker Dealer
     */
    ORDER_RECEIVED_FROM_ANOTHER_BROKER_DEALER('3'),

    /**
     * Order Received From A Customer Or Originated With The Firm
     */
    ORDER_RECEIVED_FROM_A_CUSTOMER_OR_ORIGINATED_WITH_THE_FIRM('4'),

    /**
     * Order Received From A Direct Access Or Sponsored Access Customer
     */
    ORDER_RECEIVED_FROM_A_DIRECT_ACCESS_OR_SPONSORED_ACCESS_CUSTOMER('5');

    private static final DeaIndicatorValue[] BY_WIRE = new DeaIndicatorValue[256];

    static {
        for (DeaIndicatorValue value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DeaIndicatorValue(char wire) {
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
    public static DeaIndicatorValue get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
