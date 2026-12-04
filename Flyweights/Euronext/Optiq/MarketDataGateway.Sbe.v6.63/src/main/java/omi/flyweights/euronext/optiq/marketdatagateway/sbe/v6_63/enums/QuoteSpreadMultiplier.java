package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_63.enums;

/**
 * quoteSpreadMultiplier
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteSpreadMultiplier {

    /**
     * Quote_Spread_Multiplier_1
     */
    QUOTE_SPREAD_MULTIPLIER_1((short) 1),

    /**
     * Quote_Spread_Multiplier_2
     */
    QUOTE_SPREAD_MULTIPLIER_2((short) 2),

    /**
     * Quote_Spread_Multiplier_3
     */
    QUOTE_SPREAD_MULTIPLIER_3((short) 3),

    /**
     * quoteSpreadMultiplier
     */
    NO_VALUE((short) 255);

    private static final QuoteSpreadMultiplier[] BY_WIRE = new QuoteSpreadMultiplier[256];

    static {
        for (QuoteSpreadMultiplier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteSpreadMultiplier(short wire) {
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
    public static QuoteSpreadMultiplier get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
