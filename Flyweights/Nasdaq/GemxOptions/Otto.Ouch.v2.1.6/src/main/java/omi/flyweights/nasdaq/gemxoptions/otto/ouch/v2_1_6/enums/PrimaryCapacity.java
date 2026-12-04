package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums;

/**
 * See Order Capacity Field
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PrimaryCapacity {

    /**
     * Customer
     */
    CUSTOMER('C'),

    /**
     * Firm
     */
    FIRM('F'),

    /**
     * Market Maker
     */
    MARKET_MAKER('M'),

    /**
     * Other-Exchange Registered Market Maker (FARMM/AWAYMM)
     */
    OTHER_EXCHANGE_REGISTERED_MARKET_MAKER('O'),

    /**
     * Professional Customer
     */
    PROFESSIONAL_CUSTOMER('P'),

    /**
     * Broker/Dealer
     */
    BROKER_DEALER('B'),

    /**
     * Joint BackOffice (JBO). A placeholder for future functionality on ISE, MRX or GEMX, not supported at this time.
     */
    JOINT_BACK_OFFICE('J'),

    /**
     * Retail. A placeholder for future functionality on ISE, MRX or GEMX, not supported at this time.
     */
    RETAIL('R'),

    /**
     * N/A
     */
    NA(' ');

    private static final PrimaryCapacity[] BY_WIRE = new PrimaryCapacity[256];

    static {
        for (PrimaryCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PrimaryCapacity(char wire) {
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
    public static PrimaryCapacity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
