package omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.enums;

/**
 * Contra side capacity
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraCapacity {

    /**
     * Customer
     */
    CUSTOMER('C'),

    /**
     * Proprietary Customer
     */
    PROPRIETARY_CUSTOMER('E'),

    /**
     * Retail Customer
     */
    RETAIL_CUSTOMER('R'),

    /**
     * Professional Customer
     */
    PROFESSIONAL_CUSTOMER('P'),

    /**
     * Broker Dealer Customer
     */
    BROKER_DEALER_CUSTOMER('B'),

    /**
     * Exchange Registered Market Maker
     */
    EXCHANGE_REGISTERED_MARKET_MAKER('M'),

    /**
     * Other Exchange Registered Market Maker (FARMM/AWAYMM)
     */
    OTHER_EXCHANGE_REGISTERED_MARKET_MAKER('O'),

    /**
     * Not Applicable (stock leg execution or routed away execution)
     */
    NOT_APPLICABLE(' '),

    /**
     * Joint BackOffice (JBO)
     */
    JOINT_BACK_OFFICE('J'),

    /**
     * Firm
     */
    FIRM('F'),

    /**
     * Proprietary Firm
     */
    PROPRIETARY_FIRM('f'),

    /**
     * Broker Dealer - Firm
     */
    BROKER_DEALER_FIRM('K');

    private static final ContraCapacity[] BY_WIRE = new ContraCapacity[256];

    static {
        for (ContraCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ContraCapacity(char wire) {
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
    public static ContraCapacity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
