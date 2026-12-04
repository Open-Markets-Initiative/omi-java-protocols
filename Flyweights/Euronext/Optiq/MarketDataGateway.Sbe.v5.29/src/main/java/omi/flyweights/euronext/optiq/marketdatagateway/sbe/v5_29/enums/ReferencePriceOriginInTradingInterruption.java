package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.enums;

/**
 * referencePriceOriginInTradingInterruption
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReferencePriceOriginInTradingInterruption {

    /**
     * Internal
     */
    INTERNAL((short) 1),

    /**
     * External
     */
    EXTERNAL((short) 2),

    /**
     * External_BBO
     */
    EXTERNAL_BBO((short) 3),

    /**
     * Opening_Call_Price
     */
    OPENING_CALL_PRICE((short) 4),

    /**
     * Mid_BBO_or_Fair_Value
     */
    MID_BB_OOR_FAIR_VALUE((short) 5),

    /**
     * Fair_Value
     */
    FAIR_VALUE((short) 6),

    /**
     * Future_Market_Price
     */
    FUTURE_MARKET_PRICE((short) 7),

    /**
     * referencePriceOriginInTradingInterruption
     */
    NO_VALUE((short) 255);

    private static final ReferencePriceOriginInTradingInterruption[] BY_WIRE = new ReferencePriceOriginInTradingInterruption[256];

    static {
        for (ReferencePriceOriginInTradingInterruption value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ReferencePriceOriginInTradingInterruption(short wire) {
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
    public static ReferencePriceOriginInTradingInterruption get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
