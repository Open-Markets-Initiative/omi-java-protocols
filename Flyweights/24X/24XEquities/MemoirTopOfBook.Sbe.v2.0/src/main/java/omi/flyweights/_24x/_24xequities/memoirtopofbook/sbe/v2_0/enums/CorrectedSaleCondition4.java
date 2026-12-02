package omi.flyweights._24x._24xequities.memoirtopofbook.sbe.v2_0.enums;

/**
 * CorrectedSaleCondition4
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CorrectedSaleCondition4 {

    /**
     * NotApplicable
     */
    NOT_APPLICABLE(' '),

    /**
     * PriceVariationTrade
     */
    PRICE_VARIATION_TRADE('H'),

    /**
     * OddLotTrade
     */
    ODD_LOT_TRADE('I'),

    /**
     * AuctionTrade
     */
    AUCTION_TRADE('X');

    private static final CorrectedSaleCondition4[] BY_WIRE = new CorrectedSaleCondition4[256];

    static {
        for (CorrectedSaleCondition4 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CorrectedSaleCondition4(char wire) {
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
    public static CorrectedSaleCondition4 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
