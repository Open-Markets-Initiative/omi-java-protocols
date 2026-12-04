package omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_b.enums;

/**
 * Specifies the order origin type.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Origin {

    /**
     * Priority Customer
     */
    PRIORITY_CUSTOMER('0'),

    /**
     * Firm
     */
    FIRM('1'),

    /**
     * Broker/Dealer
     */
    BROKER_DEALER('2'),

    /**
     * Market Maker (MM)
     */
    MARKET_MAKER('4'),

    /**
     * Non-Member Market Maker
     */
    NON_MEMBER_MARKET_MAKER('5'),

    /**
     * Non-Priority Customer
     */
    NON_PRIORITY_CUSTOMER('8'),

    /**
     * Not Applicable (used for Derived Order)
     */
    NOT_APPLICABLE(' ');

    private static final Origin[] BY_WIRE = new Origin[256];

    static {
        for (Origin value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Origin(char wire) {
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
    public static Origin get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
