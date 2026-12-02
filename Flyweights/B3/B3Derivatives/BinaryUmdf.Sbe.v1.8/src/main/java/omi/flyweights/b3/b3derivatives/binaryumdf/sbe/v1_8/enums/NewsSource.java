package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.enums;

/**
 * newsSource
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum NewsSource {

    /**
     * Other news source.
     */
    OTHER((short) 0),

    /**
     * DCM.
     */
    DCM((short) 1),

    /**
     * BBMNet.
     */
    BBMNET((short) 2),

    /**
     * MarketSurveillance.
     */
    MARKET_SURVEILLANCE((short) 3),

    /**
     * Internet.
     */
    INTERNET((short) 4),

    /**
     * DPR-VE.
     */
    DPR_VE((short) 5),

    /**
     * Mkt Ops FX Agency.
     */
    MKT_OPS_FX_AGENCY((short) 19),

    /**
     * Mkt Ops Derivatives Agency.
     */
    MKT_OPS_DERIVATIVES_AGENCY((short) 20),

    /**
     * Over-the-counter News Agency.
     */
    OVER_THE_COUNTER_NEWS_AGENCY((short) 11),

    /**
     * Electronic Purchase Exchange.
     */
    ELECTRONIC_PURCHASE_EXCHANGE((short) 13),

    /**
     * CBLC News Agency.
     */
    CBLC_NEWS_AGENCY((short) 14),

    /**
     * BOVESPA – Index Agency.
     */
    BOVESPA_INDEX_AGENCY((short) 15),

    /**
     * BOVESPA – Institutional Agency.
     */
    BOVESPA_INSTITUTIONAL_AGENCY((short) 16),

    /**
     * Mkt Ops Equities Agency.
     */
    MKT_OPS_EQUITIES_AGENCY((short) 17),

    /**
     * BOVESPA – Companies Agency.
     */
    BOVESPA_COMPANIES_AGENCY((short) 18);

    private static final NewsSource[] BY_WIRE = new NewsSource[256];

    static {
        for (NewsSource value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    NewsSource(short wire) {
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
    public static NewsSource get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
