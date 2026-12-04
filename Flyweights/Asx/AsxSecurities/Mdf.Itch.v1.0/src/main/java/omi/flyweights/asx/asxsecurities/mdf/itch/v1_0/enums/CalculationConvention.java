package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Calculation Convention
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CalculationConvention {

    /**
     * Blank
     */
    BLANK((short) 0),

    /**
     * Compound
     */
    COMPOUND((short) 1),

    /**
     * Compound Simple
     */
    COMPOUND_SIMPLE((short) 2),

    /**
     * Simple MM
     */
    SIMPLE_MM((short) 3),

    /**
     * Discount
     */
    DISCOUNT((short) 4),

    /**
     * US Treasury
     */
    US_TREASURY((short) 5),

    /**
     * Proceed
     */
    PROCEED((short) 6);

    private static final CalculationConvention[] BY_WIRE = new CalculationConvention[256];

    static {
        for (CalculationConvention value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CalculationConvention(short wire) {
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
    public static CalculationConvention get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
