package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums;

/**
 * Defines the InstrumentScopeProductComplex values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentScopeProductComplex {

    /**
     * Simple Instrument
     */
    SIMPLE_INSTRUMENT((short) 1),

    /**
     * Standard Option Strategy
     */
    STANDARD_OPTION_STRATEGY((short) 2),

    /**
     * Non Standard Option Strategy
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
     * Inter Product Spread
     */
    INTER_PRODUCT_SPREAD((short) 6),

    /**
     * Standard Futures Strategy
     */
    STANDARD_FUTURES_STRATEGY((short) 7),

    /**
     * Pack And Bundle
     */
    PACK_AND_BUNDLE((short) 8),

    /**
     * Strip
     */
    STRIP((short) 9),

    /**
     * Flexible Instrument
     */
    FLEXIBLE_INSTRUMENT((short) 10),

    /**
     * Commodity Strip
     */
    COMMODITY_STRIP((short) 11),

    /**
     * Scaled Simple Instrument
     */
    SCALED_SIMPLE_INSTRUMENT((short) 12),

    /**
     * Non Standard Volatility Strategy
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

    private static final InstrumentScopeProductComplex[] BY_WIRE = new InstrumentScopeProductComplex[256];

    static {
        for (InstrumentScopeProductComplex value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    InstrumentScopeProductComplex(short wire) {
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
    public static InstrumentScopeProductComplex get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
