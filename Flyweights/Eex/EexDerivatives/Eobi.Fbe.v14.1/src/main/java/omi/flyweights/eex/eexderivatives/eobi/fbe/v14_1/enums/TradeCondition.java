package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums;

/**
 * Defines the TradeCondition values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TradeCondition {

    /**
     * Implied Trade
     */
    IMPLIED_TRADE(1),

    /**
     * Out of sequence (k)
     */
    OUT_OF_SEQUENCE(107),

    /**
     * Midpoint Price (BB)
     */
    MIDPOINT_PRICE(155),

    /**
     * Trading On Terms Of Issue (BC)
     */
    TRADING_ON_TERMS_OF_ISSUE(156),

    /**
     * Special Auction (SA)
     */
    SPECIAL_AUCTION(596),

    /**
     * Trade At Close (TC)
     */
    TRADE_AT_CLOSE(624),

    /**
     * Retail (XR)
     */
    RETAIL(743),

    /**
     * Auction Volume Discovery (DA)
     */
    AUCTION_VOLUME_DISCOVERY(206),

    /**
     * No Value
     */
    NO_VALUE(65535);

    private static final TradeCondition[] VALUES = values();

    private final int wire;

    TradeCondition(int wire) {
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
    public static TradeCondition get(int wire) {
        for (TradeCondition value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
