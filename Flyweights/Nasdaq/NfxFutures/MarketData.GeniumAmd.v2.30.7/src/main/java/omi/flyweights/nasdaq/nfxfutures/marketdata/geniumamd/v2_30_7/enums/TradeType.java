package omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.enums;

/**
 * Values: 1 = Block Trade 2 = Exchange for Physical 11 = Exchange for Risk 14 = Exchange for Options
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TradeType {

    /**
     * Block Trade
     */
    BLOCK_TRADE(1),

    /**
     * Exchange For Physical
     */
    EXCHANGE_FOR_PHYSICAL(2),

    /**
     * Exchange For Risk
     */
    EXCHANGE_FOR_RISK(11),

    /**
     * Exchange For Options
     */
    EXCHANGE_FOR_OPTIONS(14);

    private static final TradeType[] VALUES = values();

    private final int wire;

    TradeType(int wire) {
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
    public static TradeType get(int wire) {
        for (TradeType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
