package omi.flyweights.hkex.hkexsecurities.standardrefresh.omd.v1_47.enums;

/**
 * Side of the order (PDF field "Side"; renamed to BQSide to disambiguate from the Bid/Offer Side used in other order-book messages).
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum BrokerSide {

    /**
     * Buy
     */
    BUY(1),

    /**
     * Sell
     */
    SELL(2);

    private static final BrokerSide[] VALUES = values();

    private final int wire;

    BrokerSide(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static BrokerSide get(int wire) {
        for (BrokerSide value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
