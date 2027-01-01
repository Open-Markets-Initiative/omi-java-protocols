package omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.enums;

/**
 * Business segment the trade belongs to
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Segment {

    /**
     * Equity Derivatives Fo
     */
    EQUITY_DERIVATIVES_FO((short) 1),

    /**
     * Currency Derivatives
     */
    CURRENCY_DERIVATIVES((short) 2),

    /**
     * Capital Markets Cash Equity
     */
    CAPITAL_MARKETS_CASH_EQUITY((short) 3),

    /**
     * Slbm Markets
     */
    SLBM_MARKETS((short) 4),

    /**
     * Commodity Derivatives
     */
    COMMODITY_DERIVATIVES((short) 5);

    private static final Segment[] VALUES = values();

    private final short wire;

    Segment(short wire) {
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
    public static Segment get(short wire) {
        for (Segment value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
