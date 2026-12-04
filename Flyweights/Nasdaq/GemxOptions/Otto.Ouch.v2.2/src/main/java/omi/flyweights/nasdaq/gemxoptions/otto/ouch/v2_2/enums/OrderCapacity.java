package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_2.enums;

/**
 * See Order Capacity Field
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderCapacity {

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
     * Broker/Dealer- Customer
     */
    BROKER_DEALER_CUSTOMER('B'),

    /**
     * Broker Dealer - Firm
     */
    BROKER_DEALER_FIRM('K'),

    /**
     * Joint BackOffice (JBO). A placeholder for future functionality on BX, ISE, GEMX and MRX; supported on NOM.
     */
    JOINT_BACK_OFFICE('J'),

    /**
     * Retail. A placeholder for future functionality on NOM, ISE, GEMX and MRX.
     */
    RETAIL('R'),

    /**
     * Proprietary Customer. Available on ISE, GEMX and MRX only; attempts to submit on BX or NOM are rejected.
     */
    PROPRIETARY_CUSTOMER('E'),

    /**
     * N/A
     */
    NA(' ');

    private static final OrderCapacity[] BY_WIRE = new OrderCapacity[256];

    static {
        for (OrderCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderCapacity(char wire) {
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
    public static OrderCapacity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
