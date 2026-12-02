package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Defines the Capacity values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Capacity {

    /**
     * Customer
     */
    CUSTOMER('C'),

    /**
     * Market Maker (this must be used for all Quote Update messages)
     */
    MARKET_MAKER('M'),

    /**
     * Firm
     */
    FIRM('F'),

    /**
     * Professional Customer
     */
    PROFESSIONAL_CUSTOMER('U'),

    /**
     * Away Market Maker
     */
    AWAY_MARKET_MAKER('N'),

    /**
     * Broker-Dealer
     */
    BROKER_DEALER('B'),

    /**
     * Joint Back Office
     */
    JOINT_BACK_OFFICE('J'),

    /**
     * Non-Trading Permit Holder Affiliate (C1 and C2 only)
     */
    NON_TRADING_PERMIT_HOLDER_AFFILIATE('L');

    private static final Capacity[] BY_WIRE = new Capacity[256];

    static {
        for (Capacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Capacity(char wire) {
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
    public static Capacity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
