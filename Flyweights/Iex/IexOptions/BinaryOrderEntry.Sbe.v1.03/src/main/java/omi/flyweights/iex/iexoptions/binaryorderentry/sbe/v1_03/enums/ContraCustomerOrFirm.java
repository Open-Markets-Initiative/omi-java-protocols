package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * contraCustomerOrFirm
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum ContraCustomerOrFirm {

    /**
     * Customer
     */
    CUSTOMER((byte) 0),

    /**
     * Firm
     */
    FIRM((byte) 1),

    /**
     * BrokerDealer
     */
    BROKER_DEALER((byte) 2),

    /**
     * MarketMaker
     */
    MARKET_MAKER((byte) 3),

    /**
     * AwayMarketMaker
     */
    AWAY_MARKET_MAKER((byte) 4),

    /**
     * ProfCustomer
     */
    PROF_CUSTOMER((byte) 5);

    private static final ContraCustomerOrFirm[] BY_WIRE = new ContraCustomerOrFirm[256];

    static {
        for (ContraCustomerOrFirm value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    ContraCustomerOrFirm(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ContraCustomerOrFirm get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
