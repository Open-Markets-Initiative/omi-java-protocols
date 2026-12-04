package omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums;

/**
 * Trade method
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Trademethod {

    /**
     * Matched trade (reserved)
     */
    MATCHED_TRADE_RESERVED((short) 0),

    /**
     * Firm quote click trade
     */
    FIRM_QUOTE_CLICK_TRADE((short) 1),

    /**
     * Indicative quote click trade
     */
    INDICATIVE_QUOTE_CLICK_TRADE((short) 2),

    /**
     * Inquiry trade
     */
    INQUIRY_TRADE((short) 3),

    /**
     * Negotiated trade (including merged declarations)
     */
    NEGOTIATED_TRADE_INCLUDING_MERGED_DECLARATIONS((short) 6),

    /**
     * Competitive bidding single-entity trade
     */
    COMPETITIVE_BIDDING_SINGLEENTITY_TRADE((short) 7),

    /**
     * Competitive bidding multi-entity single-price trade
     */
    COMPETITIVE_BIDDING_MULTIENTITY_SINGLEPRICE_TRADE((short) 10),

    /**
     * Competitive bidding multi-entity multiple-price trade
     */
    COMPETITIVE_BIDDING_MULTIENTITY_MULTIPLEPRICE_TRADE((short) 11);

    private static final Trademethod[] BY_WIRE = new Trademethod[256];

    static {
        for (Trademethod value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Trademethod(short wire) {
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
    public static Trademethod get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
