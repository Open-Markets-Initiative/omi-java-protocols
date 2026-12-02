package omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.enums;

/**
 * Indicates the order capacity
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DepthOrderCapacity {

    /**
     * Customer
     */
    CUSTOMER('C'),

    /**
     * Firm
     */
    FIRM('F'),

    /**
     * Nasdaq registered Market Maker
     */
    NASDAQ_REGISTERED_MARKET_MAKER('M'),

    /**
     * Broker Dealer Order
     */
    BROKER_DEALER_ORDER('B'),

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

    private static final DepthOrderCapacity[] BY_WIRE = new DepthOrderCapacity[256];

    static {
        for (DepthOrderCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DepthOrderCapacity(char wire) {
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
    public static DepthOrderCapacity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
