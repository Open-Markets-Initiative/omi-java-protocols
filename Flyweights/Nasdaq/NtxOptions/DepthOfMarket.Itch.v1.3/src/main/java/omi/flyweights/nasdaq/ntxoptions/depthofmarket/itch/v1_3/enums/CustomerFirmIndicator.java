package omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.enums;

/**
 * For Order Exposure (AuctionType=I) only. Indicates the order capacity:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CustomerFirmIndicator {

    /**
     * Customer
     */
    CUSTOMER('C'),

    /**
     * Firm/ Joint Back Office
     */
    FIRM_JOINT('F'),

    /**
     * On-floor Market Maker
     */
    ON_FLOOR('M'),

    /**
     * Professional Customer
     */
    PROFESSIONAL('P'),

    /**
     * Broker Dealer/ Non Registered Market Maker
     */
    BROKER_DEALER_NON_REGISTERED('B');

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
