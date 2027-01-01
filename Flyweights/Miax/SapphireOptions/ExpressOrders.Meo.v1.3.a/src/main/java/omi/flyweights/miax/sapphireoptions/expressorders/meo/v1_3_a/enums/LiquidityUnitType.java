package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_3_a.enums;

/**
 * Liquidity unit type: AutoReplace Order (A), Standard Binary Order - New (O), Standard Binary Order - Cancel/Replace (R) or Standard Binary Order - Cancel (C)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityUnitType {

    /**
     * Auto Replace Order
     */
    AUTO_REPLACE_ORDER('A'),

    /**
     * Standard Binary Order New
     */
    STANDARD_BINARY_ORDER_NEW('O'),

    /**
     * Standard Binary Order Cancel Replace
     */
    STANDARD_BINARY_ORDER_CANCEL_REPLACE('R'),

    /**
     * Standard Binary Order Cancel
     */
    STANDARD_BINARY_ORDER_CANCEL('C');

    private static final LiquidityUnitType[] BY_WIRE = new LiquidityUnitType[256];

    static {
        for (LiquidityUnitType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LiquidityUnitType(char wire) {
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
    public static LiquidityUnitType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
