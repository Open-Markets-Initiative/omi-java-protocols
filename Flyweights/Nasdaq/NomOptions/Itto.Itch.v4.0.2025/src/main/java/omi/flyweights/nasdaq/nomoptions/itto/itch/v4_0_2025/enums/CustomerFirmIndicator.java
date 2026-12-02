package omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.enums;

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
     * Firm/ Joint
     */
    FIRM_JOINT('F'),

    /**
     * On-floor
     */
    ON_FLOOR('M'),

    /**
     * Professional
     */
    PROFESSIONAL('P'),

    /**
     * Broker Dealer/ Non Registered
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
