package omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums;

/**
 * Indicates the existence of a special trade condition that impacted the execution price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpecialPriceIndicator {

    /**
     * Special Price Trade
     */
    SPECIAL_PRICE_TRADE('Y'),

    /**
     * Not A Special Price Trade
     */
    NOT_A_SPECIAL_PRICE_TRADE(' ');

    private static final SpecialPriceIndicator[] BY_WIRE = new SpecialPriceIndicator[256];

    static {
        for (SpecialPriceIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SpecialPriceIndicator(char wire) {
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
    public static SpecialPriceIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
