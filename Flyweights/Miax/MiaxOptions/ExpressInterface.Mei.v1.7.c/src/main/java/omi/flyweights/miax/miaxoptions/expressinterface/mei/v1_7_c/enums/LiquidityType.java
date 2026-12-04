package omi.flyweights.miax.miaxoptions.expressinterface.mei.v1_7_c.enums;

/**
 * Liquidity Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityType {

    /**
     * Quote
     */
    QUOTE('Q'),

    /**
     * E Quote
     */
    E_QUOTE('E');

    private static final LiquidityType[] BY_WIRE = new LiquidityType[256];

    static {
        for (LiquidityType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LiquidityType(char wire) {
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
    public static LiquidityType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
