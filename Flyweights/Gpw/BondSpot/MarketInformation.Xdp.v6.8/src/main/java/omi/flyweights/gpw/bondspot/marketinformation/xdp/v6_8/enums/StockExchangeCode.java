package omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums;

/**
 * Indicates the Market Place
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum StockExchangeCode {

    /**
     * Warsaw Stock Exchange
     */
    WARSAW_STOCK_EXCHANGE(243),

    /**
     * Bond Spot Non Exchange Regulated Market
     */
    BOND_SPOT_NON_EXCHANGE_REGULATED_MARKET(986),

    /**
     * Treasury Bond Spot Poland
     */
    TREASURY_BOND_SPOT_POLAND(988),

    /**
     * Bond Spot Ats
     */
    BOND_SPOT_ATS(989);

    private static final StockExchangeCode[] VALUES = values();

    private final int wire;

    StockExchangeCode(int wire) {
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
    public static StockExchangeCode get(int wire) {
        for (StockExchangeCode value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
