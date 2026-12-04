package omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums;

/**
 * Identifier of the trading member/participant who made investment decision.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum SellInvestmentDecisionMaker {

    /**
     * None
     */
    NONE(0x0L);

    private static final SellInvestmentDecisionMaker[] VALUES = values();

    private final long wire;

    SellInvestmentDecisionMaker(long wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public long wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SellInvestmentDecisionMaker get(long wire) {
        for (SellInvestmentDecisionMaker value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
