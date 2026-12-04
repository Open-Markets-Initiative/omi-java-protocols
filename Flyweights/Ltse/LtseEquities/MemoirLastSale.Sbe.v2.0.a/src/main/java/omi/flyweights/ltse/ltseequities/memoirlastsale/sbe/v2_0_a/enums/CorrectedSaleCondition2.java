package omi.flyweights.ltse.ltseequities.memoirlastsale.sbe.v2_0_a.enums;

/**
 * CorrectedSaleCondition2
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CorrectedSaleCondition2 {

    /**
     * IntermarketSweep
     */
    INTERMARKET_SWEEP('F'),

    /**
     * MarketCenterOpeningTrade
     */
    MARKET_CENTER_OPENING_TRADE('O'),

    /**
     * MarketCenterReopeningTrade
     */
    MARKET_CENTER_REOPENING_TRADE('5'),

    /**
     * MarketCenterClosingTrade
     */
    MARKET_CENTER_CLOSING_TRADE('6'),

    /**
     * NotApplicable
     */
    NOT_APPLICABLE(' ');

    private static final CorrectedSaleCondition2[] BY_WIRE = new CorrectedSaleCondition2[256];

    static {
        for (CorrectedSaleCondition2 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CorrectedSaleCondition2(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static CorrectedSaleCondition2 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
