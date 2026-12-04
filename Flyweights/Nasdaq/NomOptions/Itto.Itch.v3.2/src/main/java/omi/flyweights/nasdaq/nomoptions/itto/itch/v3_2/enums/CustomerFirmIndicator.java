package omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.enums;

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
     * Firm or Joint Back Office (JBO)
     */
    FIRM_JOINT_BACK_OFFICE('F'),

    /**
     * On-floor Market Maker
     */
    ON_FLOOR_MARKET_MAKER('M'),

    /**
     * Professional Customer
     */
    PROFESSIONAL_CUSTOMER('P'),

    /**
     * Broker Dealer or Non Registered Market Maker
     */
    BROKER_DEALER('B');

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
