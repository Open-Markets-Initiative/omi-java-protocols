package omi.flyweights.eurex.t7.eti.fbe.v12_0.enums;

/**
 * Defines the TrdType values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TrdType {

    /**
     * Block Trade
     */
    BLOCK_TRADE(1),

    /**
     * Exchange for Swap
     */
    EXCHANGE_FOR_SWAP(12),

    /**
     * Compression
     */
    COMPRESSION(50),

    /**
     * Vola Trade
     */
    VOLA_TRADE(1000),

    /**
     * EFP-Fin Trade
     */
    EFP_FIN_TRADE(1001),

    /**
     * EFP-Index Futures Trade
     */
    EFP_INDEX_FUTURES_TRADE(1002),

    /**
     * Trade at Market
     */
    TRADE_AT_MARKET(1004),

    /**
     * Eurex/Xetra Enlight triggered trade
     */
    ENLIGHT(1006),

    /**
     * QTPIP BLOCK TRADE
     */
    BLOCK_QTPIP(1007),

    /**
     * Basket of Equity Total Return Futures
     */
    BTRF(1010),

    /**
     * Equity Bespoke Baskets
     */
    EBB(1011),

    /**
     * Delta Neutral Trade at Market
     */
    DELTA_NEUTRAL_TRADE_AT_MARKET(1017),

    /**
     * No Value
     */
    NO_VALUE(65535);

    private static final TrdType[] VALUES = values();

    private final int wire;

    TrdType(int wire) {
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
    public static TrdType get(int wire) {
        for (TrdType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
