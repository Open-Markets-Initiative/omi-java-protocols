package omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.enums;

/**
 * TradeCond1 value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCond1 {

    /**
     * Regular Sale
     */
    REGULAR_SALE('@'),

    /**
     * Cash
     */
    CASH('C'),

    /**
     * Next Day Trade
     */
    NEXT_DAY_TRADE('N');

    private static final TradeCond1[] BY_WIRE = new TradeCond1[256];

    static {
        for (TradeCond1 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeCond1(char wire) {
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
    public static TradeCond1 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
