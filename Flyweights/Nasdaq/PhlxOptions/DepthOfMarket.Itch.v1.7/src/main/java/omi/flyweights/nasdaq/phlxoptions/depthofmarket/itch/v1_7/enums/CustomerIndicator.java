package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.enums;

/**
 * For Order Exposure only.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CustomerIndicator {

    /**
     * Customer
     */
    CUSTOMER('C'),

    /**
     * Firm
     */
    FIRM('F'),

    /**
     * On-floor Market Maker
     */
    ON_FLOOR('M'),

    /**
     * Professional Customer
     */
    PROFESSIONAL('P'),

    /**
     * Broker Dealer/ Non-PHLX
     */
    BROKER_DEALER_NON_PHLX('B');

    private static final CustomerIndicator[] BY_WIRE = new CustomerIndicator[256];

    static {
        for (CustomerIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CustomerIndicator(char wire) {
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
    public static CustomerIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
