package omi.flyweights.nasdaq.psxequities.orders.ouch.v4_2.enums;

/**
 * Liquidity flag the order would have received
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityFlag {

    /**
     * Added
     */
    ADDED('A'),

    /**
     * Removed
     */
    REMOVED('R'),

    /**
     * Opening Cross
     */
    OPENING_CROSS('O'),

    /**
     * Opening Cross (imbalance-only)
     */
    OPENING_CROSS_IMBALANCE_ONLY('M'),

    /**
     * Closing Cross
     */
    CLOSING_CROSS('C'),

    /**
     * Closing Cross (imbalance-only)
     */
    CLOSING_CROSS_IMBALANCE_ONLY('L'),

    /**
     * Halt/IPO Cross
     */
    HALT_IPO_CROSS('H'),

    /**
     * Halt Cross
     */
    HALT_CROSS('K'),

    /**
     * Non-displayed adding liquidity
     */
    NON_DISPLAYED_AND_ADDED_LIQUIDITY('J'),

    /**
     * Removed liquidity at a midpoint
     */
    REMOVED_LIQUIDITY_AT_A_MIDPOINT('m'),

    /**
     * Added liquidity via a midpoint order
     */
    ADDED_LIQUIDITY_VIA_A_MIDPOINT_ORDER('k'),

    /**
     * Displayed added liquidity with original order size of greater than or equal to 2,000 shares. Only applicable to symbols that are set to the pro rata execution algorithm
     */
    DISPLAYED_ADDED_LIQUIDITY('V');

    private static final LiquidityFlag[] BY_WIRE = new LiquidityFlag[256];

    static {
        for (LiquidityFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LiquidityFlag(char wire) {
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
    public static LiquidityFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
