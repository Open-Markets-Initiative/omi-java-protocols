package omi.flyweights.eurex.t7.eobi.fbe.v12_0.enums;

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
     * Exchange For Physical
     */
    EFP(2),

    /**
     * Exchange For Swap
     */
    EFS(12),

    /**
     * Portfolio Compression Trade
     */
    PORTFOLIO_COMPRESSION_TRADE(50),

    /**
     * Otc
     */
    OTC(54),

    /**
     * ExchangeBasisFacility
     */
    EXCHANGE_BASIS_FACILITY(55),

    /**
     * Vola Trade
     */
    VOLA_TRADE(1000),

    /**
     * EFP-Fin Trade
     */
    EFP_FIN_TRADE(1001),

    /**
     * EFP-Index-Futures Trade
     */
    EFP_INDEX_FUTURES_TRADE(1002),

    /**
     * Block Trade At Market
     */
    BLOCK_TRADE_AT_MARKET(1004),

    /**
     * Xetra / Eurex Enlight Triggered Trade
     */
    XETRA_EUREX_ENLIGHT_TRIGGERED_TRADE(1006),

    /**
     * Block QTPIP Trade
     */
    BLOCK_QTPIP_TRADE(1007),

    /**
     * Delta Trade At Market
     */
    DELTA_TRADE_AT_MARKET(1017),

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
