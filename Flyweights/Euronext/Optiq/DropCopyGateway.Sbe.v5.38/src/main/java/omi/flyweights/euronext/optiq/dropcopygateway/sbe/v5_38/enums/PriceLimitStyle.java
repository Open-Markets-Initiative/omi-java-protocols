package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums;

/**
 * priceLimitStyle
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceLimitStyle {

    /**
     * OpeningCallPrice
     */
    OPENING_CALL_PRICE((short) 0),

    /**
     * FairValue
     */
    FAIR_VALUE((short) 1),

    /**
     * FutureMarketPrice
     */
    FUTURE_MARKET_PRICE((short) 2),

    /**
     * OptionMarketPrice
     */
    OPTION_MARKET_PRICE((short) 3),

    /**
     * priceLimitStyle
     */
    NO_VALUE((short) 255);

    private static final PriceLimitStyle[] BY_WIRE = new PriceLimitStyle[256];

    static {
        for (PriceLimitStyle value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceLimitStyle(short wire) {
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
    public static PriceLimitStyle get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
