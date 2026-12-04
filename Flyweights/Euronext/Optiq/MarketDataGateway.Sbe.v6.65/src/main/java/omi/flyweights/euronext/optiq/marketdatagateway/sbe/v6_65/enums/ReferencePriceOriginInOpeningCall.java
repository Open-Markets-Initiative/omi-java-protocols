package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_65.enums;

/**
 * referencePriceOriginInOpeningCall
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReferencePriceOriginInOpeningCall {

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
     * referencePriceOriginInOpeningCall
     */
    NO_VALUE((short) 255);

    private static final ReferencePriceOriginInOpeningCall[] BY_WIRE = new ReferencePriceOriginInOpeningCall[256];

    static {
        for (ReferencePriceOriginInOpeningCall value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ReferencePriceOriginInOpeningCall(short wire) {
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
    public static ReferencePriceOriginInOpeningCall get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
