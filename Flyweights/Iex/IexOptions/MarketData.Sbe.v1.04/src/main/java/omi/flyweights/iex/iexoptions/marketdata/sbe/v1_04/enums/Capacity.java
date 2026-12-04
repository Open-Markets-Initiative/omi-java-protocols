package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.enums;

/**
 * capacity
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum Capacity {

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
    PROF_CUSTOMER((byte) 5),

    /**
     * NotDisclosed
     */
    NOT_DISCLOSED((byte) 6);

    private static final Capacity[] BY_WIRE = new Capacity[256];

    static {
        for (Capacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    Capacity(byte wire) {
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
    public static Capacity get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
