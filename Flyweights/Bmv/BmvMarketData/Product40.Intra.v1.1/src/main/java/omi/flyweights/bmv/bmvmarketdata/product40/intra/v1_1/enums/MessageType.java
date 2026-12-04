package omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.enums;

/**
 * Code identifying the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * It disseminates information on the local and global stock market.
     */
    CATALOG_FOR_INSTRUMENTS_BELONGING_TO_THE_LOCAL_AND_GLOBAL_STOCK_MARKET_MESSAGE(25441),

    /**
     * Catalog of instruments that belong to the Debt, Metals and Money market
     */
    CATALOG_OF_INSTRUMENTS_THAT_BELONG_TO_THE_DEBT_METALS_AND_MONEY_MARKET_MESSAGE(25442),

    /**
     * Catalog for instruments belonging to the capital warrants market
     */
    CATALOG_FOR_INSTRUMENTS_BELONGING_TO_THE_CAPITAL_WARRANTS_MARKET_MESSAGE(25443),

    /**
     * Options, futures and swaps derivatives market instruments catalog
     */
    OPTIONS_FUTURES_AND_SWAPS_DERIVATIVES_MARKET_INSTRUMENTS_CATALOG_MESSAGE(25444),

    /**
     * Catalog sent for instruments belonging to capital TRACS
     */
    CATALOG_SENT_FOR_INSTRUMENTS_BELONGING_TO_CAPITAL_TRACS_MESSAGE(25445),

    /**
     * Catalog sent for instruments belonging to mutual funds
     */
    CATALOG_SENT_FOR_INSTRUMENTS_BELONGING_TO_MUTUAL_FUNDS_MESSAGE(25446),

    /**
     * Catalog sent for instruments belonging to the strategy derivative market
     */
    CATALOG_SENT_FOR_INSTRUMENTS_BELONGING_TO_THE_STRATEGY_DERIVATIVE_MARKET_MESSAGE(25447),

    /**
     * Underlying value on warrants catalog
     */
    UNDERLYING_VALUE_ON_WARRANTS_CATALOG_MESSAGE(25465);

    private static final MessageType[] VALUES = values();

    private final int wire;

    MessageType(int wire) {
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
    public static MessageType get(int wire) {
        for (MessageType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
