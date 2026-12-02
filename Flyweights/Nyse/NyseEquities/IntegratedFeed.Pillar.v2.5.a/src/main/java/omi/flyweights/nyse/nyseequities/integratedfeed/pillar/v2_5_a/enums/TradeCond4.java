package omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.enums;

/**
 * (blank) n/a for complex symbols
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCond4 {

    /**
     * Not Available
     */
    NOT_AVAILABLE(' '),

    /**
     * Odd Lot Trade
     */
    ODD_LOT_TRADE('I'),

    /**
     * Contingent Trade
     */
    CONTINGENT_TRADE('V');

    private static final TradeCond4[] BY_WIRE = new TradeCond4[256];

    static {
        for (TradeCond4 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeCond4(char wire) {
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
    public static TradeCond4 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
