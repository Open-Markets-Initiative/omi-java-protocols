package omi.flyweights.eurex.t7.eti.fbe.v13_1.enums;

/**
 * Defines the ProductComplex values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ProductComplex {

    /**
     * Simple instrument
     */
    SIMPLE_INSTRUMENT((short) 1),

    /**
     * Standard Option Strategy
     */
    STANDARD_OPTION_STRATEGY((short) 2),

    /**
     * Non-Standard Option Strategy
     */
    NON_STANDARD_OPTION_STRATEGY((short) 3),

    /**
     * Volatility Strategy
     */
    VOLATILITY_STRATEGY((short) 4),

    /**
     * Futures Spread
     */
    FUTURES_SPREAD((short) 5),

    /**
     * Inter-Product Spread
     */
    INTER_PRODUCT_SPREAD((short) 6),

    /**
     * Standard Future Strategy
     */
    STANDARD_FUTURE_STRATEGY((short) 7),

    /**
     * Pack and Bundle
     */
    PACK_AND_BUNDLE((short) 8),

    /**
     * Strip
     */
    STRIP((short) 9),

    /**
     * Flexible Simple Instrument
     */
    FLEXIBLE_SIMPLE_INSTRUMENT((short) 10),

    /**
     * Commodity Strip
     */
    COMMODITY_STRIP((short) 11),

    /**
     * Scaled Simple Instrument
     */
    SCALED_SIMPLE_INSTRUMENT((short) 12),

    /**
     * Non-Standard Volatility Strategy
     */
    NON_STANDARD_VOLATILITY_STRATEGY((short) 13),

    /**
     * Total Return Future Strategy
     */
    TOTAL_RETURN_FUTURE_STRATEGY((short) 14),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final ProductComplex[] BY_WIRE = new ProductComplex[256];

    static {
        for (ProductComplex value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ProductComplex(short wire) {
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
    public static ProductComplex get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
