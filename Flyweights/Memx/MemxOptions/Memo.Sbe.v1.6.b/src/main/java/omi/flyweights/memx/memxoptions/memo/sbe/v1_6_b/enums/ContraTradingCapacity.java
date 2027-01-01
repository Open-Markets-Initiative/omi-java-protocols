package omi.flyweights.memx.memxoptions.memo.sbe.v1_6_b.enums;

/**
 * TradingCapacity of the contra order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ContraTradingCapacity {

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

    private static final ContraTradingCapacity[] BY_WIRE = new ContraTradingCapacity[256];

    static {
        for (ContraTradingCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ContraTradingCapacity(short wire) {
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
    public static ContraTradingCapacity get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
