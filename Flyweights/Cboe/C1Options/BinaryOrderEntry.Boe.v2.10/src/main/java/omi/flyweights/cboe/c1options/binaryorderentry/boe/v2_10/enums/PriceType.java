package omi.flyweights.cboe.c1options.binaryorderentry.boe.v2_10.enums;

/**
 * Defines the PriceType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceType {

    /**
     * Fixed Cabinet Trade Price
     */
    FIXED_CABINET_TRADE_PRICE('0'),

    /**
     * Percentage
     */
    PERCENTAGE('1'),

    /**
     * Price Per Unit
     */
    PRICE_PER_UNIT('2'),

    /**
     * Fixed Amount
     */
    FIXED_AMOUNT('3');

    private static final PriceType[] BY_WIRE = new PriceType[256];

    static {
        for (PriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceType(char wire) {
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
    public static PriceType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
