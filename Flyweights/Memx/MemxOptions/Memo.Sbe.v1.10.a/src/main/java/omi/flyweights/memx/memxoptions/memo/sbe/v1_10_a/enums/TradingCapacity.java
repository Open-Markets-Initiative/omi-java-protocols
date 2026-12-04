package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums;

/**
 * Trading Capacity of allocation
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingCapacity {

    /**
     * Customer
     */
    CUSTOMER((short) 1),

    /**
     * ProfessionalCustomer
     */
    PROFESSIONAL_CUSTOMER((short) 2),

    /**
     * BrokerDealer
     */
    BROKER_DEALER((short) 3),

    /**
     * BrokerDealerCustomer
     */
    BROKER_DEALER_CUSTOMER((short) 4),

    /**
     * Firm
     */
    FIRM((short) 5),

    /**
     * MarketMaker
     */
    MARKET_MAKER((short) 6),

    /**
     * AwayMarketMaker
     */
    AWAY_MARKET_MAKER((short) 7),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255);

    private static final TradingCapacity[] BY_WIRE = new TradingCapacity[256];

    static {
        for (TradingCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingCapacity(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TradingCapacity get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
